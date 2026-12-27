package com.example.payment.service;

import com.example.payment.dto.CreatePaymentRequest;
import com.example.payment.model.Payment;
import com.example.payment.model.PaymentStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class PaymentService {
    private final ConcurrentMap<String, Payment> payments = new ConcurrentHashMap<>();

    public Payment create(CreatePaymentRequest request) {
        // Demo only: this simulates a successful payment.
        // It does NOT charge a card or connect to a payment provider.
        Payment payment = new Payment(
                UUID.randomUUID().toString(),
                request.amount(),
                request.currency().toUpperCase(),
                request.description(),
                PaymentStatus.SUCCESS,
                Instant.now()
        );
        payments.put(payment.id(), payment);
        return payment;
    }

    public List<Payment> findAll() {
        return payments.values().stream()
                .sorted(Comparator.comparing(Payment::createdAt).reversed())
                .toList();
    }

    public Payment findById(String id) {
        return payments.get(id);
    }
}
