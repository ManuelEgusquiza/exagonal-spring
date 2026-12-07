package com.acme.payment.domain.valueobject;

import com.acme.payment.application.exception.InvalidCurrencyException;

public enum Currency {
    PEN,
    USD,
    EUR;

    public static Currency from(String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidCurrencyException("La moneda es obligatoria" + value);
        }
        try {
            return Currency.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidCurrencyException("Moneda no soportada: " + value);
        }
    }
}
