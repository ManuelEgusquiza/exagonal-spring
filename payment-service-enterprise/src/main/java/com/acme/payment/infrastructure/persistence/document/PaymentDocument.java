package com.acme.payment.infrastructure.persistence.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "payments")
public class PaymentDocument {

    @Id
    private String paymentId;
    @Indexed(unique = true)
    private String idempotencyKey;
    private String serviceCode;
    private String customerCode;
    private BigDecimal amount;
    private String currency;
    private String channel;
    private String createdBy;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;
}