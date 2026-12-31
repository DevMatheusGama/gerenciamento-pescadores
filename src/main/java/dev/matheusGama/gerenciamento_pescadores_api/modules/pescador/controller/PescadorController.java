package dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.controller;

import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.request.PescadorRequest;
import dev.matheusGama.gerenciamento_pescadores_api.modules.parcela.dto.response.ParcelaResumoResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.dto.response.PescadorResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.pescador.service.PescadorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/pescadores")
@RequiredArgsConstructor
public class PescadorController {
    private final PescadorService pescadorService;

    @PostMapping
    public ResponseEntity<PescadorResponse> createPescador(@RequestBody @Valid PescadorRequest request) {
        return ResponseEntity.ok(pescadorService.createPescador(request));
    }

    @GetMapping
    public ResponseEntity<List<PescadorResponse>> findAllPescadores() {
        return ResponseEntity.ok(pescadorService.findAllPescadores());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PescadorResponse> findByPescadorId(@PathVariable UUID id) {
        return ResponseEntity.ok(pescadorService.findByPescadorId(id));
    }

    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<PescadorResponse> findByPescadorCpf(@PathVariable String cpf) {
        return ResponseEntity.ok(pescadorService.findByPescadorCpf(cpf));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PescadorResponse> updatePescador(@PathVariable UUID id, @RequestBody @Valid PescadorRequest request) {
        return ResponseEntity.ok(pescadorService.updatePescador(request, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePescador(@PathVariable UUID id) {
        pescadorService.deletePescador(id);

        return ResponseEntity.noContent().build();
    }
}
