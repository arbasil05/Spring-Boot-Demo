package com.example.notes.controller;

import com.example.notes.model.User;
import com.example.notes.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service){
        this.service = service;
    }


    @PostMapping("/signup")
    public User signup(@RequestBody User user){
        return  service.signup(user);

    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody User user){
        String token = service.login(user.username,user.password);
        return Map.of("Token",token);
    }



}
