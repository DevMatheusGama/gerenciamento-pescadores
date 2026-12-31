package dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.response;

import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaResumoResponse;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record PescadorResponse(
        UUID pescador_id,
        String nome,
        String cpf,
        String contato,
        String observacao,
        EnderecoResponse endereco,
        LocalDateTime dataCadastro,
        List<ParcelaResumoResponse> parcelas
) {
}
