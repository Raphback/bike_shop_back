package com.ecommerce.bikeshop.controller;

import com.ecommerce.bikeshop.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login() {
        // Dans une vraie application, on vérifierait username/password ici.
        // Pour cet exercice, on génère un token pour un utilisateur "admin".
        String token = jwtService.generateToken("admin");
        return ResponseEntity.ok(Collections.singletonMap("token", token));
    }
}
