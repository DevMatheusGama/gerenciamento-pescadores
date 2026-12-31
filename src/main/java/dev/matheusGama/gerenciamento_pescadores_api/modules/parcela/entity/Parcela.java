package dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.entity;

import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.entity.Pescador;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Parcela {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nomePescador;

    private String nomeMes;

    private int mes;

    private BigDecimal valor;

    private Boolean pago;

    private LocalDateTime dataPagamento;

    @ManyToOne
    @JoinColumn(name = "pescador_id")
    private Pescador pescador;
}
