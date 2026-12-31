package dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.response;

public record EnderecoResponse(
        String municipio,
        String bairro,
        String CEP,
        String logradouroNumero,
        String complemento
) {
}
