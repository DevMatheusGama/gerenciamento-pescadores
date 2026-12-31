package dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.service;

import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.request.PescadorRequest;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.response.EnderecoResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaResumoResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.response.PescadorResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.entity.Endereco;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.entity.Parcela;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.entity.Pescador;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.enums.ParcelaEnum;
import dev.matheusGama.gerenciamento_pescadores_api.shared.exception.ErrorLocatingMonthException;
import dev.matheusGama.gerenciamento_pescadores_api.shared.exception.ErrorLocatingPescadorByCpfException;
import dev.matheusGama.gerenciamento_pescadores_api.shared.exception.ErrorLocatingPescadorByIDException;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.repository.PescadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PescadorService {
    private final PescadorRepository pescadorRepository;

    private PescadorResponse toResponse(Pescador pescador) {
        List<ParcelaResumoResponse> parcelas = pescador.getParcelas().stream()
                .map(parcela -> new ParcelaResumoResponse(
                        parcela.getId(),
                        parcela.getNomePescador(),
                        parcela.getNomeMes(),
                        parcela.getMes(),
                        parcela.getValor(),
                        parcela.getPago(),
                        parcela.getDataPagamento()
                ))
                .toList();

        EnderecoResponse enderecoResponse = new EnderecoResponse(
                pescador.getEndereco().getMunicipio(),
                pescador.getEndereco().getBairro(),
                pescador.getEndereco().getCep(),
                pescador.getEndereco().getLogradouroNumero(),
                pescador.getEndereco().getComplemento()
        );

        return new PescadorResponse(
                pescador.getId(),
                pescador.getNome(),
                pescador.getCpf(),
                pescador.getContato(),
                pescador.getObservacao(),
                enderecoResponse,
                pescador.getDataCadastro(),
                parcelas
        );
    }

    public PescadorResponse createPescador(PescadorRequest request) {
        if (request.nome() == null || request.nome().isBlank()) {
            throw new IllegalArgumentException("Nome invalido.");
        }

        if (request.cpf() == null || request.cpf().isBlank()) {
            throw new IllegalArgumentException("Cpf invalido");
        }

        if (request.endereco() == null) {
            throw new IllegalArgumentException("Endereço invalido.");
        }

        Pescador pescador = new Pescador();

        pescador.setNome(request.nome());
        pescador.setCpf(request.cpf());
        pescador.setContato(request.contato());
        pescador.setObservacao(request.observacao());
        pescador.setDataCadastro(LocalDateTime.now());

        Endereco endereco = new Endereco();

        endereco.setMunicipio(request.endereco().municipio());
        endereco.setBairro(request.endereco().bairro());
        endereco.setCep(request.endereco().cep());
        endereco.setLogradouroNumero(request.endereco().logradouroNumero());
        endereco.setComplemento(request.endereco().complemento());
        endereco.setPescador(pescador);

        pescador.setEndereco(endereco);

        for (int i = 1; i <= 12; i++) {
            Parcela parcela = new Parcela();

            parcela.setNomePescador(request.nome());
            parcela.setNomeMes(ParcelaEnum.obterNomeMes(i));
            parcela.setMes(i);
            parcela.setValor(BigDecimal.valueOf(25));
            parcela.setPago(false);
            parcela.setDataPagamento(null);
            parcela.setPescador(pescador);

            pescador.getParcelas().add(parcela);
        }

        return toResponse(pescadorRepository.save(pescador));
    }

    public List<PescadorResponse> findAllPescadores() {
        return pescadorRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public PescadorResponse findByPescadorId(UUID id) {
        Pescador pescador = pescadorRepository.findById(id)
                .orElseThrow(() -> new ErrorLocatingPescadorByIDException("Erro ao buscar pescador com id: " + id));

        return toResponse(pescador);
    }

    public PescadorResponse findByPescadorCpf(String cpf) {
        Pescador pescador = pescadorRepository.findByCpf(cpf)
                .orElseThrow(() -> new ErrorLocatingPescadorByCpfException("Erro ao buscar pescador com cpf: " + cpf));

        return toResponse(pescador);
    }

    public void deletePescador(UUID id) {
        Pescador pescador = pescadorRepository.findById(id)
                .orElseThrow(() -> new ErrorLocatingPescadorByIDException("Erro ao buscar pescador com id: " + id));

        pescadorRepository.delete(pescador);
    }

    public PescadorResponse updatePescador(PescadorRequest request, UUID id) {
        Pescador pescador = pescadorRepository.findById(id)
                .orElseThrow(() -> new ErrorLocatingPescadorByIDException("Erro ao buscar pescador com id: " + id));

        pescador.setNome(request.nome());
        pescador.setCpf(request.cpf());
        pescador.setContato(request.contato());
        pescador.setObservacao(request.observacao());

        Endereco endereco = pescador.getEndereco();

        endereco.setMunicipio(request.endereco().municipio());
        endereco.setBairro(request.endereco().bairro());
        endereco.setCep(request.endereco().cep());
        endereco.setLogradouroNumero(request.endereco().logradouroNumero());
        endereco.setComplemento(request.endereco().complemento());

        return toResponse(pescadorRepository.save(pescador));
    }
}
