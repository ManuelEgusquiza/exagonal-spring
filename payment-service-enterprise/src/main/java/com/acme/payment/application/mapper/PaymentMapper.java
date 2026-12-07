package com.acme.payment.application.mapper;

import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.domain.aggregate.Payment;

public final class PaymentMapper {
    private PaymentMapper() {}

    public static PaymentQuery toQuery(Payment payment) {
        return new PaymentQuery(
                payment.paymentId().value(),
                payment.serviceCode().value(),
                payment.customerCode().value(),
                payment.money().amount(),
                payment.money().currency().name(),
                payment.channel(),
                payment.createdBy(),
                payment.status().name(),
                payment.createdAt(),
                payment.updatedAt());
    }

}
