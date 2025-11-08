package com.bproj.main.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bproj.main.dto.AuthRequest;
import com.bproj.main.dto.Authresponse;
import com.bproj.main.model.User_Test;
import com.bproj.main.repository.UserRepositoryTest;
import com.bproj.main.security.JwtUtil;
import com.bproj.main.service.UserTestService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepositoryTest userRepository;
    private final UserTestService userService;
    private final JwtUtil jwtUtil; // ✅ inject JwtUtil (non-static bean)

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User_Test user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email already registered");
        }
        User_Test saved = userService.registerUser(user);
        return ResponseEntity.status(201).body(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        var userOpt = userRepository.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        var user = userOpt.get();
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        if (!encoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Invalid email or password");
        }

        // ✅ Generate JWT using the injected JwtUtil instance
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        return ResponseEntity.ok(new Authresponse(token, user.getRole()));
    }
}
