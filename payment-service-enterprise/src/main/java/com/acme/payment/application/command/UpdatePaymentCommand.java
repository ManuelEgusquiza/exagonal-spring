package com.acme.payment.application.command;

import com.acme.payment.domain.valueobject.Currency;
import com.acme.payment.domain.valueobject.PaymentStatus;

import java.math.BigDecimal;

public record UpdatePaymentCommand(
        String paymentId,
        String serviceCode,
        String customerCode,
        BigDecimal amount,
        Currency currency,
        String channel,
        PaymentStatus status) {}