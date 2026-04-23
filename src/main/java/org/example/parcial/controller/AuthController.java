package org.example.parcial.controller;

import org.example.parcial.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> data) {

        String username = data.get("username");
        String rol = data.get("rol");

        // Simulación (para el parcial es suficiente)
        String token = jwtUtil.generarToken(username, rol);

        return Map.of("token", token);
    }
}