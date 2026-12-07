package com.acme.payment.domain.valueobject;

public record CustomerCode(String value) {

    public CustomerCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CustomerCode required");
        }
        value = value.trim().toUpperCase();
    }

}
