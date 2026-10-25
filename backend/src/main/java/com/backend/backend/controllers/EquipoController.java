package com.backend.backend.controllers;

import com.backend.backend.models.DTO.EquipoDTO;
import com.backend.backend.models.DTO.UsuarioDTO;
import com.backend.backend.models.DTO.ResourceDtos.EquipoRequest;
import com.backend.backend.models.DTO.ResourceDtos.MiembroRequest;
import com.backend.backend.services.EquipoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipos")
public class EquipoController {
    private final EquipoService service;

    public EquipoController(EquipoService service) { this.service = service; }

    @GetMapping("/{id}")
    public EquipoDTO find(@PathVariable Integer id) { return service.find(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipoDTO create(@RequestBody EquipoRequest request) { return service.create(request); }

    @PostMapping("/{id}/miembros")
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioDTO addMember(@PathVariable Integer id, @RequestBody MiembroRequest request) {
        return service.addMember(id, request);
    }

    @GetMapping("/{id}/miembros")
    public List<UsuarioDTO> members(@PathVariable Integer id) { return service.members(id); }
}
