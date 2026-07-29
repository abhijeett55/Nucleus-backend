package com.nucleus.authenticationservice.service;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    @Value("{$JWT_SECRET}")
    private String jwtSecret;
    @Value("{JWT_EXPIRATION_ME:8640000}")
    private String jwtExpirationMs;

    private SecretKey signinKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes())
    }
}