package com.example.medicareplus.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.medicareplus.dto.AuthRequest;
import com.example.medicareplus.model.User;
import com.example.medicareplus.repository.UserRepository;
import com.example.medicareplus.util.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // ==================== REGISTER ====================
    @PostMapping("/register")
    public Map<String, Object> registerUser(@RequestBody AuthRequest request) {

        Map<String, Object> response = new HashMap<>();

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            response.put("error", "Username already exists!");
            return response;
        }

        User user = new User(
                request.getUsername(),
                passwordEncoder.encode(request.getPassword()),
                "PATIENT"
        );

        userRepository.save(user);

        response.put("message", "User registered successfully!");
        return response;
    }

    // ==================== LOGIN ====================
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody AuthRequest request) {

        Map<String, Object> response = new HashMap<>();

        User user = userRepository.findByUsername(request.getUsername()).orElse(null);

        if (user == null) {
            response.put("error", "User not found!");
            return response;
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            response.put("error", "Incorrect password!");
            return response;
        }

        // Generate JWT
        String token = jwtUtil.generateToken(user.getUsername());

        response.put("token", token);
        response.put("role", user.getRole());
        response.put("username", user.getUsername());

        return response;
    }
}
