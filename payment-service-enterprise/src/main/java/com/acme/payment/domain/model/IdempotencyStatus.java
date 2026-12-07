package com.acme.payment.domain.model;

public enum IdempotencyStatus {
    PROCESSING,
    COMPLETED,
    FAILED
}
