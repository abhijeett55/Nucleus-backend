package com.nucleus.authenticationservice.dto;

import com.nucleus.authenticationservice.model.User;

public record UserResponse (
    Long id,
    String email,
    String name,
    String provider
) {
    public static UserResponse fromEntity(User user) {
        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getEmail(),
            user.getProvider().name().toLowerCase()
        );
    }
}