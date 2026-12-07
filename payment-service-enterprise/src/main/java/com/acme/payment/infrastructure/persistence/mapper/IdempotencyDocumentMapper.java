package com.acme.payment.infrastructure.persistence.mapper;

import com.acme.payment.domain.model.IdempotencyRecord;
import com.acme.payment.domain.model.IdempotencyStatus;
import com.acme.payment.infrastructure.persistence.document.IdempotencyDocument;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface  IdempotencyDocumentMapper {

    default IdempotencyDocument toDocument(IdempotencyRecord record) {

        if (record == null) {
            return null;
        }

        return IdempotencyDocument.builder()
                .id(record.id())
                .paymentId(record.paymentId())
                .requestHash(record.requestHash())
                .response(record.response())
                .status(record.status().name())
                .createdAt(record.createdAt())
                .build();
    }

    default IdempotencyRecord toDomain(IdempotencyDocument document) {

        return new IdempotencyRecord(
                document.getId(),
                document.getPaymentId(),
                document.getRequestHash(),
                document.getResponse(),
                IdempotencyStatus.valueOf(document.getStatus()),
                document.getCreatedAt());
    }
}
