package com.example.mentor_connect.controller;

import com.example.mentor_connect.dto.RegisterRequest;
import com.example.mentor_connect.dto.LoginRequest;
import com.example.mentor_connect.dto.UserResponse;
import com.example.mentor_connect.service.AuthService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}