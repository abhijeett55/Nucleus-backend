package com.nucleus.billingservice.dto;

import com.nucleus.billingservice.model.Subscription;

import java.time.Instant;

public record SubscriptionDto(
        String userId,
        String planKey,
        String status,
        Instant startedAt,
        Instant updatedAt
) {
    public static SubscriptionDto fromEntity(Subscription sub) {
        return new SubscriptionDto(
                sub.getUserId(),
                sub.getPlanKey(),
                sub.getStatus().name().toLowerCase(),
                sub.getStartedAt(),
                sub.getUpdatedAt()
        );
    }
}