package com.smart.controller;

import com.smart.dto.AuthReq;

import securityConfig.JwtUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public String login(@RequestBody AuthReq authReq) {
        // Step 1: Authentication verify karo
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(authReq.getUsername(), authReq.getPassword())
        );
        
        // Step 2: Sahi hone par Token generate karo
        return jwtUtils.generateToken(authReq.getUsername());
    }
}