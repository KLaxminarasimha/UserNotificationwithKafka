package com.example.user_service.service;

import com.example.user_service.dto.UserNotificationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationProducer {

    private final KafkaTemplate<String, UserNotificationEvent> kafkaTemplate;
    private static final String TOPIC = "user-notification";

    public void sendNotification(UserNotificationEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}