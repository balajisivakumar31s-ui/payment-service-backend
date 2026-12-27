package com.example.payment.model;

import java.math.BigDecimal;
import java.time.Instant;

public record Payment(
        String id,
        BigDecimal amount,
        String currency,
        String description,
        PaymentStatus status,
        Instant createdAt
) {}
