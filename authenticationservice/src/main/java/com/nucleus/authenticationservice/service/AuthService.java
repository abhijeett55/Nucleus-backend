package com.nucleus.authenticationservice.service;

import com.nucleus.authenticationservice.repository.*;
import com.nucleus.authenticationservice.model.*;
import com.nucleus.authenticationservice.security.*;
import com.nucleus.authenticationservice.dto.*;
import com.nucleus.authenticationservice.exception.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse signup(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("An account with this email already exists.");
        }

        User user = User.builder()
                .email(request.email())
                .name(request.name())
                .passwordHash(passwordEncoder.encode(request.password()))
                .provider(User.AuthProvider.LOCAL)
                .build();

        User saved = userRepository.save(user);

        String token = jwtService.generateToken(saved);
        return new AuthResponse(token, UserResponse.fromEntity(saved));
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new InvalidCredentialsException("Incorrect email or password."));

        if (user.getPasswordHash() == null) {
            // Account was created via OAuth and has no local password set.
            throw new InvalidCredentialsException(
                    "This account signs in with " + user.getProvider().name().toLowerCase() + ". Use that instead."
            );
        }

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Incorrect email or password.");
        }

        String token = jwtService.generateToken(user);
        return new AuthResponse(token, UserResponse.fromEntity(user));
    }

    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new InvalidCredentialsException("User not found."));
        return UserResponse.fromEntity(user);
    }
}