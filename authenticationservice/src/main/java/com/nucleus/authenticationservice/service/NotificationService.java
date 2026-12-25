package com.nucleus.authenticationservice.service;
import com.nucleus.authenticationservice.model.*;
import com.nucleus.authenticationservice.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationSubscriptionRepository subscriptionRepository;
    private final EmailService emailService;

    
    public void subscribe(User user) {
        NotificationSubscription subscription = subscriptionRepository
                .findByUserId(user.getId())
                .orElse(NotificationSubscription.builder().user(user).build());

        subscription.setSubscribed(true);
        subscriptionRepository.save(subscription);

        emailService.sendNotificationOptInEmail(user.getEmail());
    }
}