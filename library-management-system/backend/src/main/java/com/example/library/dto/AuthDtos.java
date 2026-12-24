package com.example.library.dto;

import jakarta.validation.constraints.*;

public class AuthDtos {
    public record RegisterRequest(
            @NotBlank String name,
            @Email @NotBlank String email,
            @Size(min=6) String password) {}

    public record LoginRequest(@Email String email, @NotBlank String password) {}

    public record AuthResponse(String token, Long userId, String name, String email, String role) {}
}
