package com.acme.payment.application.command;

import com.acme.payment.domain.valueobject.Currency;

import java.math.BigDecimal;

public record UpdatePaymentCommand(
        String paymentId,
        String serviceCode,
        String customerCode,
        BigDecimal amount,
        Currency currency,
        String channel,
        String status) {}