package dev.matheusGama.gerenciamento_pescadores_api.dto.response;

import java.util.List;

public record LoginResponse(
        String token,
        List<String> roles
) {
}
