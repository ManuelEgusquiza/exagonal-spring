package com.acme.payment.application.query;

import com.acme.payment.domain.valueobject.PaymentStatus;

public record SearchPaymentsQuery(String serviceCode,
                                  PaymentStatus status,
                                  int page,
                                  int size) {
}
