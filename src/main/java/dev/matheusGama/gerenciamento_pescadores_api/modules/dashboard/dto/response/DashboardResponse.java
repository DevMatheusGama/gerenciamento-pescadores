package dev.matheusGama.gerenciamento_pescadores_api.modules.dashboard.dto.response;

import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.PagamentoMensalResponse;

import java.math.BigDecimal;
import java.util.List;

public record DashboardResponse(
        int totalPescadores,

        int parcelasPagas,
        int parcelasPendentes,

        BigDecimal totalArrecadado,

        List<PagamentoMensalResponse> pagamentosPorMes
) {}
