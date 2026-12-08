package com.acme.payment.domain.aggregate;

import com.acme.payment.domain.event.DomainEvent;
import com.acme.payment.domain.event.PaymentCreatedEvent;
import com.acme.payment.domain.valueobject.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Payment {

    private final PaymentId paymentId;
    private final ServiceCode serviceCode;
    private final CustomerCode customerCode;
    private Money money;
    private String channel;
    private PaymentStatus status;
    private final Instant createdAt;
    private Instant updatedAt;
    private final List<DomainEvent> domainEvents;
    private final String createdBy;
    private String updatedBy;

    private Payment(
            PaymentId paymentId,
            ServiceCode serviceCode,
            CustomerCode customerCode,
            Money money,
            String channel,
            String createdBy,
            PaymentStatus status,
            Instant createdAt,
            Instant updatedAt
    ) {

        this.paymentId = Objects.requireNonNull(paymentId, "paymentId es obligatorio");
        this.serviceCode = serviceCode; //Objects.requireNonNull(serviceCode, "serviceCode es obligatorio");
        this.customerCode = Objects.requireNonNull(customerCode, "customerCode es obligatorio");
        this.money = Objects.requireNonNull(money, "money es obligatorio");
        // this.channel = Objects.requireNonNull(channel, "channel es obligatorio");
        this.channel = channel;
        this.status = Objects.requireNonNull(status, "status es obligatorio");
        this.createdBy = createdBy;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt es obligatorio");
        this.updatedAt = Objects.requireNonNull(updatedAt, "updatedAt es obligatorio");
        this.domainEvents = new ArrayList<>();
    }

    public static Payment create(ServiceCode serviceCode,
                                 CustomerCode customerCode,
                                 Money money,
                                 String channel,
                                 String createdBy) {

        var payment = new Payment(
                PaymentId.generate(),
                serviceCode,
                customerCode,
                money,
                channel,
                createdBy,
                PaymentStatus.REGISTERED,
                Instant.now(),
                Instant.now());

        payment.domainEvents.add(new PaymentCreatedEvent(payment.paymentId().value()));
        return payment;
    }

    public void update(
            Money money,
            PaymentStatus status) {

        if (money != null) {
            this.money = money;
        }

        if (status != null) {
            this.status =  PaymentStatus.REGISTERED;
        }

        this.updatedAt = Instant.now();
    }

    public void complete() {
        if (this.status != PaymentStatus.REGISTERED) {
            throw new IllegalStateException("Solo se puede procesar un pago en estado REGISTERED. Estado actual: " + this.status);
        }
        this.status = PaymentStatus.PROCESSED;
        this.updatedAt = Instant.now();

    }

    public void fail() {
        if (this.status != PaymentStatus.REGISTERED) {
            throw new IllegalStateException("Solo se puede revertir un pago en estado REGISTERED. Estado actual: " + this.status);
        }
        this.status = PaymentStatus.REVERSED;
        this.updatedAt = Instant.now();

    }

    public void cancel() {
        if (this.status == PaymentStatus.PROCESSED || this.status == PaymentStatus.CANCELLED) {
            throw new IllegalStateException("No se puede cancelar un pago en estado: " + this.status);
        }
        this.status = PaymentStatus.CANCELLED;
        this.updatedAt = Instant.now();

    }

    public static Payment restore(
            PaymentId paymentId,
            ServiceCode serviceCode,
            CustomerCode customerCode,
            Money money,
            String channel,
            String createdBy,
            PaymentStatus status,
            Instant createdAt,
            Instant updatedAt

    ) {
        return new Payment(
                paymentId,
                serviceCode,
                customerCode,
                money,
                channel,
                createdBy,
                status,
                createdAt,
                updatedAt
        );
    }

    public void applyFee(Money fee) {
        this.money = this.money.add(fee); // Garantiza que la comisión esté en la misma moneda
        this.updatedAt = Instant.now();
    }
    public PaymentId paymentId() {
        return paymentId;
    }

    public ServiceCode serviceCode() {
        return serviceCode;
    }

    public CustomerCode customerCode() {
        return customerCode;
    }

    public Money money() {
        return money;
    }

    public String channel() {
        return channel;
    }
    public String createdBy() {
        return createdBy;
    }

    public PaymentStatus status() {
        return status;
    }

    public Instant createdAt() {
        return createdAt;
    }

    public Instant updatedAt() {
        return updatedAt;
    }

    public List<DomainEvent> domainEvents() {
        return List.copyOf(domainEvents);
    }

    public List<DomainEvent> pullDomainEvents() {
        var events = List.copyOf(this.domainEvents);
          this.domainEvents.clear();
        return events;
    }

}