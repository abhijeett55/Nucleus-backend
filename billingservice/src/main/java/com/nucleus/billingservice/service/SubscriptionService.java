package com.nucleus.billingservice.service;

import com.nucleus.billingservice.dto.SubscriptionDto;

public interface SubscriptionService {
    SubscriptionDto getCurrentSubscription(String userId);
    SubscriptionDto upgrade(String userId, String planKey);
}