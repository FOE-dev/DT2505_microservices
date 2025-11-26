package com.example.authentication_service.controller;

import com.example.authentication_service.service.JwtService;
import com.example.authentication_service.service.JwtService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String username, @RequestParam String password) {
        // Giả lập xác thực
        if ("admin".equals(username) && "123".equals(password)) {
            String token = jwtService.generateToken(username);
            return Map.of("token", token);
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}
