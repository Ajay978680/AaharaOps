package com.aharamOps.aaharaops_backend.controller;

import com.aharamOps.aaharaops_backend.controller.CreateAdminRequest;
import com.aharamOps.aaharaops_backend.services.AuthService;


import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;


@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AuthService authService;

    public AdminController(
            AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/create-admin")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public String createAdmin(
            @RequestBody CreateAdminRequest request) {

        return authService.createAdmin(request);
    }
}