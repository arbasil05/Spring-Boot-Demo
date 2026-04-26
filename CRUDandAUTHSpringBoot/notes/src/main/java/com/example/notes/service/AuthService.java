package com.example.notes.service;

import com.example.notes.model.User;
import com.example.notes.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;
    private final JwtService jwtService;

    public  AuthService(UserRepository repo,JwtService jwtService){
        this.repo = repo;
        this.jwtService = jwtService;
    }

    public User signup(User user){
        return repo.save(user);
    }

    public String login(String username,String password){
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!user.password.equals(password)){
            throw new RuntimeException("Invalid Credentials");
        }

        return jwtService.generateToken(username);
    }
}
