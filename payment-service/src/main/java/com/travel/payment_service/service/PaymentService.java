package com.travel.payment_service.service;

import com.travel.payment_service.dto.PaymentRequest;
import com.travel.payment_service.entity.Payment;
import com.travel.payment_service.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment processPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setBookingId(request.getBookingId());
        payment.setAmount(request.getAmount());
        payment.setStatus("SUCCESS"); // simulate payment success

        return repository.save(payment);
    }
}

