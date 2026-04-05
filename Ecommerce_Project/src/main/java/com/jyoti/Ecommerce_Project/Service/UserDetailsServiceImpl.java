package com.jyoti.Ecommerce_Project.Service;
// package where this service class is stored

import com.jyoti.Ecommerce_Project.Entity.User;
// User entity (represents user table)

import com.jyoti.Ecommerce_Project.Repository.UserRepository;
// Repository to fetch user from database

import org.springframework.beans.factory.annotation.Autowired;
// used for dependency injection

import org.springframework.security.core.userdetails.*;
// contains UserDetails and UserDetailsService interfaces

import org.springframework.stereotype.Service;
// marks this class as service (business logic layer)

import java.util.Collections;
// used to return empty list for roles

@Service
// tells Spring this is a service class (auto-detected)
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    // inject repository to access user data from DB

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // method called by Spring Security during login
        // "email" is used as username here

        // Change "email" to whatever field you use for login
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
        // find user by email, if not found → throw exception

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),       // must be BCrypt encoded
                Collections.emptyList()   // roles/authorities (empty for now)
        );
        // return Spring Security User object with:
        // username → email
        // password → encoded password
        // roles → empty (no roles assigned)
    }
}