package dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.repository;

import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.entity.Parcela;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ParcelaRepository extends JpaRepository<Parcela, UUID> {
    @Query("""
        SELECT p FROM Parcela p
        JOIN FETCH p.pescador
        ORDER BY p.mes DESC, p.pescador.nome ASC
        """)
    List<Parcela> findAllComPescador();
}
