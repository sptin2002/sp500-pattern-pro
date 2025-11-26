// backend/src/main/java/com/sp500/patternpro/controller/AuthController.java
package com.sp500.patternpro.controller;

import com.sp500.patternpro.entity.User;
import com.sp500.patternpro.security.JwtService;
import com.sp500.patternpro.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest req) {
        User user = userService.authenticate(req.email(), req.password());
        String token = jwtService.generateToken(user.getEmail(), user.getId());
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody RegisterRequest req) {
        User user = userService.register(req.email(), req.name(), req.password());
        String token = jwtService.generateToken(user.getEmail(), user.getId());
        return ResponseEntity.ok(Map.of("token", token));
    }
}

record LoginRequest(String email, String password) {}
record RegisterRequest(String email, String name, String password) {}