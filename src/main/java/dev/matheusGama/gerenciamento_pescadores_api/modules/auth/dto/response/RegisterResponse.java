package dev.matheusGama.gerenciamento_pescadores_api.modules.auth.dto.response;

public record RegisterResponse(
        String email,
        String role
) {
}
