package dev.matheusGama.gerenciamento_pescadores_api.service;

import java.time.LocalDate;
import java.util.List;

import dev.matheusGama.gerenciamento_pescadores_api.dto.response.ParcelaLinhaResponse;
import dev.matheusGama.gerenciamento_pescadores_api.repository.ParcelaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParcelaService {

    private static final int DIA_VENCIMENTO = 5;

    private final ParcelaRepository parcelaRepository;

    public ParcelaService(ParcelaRepository parcelaRepository) {
        this.parcelaRepository = parcelaRepository;
    }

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
}
