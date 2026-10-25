package com.backend.backend.services;

import com.backend.backend.models.DTO.AuthDtos.AuthResponse;
import com.backend.backend.models.DTO.AuthDtos.LoginRequest;
import com.backend.backend.models.DTO.AuthDtos.RegisterRequest;
import com.backend.backend.models.entities.Usuario;
import com.backend.backend.models.enums.RolJugador;
import com.backend.backend.models.enums.RolUsuario;
import com.backend.backend.repositories.UsuarioRepository;
import com.backend.backend.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {
    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository usuarios, PasswordEncoder encoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        if (usuarios.existsByEmail(request.email()) || usuarios.existsByUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email o username ya registrado");
        }
        Usuario user = new Usuario(null, request.username(), request.email(), encoder.encode(request.password()),
                "Sin clasificar", 0, RolJugador.DUELISTA, false);
        user.setAuthRole(RolUsuario.JUGADOR);
        usuarios.save(user);
        return login(new LoginRequest(request.email(), request.password()));
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));
        var principal = User.withUsername(request.email()).password("").authorities("ROLE_JUGADOR").build();
        Usuario user = usuarios.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
        principal = User.withUsername(user.getEmail()).password(user.getPassword())
                .authorities("ROLE_" + user.getAuthRole().name()).build();
        return new AuthResponse(jwtService.generateToken(principal));
    }
}
