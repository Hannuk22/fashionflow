package com.hannuk.fashionflow.controller;

import com.hannuk.fashionflow.dto.AuthRequest;
import com.hannuk.fashionflow.dto.AuthResponse;
import com.hannuk.fashionflow.dto.RegisterRequest;
import com.hannuk.fashionflow.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request) {
        String token = authService.register(
                request.getUsername(),
                request.getEmail(),
                request.getPassword());
        return ResponseEntity.ok(
                new AuthResponse(token, request.getUsername(), "Registration successful"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody AuthRequest request) {
        String token = authService.login(
                request.getUsername(),
                request.getPassword());
        return ResponseEntity.ok(
                new AuthResponse(token, request.getUsername(), "Login successful"));
    }
}