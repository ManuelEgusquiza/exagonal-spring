package com.acme.payment.application.query;

import com.acme.payment.domain.valueobject.Currency;

import java.math.BigDecimal;
import java.time.Instant;

public record PaymentQuery(
        String paymentId,
        String serviceCode,
        String customerCode,
        BigDecimal amount,
        String currency,
        String channel,
        String createBy,
        String status,
        Instant createdAt,
        Instant updatedAt) {
}