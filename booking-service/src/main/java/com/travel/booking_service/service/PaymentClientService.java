package com.travel.booking_service.service;

import com.travel.booking_service.dto.Payment;
import com.travel.booking_service.dto.PaymentRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class PaymentClientService {

    private final WebClient webClient;

    public PaymentClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    public Payment payBooking(Long bookingId, double amount) {

        PaymentRequest request = new PaymentRequest();
        request.setBookingId(bookingId);
        request.setAmount(amount);

        try {
            return webClient.post()
                    .uri("http://localhost:8085/payments/pay")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(Payment.class)
                    .block();
        } catch (Exception e) {
            System.out.println("❌ Payment service error: " + e.getMessage());
            return null;
        }
    }
}
