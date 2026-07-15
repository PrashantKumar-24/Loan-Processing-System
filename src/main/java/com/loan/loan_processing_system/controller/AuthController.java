package com.loan.loan_processing_system.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.loan.loan_processing_system.dto.LoginRequest;
import com.loan.loan_processing_system.entity.User;
import com.loan.loan_processing_system.repository.UserRepository;
import com.loan.loan_processing_system.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository repository;

    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody LoginRequest request) {

        User user = repository
                .findByEmail(request.getEmail())
                .orElseThrow();

        if (!user.getPassword()
                .equals(request.getPassword())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        String token =
                JwtUtil.generateToken(
                        user.getEmail());

        Map<String, String> response =
                new HashMap<>();

        response.put("token", token);

        return response;
    }
}