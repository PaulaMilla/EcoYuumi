package com.backend.backend.controllers;

import com.backend.backend.models.DTO.UsuarioDTO;
import com.backend.backend.models.entities.Usuario;
import com.backend.backend.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioRepository usuarios;

    public UsuarioController(UsuarioRepository usuarios) { this.usuarios = usuarios; }

    @GetMapping("/{id}")
    public UsuarioDTO find(@PathVariable Integer id) {
        Usuario user = usuarios.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
        return UsuarioDTO.fromEntity(user);
    }
}
