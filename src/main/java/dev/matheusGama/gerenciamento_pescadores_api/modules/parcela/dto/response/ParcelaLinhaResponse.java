package dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record ParcelaLinhaResponse(
        @JsonProperty("pescador_id") UUID pescadorId,
        @JsonProperty("pescador_nome") String pescadorNome,
        int mes,
        BigDecimal valor,
        boolean pago,
        LocalDateTime dataPagamento
) {}
