package com.acme.payment.application.command;

import com.acme.payment.domain.valueobject.Currency;

import java.math.BigDecimal;

public record CreatePaymentCommand(
        String serviceCode,
        String customerCode,
        BigDecimal amount,
        Currency currency,
        String channel) {
}