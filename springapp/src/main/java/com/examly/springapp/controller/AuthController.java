package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.dto.JwtResponse;
import com.examly.springapp.dto.LoginRequest;
import com.examly.springapp.dto.RegisterRequest;
import com.examly.springapp.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
@Tag(name = "Authentication Controller", description = "User Registration and Login APIs")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Operation(summary = "Register New User")
    @PostMapping("/register")
    public JwtResponse register(@RequestBody RegisterRequest request) {

        return authService.register(request);

    }

    @Operation(summary = "User Login")
    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {

        return authService.login(request);

    }

}