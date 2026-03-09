package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();
    
    @Autowired
    private UserRepository repo;

    public User register(User user) {
        user.setPassword(bcrypt.encode(user.getPassword()));
        repo.save(user);
        return user;
    }

}
