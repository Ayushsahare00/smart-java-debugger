package com.smartdebugger.smart_debugger.service;

import com.smartdebugger.smart_debugger.DTO.RegisterRequest;
import com.smartdebugger.smart_debugger.DTO.LoginRequest;
import com.smartdebugger.smart_debugger.DTO.AuthResponse;
import com.smartdebugger.smart_debugger.model.User;
import com.smartdebugger.smart_debugger.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // REGISTER
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return new AuthResponse(false, "Username already exists");
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return new AuthResponse(false, "Email already registered");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return new AuthResponse(true, "User registered successfully");
    }

    // LOGIN
    public AuthResponse login(LoginRequest request) {

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElse(null);

        if (user == null) {
            return new AuthResponse(false, "User not found");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return new AuthResponse(false, "Invalid password");
        }

        return new AuthResponse(true, "Login successful");
    }
}