package com.example.notification_service.service;

import com.example.notification_service.dto.UserNotificationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationListener {

    private final EmailService emailService;

    @KafkaListener(topics = "user-notification", groupId = "notification-group")
    public void consume(UserNotificationEvent event) {

        System.out.println("Sending Email...");

        emailService.sendEmail(
                event.getEmail(),
                event.getMessage()
        );

        System.out.println("Email Sent Successfully!");
    }
}