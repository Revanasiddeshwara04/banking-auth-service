package com.bank.auth.service;

import com.bank.auth.entity.User;
import com.bank.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public String register(User user) {

        if(repo.existsByUsername(user.getUsername())){
            return "User already exists";
        }

        repo.save(user);
        return "User Registered Successfully";
    }

    public User login(String username){
        return repo.findByUsername(username).orElse(null);
    }
}