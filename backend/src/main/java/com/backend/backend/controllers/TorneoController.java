package com.backend.backend.controllers;

import com.backend.backend.models.DTO.PartidaDTO;
import com.backend.backend.models.DTO.TorneoDTO;
import com.backend.backend.models.DTO.InscripcionDTO;
import com.backend.backend.models.DTO.ResourceDtos.*;
import com.backend.backend.services.TorneoService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/torneos")
public class TorneoController {
    private final TorneoService service;

    public TorneoController(TorneoService service) {
        this.service = service;
    }

    @GetMapping
    public List<TorneoDTO> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public TorneoDTO find(@PathVariable Integer id) { return TorneoDTO.fromEntity(service.find(id)); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TorneoDTO create(@RequestBody TorneoRequest request) { return service.create(request); }

    @PostMapping("/{id}/inscripciones")
    @ResponseStatus(HttpStatus.CREATED)
    public InscripcionDTO register(@PathVariable Integer id, @RequestBody InscripcionRequest request,
                                   Authentication authentication) {
        return service.register(id, request, authentication.getName());
    }

    @PostMapping("/{id}/bracket")
    public List<PartidaDTO> generateBracket(@PathVariable Integer id) { return service.generateBracket(id); }

    @GetMapping("/{id}/partidas")
    public List<PartidaDTO> matches(@PathVariable Integer id) { return service.matches(id); }
}
