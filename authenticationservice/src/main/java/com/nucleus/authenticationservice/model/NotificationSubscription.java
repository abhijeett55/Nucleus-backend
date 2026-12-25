package com.nucleus.authenticationservice.model;

import java.time.Instant;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "notification_subscriptions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    @Builder.Default
    private boolean subscribed = true;

    @Column(name = "subscribed_at", nullable = false)
    private Instant subscribedAt;

    @PrePersist
    @PreUpdate
    protected void touch() {
        this.subscribedAt = Instant.now();
    }
}