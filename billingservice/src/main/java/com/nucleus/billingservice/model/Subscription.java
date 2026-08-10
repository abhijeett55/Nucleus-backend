package com.nucleus.billingservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "subscriptions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {

    @Id
    private String id;

    @Indexed(unique = true)
    private String userId;

    private String planKey;

    private SubscriptionStatus status;

    private Instant startedAt;
    private Instant updatedAt;

    public enum SubscriptionStatus {
        ACTIVE,
        PENDING_PAYMENT,
        CANCELLED
    }
}