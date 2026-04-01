package com.akshay.filepipeline.service.impl;

import com.akshay.filepipeline.entity.User;
import com.akshay.filepipeline.repository.UserRepository;
import com.akshay.filepipeline.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(String username, String password) {

        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password)) // 🔐 encrypt password
                .role("USER")
                .build();

        return repository.save(user);
    }

    @Override
    public User getUserByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}