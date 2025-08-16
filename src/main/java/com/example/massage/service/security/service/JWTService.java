package com.example.massage.service.security.service;


import com.example.massage.service.model.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface JWTService {

    String generateToken(User user);
    String generateToken(UserDetails userDetails);
    String extractUserName(String token);
    boolean validateToken(String token, UserDetails userDetails);
}
