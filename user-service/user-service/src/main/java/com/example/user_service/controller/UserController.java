package com.example.user_service.controller;

import com.example.user_service.dto.UserNotificationEvent;
import com.example.user_service.service.NotificationProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final NotificationProducer producer;

    @PostMapping("/register")
    public String registerUser(@RequestBody UserNotificationEvent event) {
        producer.sendNotification(event);
        return "User Registered & Notification Sent!";
    }
}