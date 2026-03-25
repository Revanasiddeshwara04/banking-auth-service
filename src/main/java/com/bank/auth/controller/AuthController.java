package com.bank.auth.controller;

import com.bank.auth.entity.User;
import com.bank.auth.model.AuthRequest;
import com.bank.auth.service.AuthService;
import com.bank.auth.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request){

        User user = service.login(request.getUsername());

        if(user != null && user.getPassword().equals(request.getPassword())){
            return jwtUtil.generateToken(user.getUsername());
        }

        return "Invalid Credentials";
    }

    @PostMapping("/register")
    public String register(@RequestBody User user){
        return service.register(user);
    }
}