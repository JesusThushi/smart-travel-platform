package com.travel.notification_service.controller;

import com.travel.notification_service.dto.NotificationRequest;
import com.travel.notification_service.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequest request) {
        String response = service.sendNotification(request);
        return ResponseEntity.ok(response);
    }
}
