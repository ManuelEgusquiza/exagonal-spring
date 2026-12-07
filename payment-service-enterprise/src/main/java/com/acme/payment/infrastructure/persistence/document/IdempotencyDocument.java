package com.acme.payment.infrastructure.persistence.document;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document("idempotency")
public class IdempotencyDocument {

    @Id
    private String id;
    private String paymentId;
    private String requestHash;
    private String response;
    private String status;
    private Instant createdAt;
}
