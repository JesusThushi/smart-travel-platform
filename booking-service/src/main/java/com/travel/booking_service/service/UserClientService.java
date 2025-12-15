package com.travel.booking_service.service;

import com.travel.booking_service.dto.UserDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class UserClientService {

    private final WebClient webClient;

    @Value("${user.service.url}")
    private String userServiceUrl;

    // 🔥 MANUAL CONSTRUCTOR (Spring injects WebClient here)
    public UserClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    public UserDto getUserById(Long userId) {
        try {
            return webClient.get()
                    .uri(userServiceUrl + "/users/{id}", userId)
                    .retrieve()
                    .bodyToMono(UserDto.class)
                    .block();
        } catch (Exception e) {
            System.out.println("❌ User service error: " + e.getMessage());
            return null;
        }
    }

}
