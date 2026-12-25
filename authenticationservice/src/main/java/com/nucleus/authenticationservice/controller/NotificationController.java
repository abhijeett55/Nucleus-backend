package com.nucleus.authenticationservice.controller;

import com.nucleus.authenticationservice.model.*;
import com.nucleus.authenticationservice.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/subscribe")
    public ResponseEntity<String> subscribeToNotifications(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        notificationService.subscribe(user);
        return ResponseEntity.ok("Confirmation email sent to " + user.getEmail());
    }
}