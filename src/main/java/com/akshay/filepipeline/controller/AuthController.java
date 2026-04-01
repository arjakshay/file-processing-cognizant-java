package com.akshay.filepipeline.controller;

import com.akshay.filepipeline.config.JwtUtil;
import com.akshay.filepipeline.dto.AuthRequest;
import com.akshay.filepipeline.dto.AuthResponse;

import com.akshay.filepipeline.entity.User;
import com.akshay.filepipeline.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for authentication
 */
@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;


    /**
     * Login API → returns JWT token
     */
    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        User user = userService.getUserByUsername(request.username());

        // Compare encrypted password
        if (passwordEncoder.matches(request.password(), user.getPassword())) {

            String token = jwtUtil.generateToken(user.getUsername());
            return new AuthResponse(token);
        }

        throw new RuntimeException("Invalid username or password");
    }

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {

        userService.registerUser(request.username(), request.password());
        return "User registered successfully";
    }
}