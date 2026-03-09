package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.service.JwtService;
import com.example.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {

    @Autowired
    private  UserService service;
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtService jwtService;

    
    @PostMapping("/register")
    public  User registerUser(@RequestBody User user)
    {
        return service.register(user);
    }

    @PostMapping("/login")
    public String userLogin(@RequestBody User user) {
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword())
        );
        if(auth.isAuthenticated()) {
            return  jwtService.generateToken(user.getUsername());
        } else {
            return "Invalid user credentials!";
        }
    }
    
    
}
