package com.backend.backend.models.DTO;

public final class AuthDtos {
    private AuthDtos() {}

    public record RegisterRequest(String username, String email, String password) {}
    public record LoginRequest(String email, String password) {}
    public record AuthResponse(String token) {}
}
