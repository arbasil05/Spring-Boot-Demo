package com.example.authdemo.controller;

import org.springframework.web.bind.annotation.*;

import java.security.Principal;


@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(Principal principal) {
        return "Hello " + principal.getName();
    }
}