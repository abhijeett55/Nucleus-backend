package com.nucleus.authenticationservice.controller;

import com.nucleus.authenticationservice.dto.*;
import com.nucleus.authenticationservice.service.*;
import com.nucleus.authenticationservice.model.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.signup(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    // @GetMapping("/profile")
    // public ResponseEntity<UserResponse> getCurrentUser(@AuthenticationPrincipal User user) {
    //     UserResponse response = UserResponse.fromEntity(user);
    //     return ResponseEntity.ok(response);
    // }
    
    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getCurrentUser(@AuthenticationPrincipal User user) {
        UserResponse response = UserResponse.fromEntity(user);
        return ResponseEntity.ok(response);
    }
}