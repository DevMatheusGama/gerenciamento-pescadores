package dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.controller;

import java.util.List;
import java.util.UUID;

import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaLinhaResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaResumoResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.service.ParcelaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parcelas")
@RequiredArgsConstructor
public class ParcelaController {

    private final ParcelaService parcelaService;

    @GetMapping
    public List<ParcelaLinhaResponse> listar() {
        return parcelaService.listarTodas();
    }

    @PatchMapping("/{pescadorId}/parcela/{mes}/pagar")
    public ResponseEntity<ParcelaResumoResponse> pagarParcela(@PathVariable UUID pescadorId, @PathVariable long mes) {
        ParcelaResumoResponse parcela = parcelaService.pagarParcela(pescadorId, mes);
        return ResponseEntity.ok(parcela);
    }
}
