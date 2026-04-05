package com.jyoti.Ecommerce_Project.Controller;
// package where this controller class is stored

import com.jyoti.Ecommerce_Project.Entity.User;
// User entity (represents user table)

import com.jyoti.Ecommerce_Project.Repository.UserRepository;
// Repository to interact with database

import org.springframework.beans.factory.annotation.Autowired;
// used for dependency injection

import org.springframework.security.crypto.password.PasswordEncoder;
// used to encode (hash) password

import org.springframework.web.bind.annotation.*;
// contains REST API annotations

@RestController
// marks this class as REST controller (returns JSON/text response)

@CrossOrigin("*")
// allows requests from any frontend (CORS enabled)

public class SignupController {

    @Autowired
    private UserRepository userRepository;
    // inject repository to save user data in database

    @Autowired
    private PasswordEncoder passwordEncoder;
    // inject password encoder (from SecurityConfig)

    @PostMapping("/signup")
    // API endpoint for signup (HTTP POST request)
    public String signup(@RequestBody User user) {
        // get user data from request body (JSON → Java object)

        // Encode password before saving — NEVER store plain text
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // convert plain password into encrypted (secure) format

        userRepository.save(user);
        // save user into database

        return "User registered successfully!";
        // send success message as response
    }
}