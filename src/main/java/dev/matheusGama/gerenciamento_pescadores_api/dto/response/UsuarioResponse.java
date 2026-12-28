package dev.matheusGama.gerenciamento_pescadores_api.dto.response;

import dev.matheusGama.gerenciamento_pescadores_api.enums.RoleUser;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String name,
        String email,
        Instant ultimoAcesso,
        List<String> roles
) {}
