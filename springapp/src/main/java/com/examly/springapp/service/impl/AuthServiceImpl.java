package com.examly.springapp.service.impl;

import java.time.LocalDateTime;
import java.util.Collections;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.dto.AuthResponse;
import com.examly.springapp.dto.LoginRequest;
import com.examly.springapp.dto.RegisterRequest;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.security.JwtService;
import com.examly.springapp.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;



    @Override
    public AuthResponse register(RegisterRequest request) {


        if(userRepository.existsByEmail(request.getEmail())) {

            throw new RuntimeException("Email already exists");

        }


        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );


        user.setRole(Role.USER);

        user.setCreatedAt(LocalDateTime.now());

        user.setStorageUsed(0L);



        userRepository.save(user);



        UserDetails userDetails =
                new org.springframework.security.core.userdetails.User(
                        user.getEmail(),
                        user.getPasswordHash(),
                        Collections.emptyList()
                );


        String token = jwtService.generateToken(userDetails);


        return new AuthResponse(token);

    }





    @Override
    public AuthResponse login(LoginRequest request) {


        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new RuntimeException("User not found")
                );



        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash())) {


            throw new RuntimeException("Invalid password");

        }



        UserDetails userDetails =
                new org.springframework.security.core.userdetails.User(
                        user.getEmail(),
                        user.getPasswordHash(),
                        Collections.emptyList()
                );



        String token = jwtService.generateToken(userDetails);



        return new AuthResponse(token);

    }

}