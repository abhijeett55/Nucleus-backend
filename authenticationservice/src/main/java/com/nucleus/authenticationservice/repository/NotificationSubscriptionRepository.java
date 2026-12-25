package com.nucleus.authenticationservice.repository;

import com.nucleus.authenticationservice.model.NotificationSubscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NotificationSubscriptionRepository extends JpaRepository<NotificationSubscription, Long> {
    Optional<NotificationSubscription> findByUserId(Long userId);
}