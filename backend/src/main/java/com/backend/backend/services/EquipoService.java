package com.backend.backend.services;

import com.backend.backend.models.DTO.EquipoDTO;
import com.backend.backend.models.DTO.UsuarioDTO;
import com.backend.backend.models.DTO.ResourceDtos.EquipoRequest;
import com.backend.backend.models.DTO.ResourceDtos.MiembroRequest;
import com.backend.backend.models.entities.Equipo;
import com.backend.backend.models.entities.Usuario;
import com.backend.backend.models.enums.RolUsuario;
import com.backend.backend.models.enums.RolJugador;
import com.backend.backend.repositories.EquipoRepository;
import com.backend.backend.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class EquipoService {
    private final EquipoRepository equipos;
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;

    public EquipoService(EquipoRepository equipos, UsuarioRepository usuarios, PasswordEncoder encoder) {
        this.equipos = equipos;
        this.usuarios = usuarios;
        this.encoder = encoder;
    }

    public EquipoDTO find(Integer id) {
        return EquipoDTO.fromEntity(equipos.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado")));
    }

    public EquipoDTO create(EquipoRequest request) {
        return EquipoDTO.fromEntity(equipos.save(new Equipo(request.name(), request.tag(),
                request.logoUrl(), request.dateCreation() == null ? LocalDate.now() : request.dateCreation())));
    }

    @Transactional
    public UsuarioDTO addMember(Integer id, MiembroRequest request) {
        Equipo equipo = equipos.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipo no encontrado"));
        if (usuarios.existsByEmail(request.email()) || usuarios.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email o username ya registrado");
        }
        Usuario member = new Usuario(equipo, request.username(), request.email(), encoder.encode(request.password()),
                request.eloPeak(), request.hs(), request.mainRol() == null ? RolJugador.DUELISTA : request.mainRol(),
                request.capitan());
        member.setAuthRole(RolUsuario.JUGADOR);
        return UsuarioDTO.fromEntity(usuarios.save(member));
    }

    public List<UsuarioDTO> members(Integer id) {
        return usuarios.findAll().stream().filter(user -> user.getEquipo() != null
                && user.getEquipo().getIdEquipo().equals(id)).map(UsuarioDTO::fromEntity).toList();
    }
}
