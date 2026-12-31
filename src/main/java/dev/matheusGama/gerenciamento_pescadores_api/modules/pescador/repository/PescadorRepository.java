package dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.repository;

import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.entity.Pescador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PescadorRepository extends JpaRepository<Pescador, UUID> {
    Optional<Pescador> findByCpf(String cpf);
    long count();
}
