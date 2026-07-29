package com.nucleus.authenticationservice.controller;

import com.nucleus.authenticationservice.dto.*;

import com.nucleus.authenticationservice.model.*;
import com.nucleus.authenticationservice.service.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/users/profile — same data as /api/auth/me, kept here for a natural
    // home once you add more user-management endpoints below (settings, etc.)
    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(UserResponse.fromEntity(user));
    }

    @PatchMapping("/profile")
    public ResponseEntity<UserResponse> updateProfile(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody UpdateProfileRequest request
    ) {
        UserResponse updated = userService.updateName(user.getId(), request.name());
        return ResponseEntity.ok(updated);
    }
}