package com.travel.payment_service.controller;

import com.travel.payment_service.dto.PaymentRequest;
import com.travel.payment_service.entity.Payment;
import com.travel.payment_service.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/pay")
    public ResponseEntity<Payment> pay(@RequestBody PaymentRequest request) {
        Payment payment = service.processPayment(request);
        return ResponseEntity.ok(payment);
    }
}
