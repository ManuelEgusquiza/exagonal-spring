package com.acme.payment.infrastructure.persistence.mapper;

import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.domain.valueobject.*;
import com.acme.payment.infrastructure.persistence.document.PaymentDocument;

public final class PaymentDocumentMapper {

    private PaymentDocumentMapper() {
    }

    public static PaymentDocument toDocument(Payment payment) {

        return PaymentDocument.builder()
                .paymentId(payment.paymentId().value())
                //.idempotencyKey(payment.i)
                .serviceCode(payment.serviceCode().value())
                .customerCode(payment.customerCode().value())
                .amount(payment.money().amount())
                .currency(payment.money().currency().name())
                .channel(payment.channel())
                .createdBy(payment.createdBy())
                .status(payment.status().name())
                .createdAt(payment.createdAt())
                .updatedAt(payment.updatedAt())
                .build();
    }

    public static Payment toDomain(PaymentDocument document) {

        return Payment.restore(
                new PaymentId(document.getPaymentId()),
                new ServiceCode(document.getServiceCode()),
                new CustomerCode(document.getCustomerCode()),
                new Money(document.getAmount(),
                        Currency.valueOf(document.getCurrency())),
                document.getChannel(),
                document.getCreatedBy(),
                PaymentStatus.valueOf(document.getStatus()),
                document.getCreatedAt(),
                document.getUpdatedAt());
    }


    public static PaymentQuery toQuery(PaymentDocument document) {

        return new PaymentQuery(
                document.getPaymentId(),
                document.getServiceCode(),
                document.getCustomerCode(),
                document.getAmount(),
                document.getCurrency(),
                document.getChannel(),
                document.getCreatedBy(),
                document.getStatus(),
                document.getCreatedAt(),
                document.getUpdatedAt()
        );
    }

}
