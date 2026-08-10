package com.nucleus.billingservice.service;

import com.nucleus.billingservice.dto.SubscriptionDto;
import com.nucleus.billingservice.exception.PlanNotFoundException;
import com.nucleus.billingservice.model.Subscription;
import com.nucleus.billingservice.repository.PlanRepository;
import com.nucleus.billingservice.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private static final String DEFAULT_PLAN_KEY = "build";

    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;

    @Override
    public SubscriptionDto getCurrentSubscription(String userId) {
        Subscription sub = subscriptionRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultSubscription(userId));
        return SubscriptionDto.fromEntity(sub);
    }

    @Override
    public SubscriptionDto upgrade(String userId, String planKey) {
        // Confirm the plan actually exists before switching anyone onto it.
        planRepository.findByPlanKey(planKey)
                .orElseThrow(() -> new PlanNotFoundException("No plan found with key: " + planKey));

        Subscription sub = subscriptionRepository.findByUserId(userId)
                .orElseGet(() -> createDefaultSubscription(userId));

        sub.setPlanKey(planKey);
        sub.setStatus(Subscription.SubscriptionStatus.ACTIVE);
        sub.setUpdatedAt(Instant.now());

        Subscription saved = subscriptionRepository.save(sub);
        return SubscriptionDto.fromEntity(saved);
    }

    private Subscription createDefaultSubscription(String userId) {
        Instant now = Instant.now();
        Subscription sub = Subscription.builder()
                .userId(userId)
                .planKey(DEFAULT_PLAN_KEY)
                .status(Subscription.SubscriptionStatus.ACTIVE)
                .startedAt(now)
                .updatedAt(now)
                .build();
        return subscriptionRepository.save(sub);
    }
}