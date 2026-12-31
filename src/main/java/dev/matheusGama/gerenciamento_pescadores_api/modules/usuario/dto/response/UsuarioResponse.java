package dev.matheusGama.gerenciamento_pescadores_api.modules.usuario.dto.response;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String name,
        String email,
        Instant ultimoAcesso,
        List<String> roles
) {}
