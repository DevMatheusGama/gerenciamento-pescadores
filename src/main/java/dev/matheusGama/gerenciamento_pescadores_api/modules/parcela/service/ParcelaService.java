package dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.service;

import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaLinhaResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaResumoResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.entity.Parcela;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.repository.ParcelaRepository;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.entity.Pescador;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.repository.PescadorRepository;
import dev.matheusGama.gerenciamento_pescadores_api.shared.exception.ErrorLocatingMonthException;
import dev.matheusGama.gerenciamento_pescadores_api.shared.exception.ErrorLocatingPescadorByIDException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParcelaService {

    private static final int DIA_VENCIMENTO = 5;

    private final ParcelaRepository parcelaRepository;
    private final PescadorRepository pescadorRepository;

    @Transactional(readOnly = true)
    public List<ParcelaLinhaResponse> listarTodas() {
        return parcelaRepository.findAllComPescador().stream()
                .map(p -> new ParcelaLinhaResponse(
                        p.getPescador().getId(),
                        p.getPescador().getNome(),
                        p.getMes(),
                        p.getValor(),
                        p.getPago(),
                        p.getDataPagamento()
                ))
                .toList();
    }

    @Transactional
    public ParcelaResumoResponse pagarParcela(
            UUID pescadorId,
            long mes
    ) {

        Pescador pescador = pescadorRepository.findById(pescadorId)
                .orElseThrow(() ->
                        new ErrorLocatingPescadorByIDException(
                                "Erro ao buscar pescador com id: " + pescadorId
                        )
                );

        Parcela parcela = pescador.getParcelas().stream()
                .filter(p -> p.getMes() == mes)
                .findFirst()
                .orElseThrow(() ->
                        new ErrorLocatingMonthException(
                                "Parcela do mês " + mes + " não encontrada"
                        )
                );

        if (parcela.getPago() == true) {
            throw new IllegalStateException("Esta parcela já foi paga.");
        }

        parcela.setPago(true);
        parcela.setDataPagamento(LocalDateTime.now());

        return new ParcelaResumoResponse(
                parcela.getId(),
                parcela.getNomePescador(),
                parcela.getNomeMes(),
                parcela.getMes(),
                parcela.getValor(),
                parcela.getPago(),
                parcela.getDataPagamento()
        );
    }
}
