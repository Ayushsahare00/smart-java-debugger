package com.smartdebugger.smart_debugger.controller;

import org.springframework.web.bind.annotation.*;
import com.smartdebugger.smart_debugger.service.AuthService;
import com.smartdebugger.smart_debugger.DTO.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}