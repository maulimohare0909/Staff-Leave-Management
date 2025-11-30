package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.app.repository.UserRepository;
import com.app.entity.User;
import java.util.Optional;
import com.app.security.JwtUtil;

@Service
public class AuthService {
    @Autowired private UserRepository userRepo;
    @Autowired private JwtUtil jwt;

    public String login(String email, String password){
        Optional<User> u = userRepo.findByEmail(email);
        if(u.isPresent() && u.get().getPassword().equals(password)){
            return jwt.generateToken(email, u.get().getRole());
        }
        throw new RuntimeException("Invalid credentials");
    }

    public User register(User user){
        user.setRole("EMPLOYEE");
        return userRepo.save(user);
    }
}
