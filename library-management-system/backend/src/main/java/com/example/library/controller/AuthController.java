package com.example.library.controller;

import com.example.library.dto.AuthDtos.*;
import com.example.library.model.*;
import com.example.library.repository.UserRepository;
import com.example.library.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwt;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        if (users.existsByEmail(req.email())) return ResponseEntity.badRequest().body("Email already exists");
        User u = users.save(User.builder()
                .name(req.name()).email(req.email().toLowerCase())
                .password(encoder.encode(req.password())).role(Role.USER).build());
        return ResponseEntity.ok(new AuthResponse(jwt.generate(u.getEmail()), u.getId(), u.getName(), u.getEmail(), u.getRole().name()));
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        User u = users.findByEmail(req.email()).orElseThrow();
        return new AuthResponse(jwt.generate(u.getEmail()), u.getId(), u.getName(), u.getEmail(), u.getRole().name());
    }
}
