package com.backend.backend.controllers;

import com.backend.backend.models.DTO.AuthDtos.AuthResponse;
import com.backend.backend.models.DTO.AuthDtos.LoginRequest;
import com.backend.backend.models.DTO.AuthDtos.RegisterRequest;
import com.backend.backend.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
