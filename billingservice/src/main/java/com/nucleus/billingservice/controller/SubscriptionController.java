package com.nucleus.billingservice.controller;

import com.nucleus.billingservice.dto.SubscriptionDto;
import com.nucleus.billingservice.dto.UpgradeRequest;
import com.nucleus.billingservice.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping("/me")
    public SubscriptionDto getCurrentSubscription(@RequestParam String userId) {
        return subscriptionService.getCurrentSubscription(userId);
    }

    @PostMapping("/upgrade")
    public SubscriptionDto upgrade(
            @RequestParam String userId,
            @Valid @RequestBody UpgradeRequest request) {
        return subscriptionService.upgrade(userId, request.planKey());
    }
}