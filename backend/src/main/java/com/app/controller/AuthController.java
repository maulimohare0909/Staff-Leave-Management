package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.app.service.AuthService;
import com.app.entity.User;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired private AuthService auth;

    @PostMapping("/register")
    public User register(@RequestBody User u){ return auth.register(u); }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest r){ return auth.login(r.getEmail(), r.getPassword()); }

    static class LoginRequest { public String email; public String password; public String getEmail(){return email;} public String getPassword(){return password;} }
}
