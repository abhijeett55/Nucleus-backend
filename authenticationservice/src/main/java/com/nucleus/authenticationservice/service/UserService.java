package com.nucleus.authenticationservice.service;

import com.nucleus.authenticationservice.dto.UserResponse;
import com.nucleus.authenticationservice.model.*;
import com.nucleus.authenticationservice.repository.*;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("User not found: " + email));
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User findOrCreateOAuthUser(String email, String name, User.AuthProvider provider) {
        return userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .email(email)
                                .name(name)
                                .provider(provider)
                                .build()
                ));
    }
    
    public UserResponse updateName(Long id, String name) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("User not found with id: " + id));

        user.setName(name);

        User savedUser = userRepository.save(user);

        return UserResponse.fromEntity(savedUser);
    }
}