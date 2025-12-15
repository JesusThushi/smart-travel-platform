package com.travel.booking_service.service;

import com.travel.booking_service.dto.NotificationRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class NotificationClientService {

    private final WebClient webClient;

    @Value("${notification.service.url}")
    private String notificationServiceUrl;

    public NotificationClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    public void sendNotification(Long userId, String message) {

        NotificationRequest request = new NotificationRequest();
        request.setUserId(userId);
        request.setMessage(message);

        webClient.post()
                .uri(notificationServiceUrl + "/notifications/send")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
