package com.nucleus.authenticationservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    
    @Async
    public void sendNotificationOptInEmail(String toEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("You're subscribed to Nucleus notifications");
        message.setText(
            "Hi,\n\n" +
            "You've successfully opted in to notifications on Nucleus.\n" +
            "You'll now receive updates here whenever there's activity " +
            "on your templates, billing, or account.\n\n" +
            "If this wasn't you, you can turn notifications off anytime " +
            "from your account settings.\n\n" +
            "— The Nucleus Team"
        );
        mailSender.send(message);
    }
}