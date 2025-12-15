package com.travel.notification_service.service;

import com.travel.notification_service.dto.NotificationRequest;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public String sendNotification(NotificationRequest request) {

        // 👉 In real systems: Email/SMS/Push would go here
        System.out.println("📩 Sending notification to user ID: " + request.getUserId());
        System.out.println("Message: " + request.getMessage());

        return "Notification sent successfully!";
    }
}
