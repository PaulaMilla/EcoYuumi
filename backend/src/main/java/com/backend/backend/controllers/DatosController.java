package com.backend.backend.controllers;

import com.backend.backend.models.DTO.EquipoDTO;
import com.backend.backend.models.DTO.PartidaDTO;
import com.backend.backend.models.DTO.TorneoDTO;
import com.backend.backend.models.DTO.UsuarioDTO;
import com.backend.backend.services.DatosService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/datos")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:4173", "http://localhost:3000"})
public class DatosController {

    private final DatosService datosService;

    public DatosController(DatosService datosService) {
        this.datosService = datosService;
    }

    @GetMapping("/equipos")
    public List<EquipoDTO> obtenerEquipos() {
        return datosService.obtenerEquipos();
    }

    @GetMapping("/partidas")
    public List<PartidaDTO> obtenerPartidas() {
        return datosService.obtenerPartidas();
    }

    @GetMapping("/torneos")
    public List<TorneoDTO> obtenerTorneos() {
        return datosService.obtenerTorneos();
    }

    @GetMapping("/usuarios")
    public List<UsuarioDTO> obtenerUsuarios() {
        return datosService.obtenerUsuarios();
    }
}
