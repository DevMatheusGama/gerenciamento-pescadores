package dev.matheusGama.gerenciamento_pescadores_api.controller;

import java.util.List;

import dev.matheusGama.gerenciamento_pescadores_api.dto.response.ParcelaLinhaResponse;
import dev.matheusGama.gerenciamento_pescadores_api.service.ParcelaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parcelas")
public class ParcelaController {

    private final ParcelaService parcelaService;

    public ParcelaController(ParcelaService parcelaService) {
        this.parcelaService = parcelaService;
    }

    @GetMapping
    public List<ParcelaLinhaResponse> listar() {
        return parcelaService.listarTodas();
    }
}
