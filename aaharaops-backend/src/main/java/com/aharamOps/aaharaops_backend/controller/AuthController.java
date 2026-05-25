package com.aharamOps.aaharaops_backend.controller;

import com.aharamOps.aaharaops_backend.dto.RegisterRequest;
import com.aharamOps.aaharaops_backend.services.AuthService;
import org.springframework.web.bind.annotation.*;
import com.aharamOps.aaharaops_backend.dto.LoginRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public String postMethodName(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
