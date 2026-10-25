package com.backend.backend.controllers;

import com.backend.backend.models.DTO.PartidaDTO;
import com.backend.backend.models.DTO.ResourceDtos.ResultadoRequest;
import com.backend.backend.services.PartidaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/partidas")
public class PartidaController {
    private final PartidaService service;

    public PartidaController(PartidaService service) { this.service = service; }

    @PutMapping("/{id}/resultado")
    public PartidaDTO registerResult(@PathVariable Integer id, @RequestBody ResultadoRequest request) {
        return service.registerResult(id, request);
    }
}
