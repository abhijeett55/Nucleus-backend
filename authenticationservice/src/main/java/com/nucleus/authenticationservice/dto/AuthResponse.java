package com.nucleus.authenticationservice.dto;

public record AuthResponse(String token,
UserResponse user) {}