package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.api.model.PaymentResponse;
import com.acme.payment.api.model.PaymentStatus;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.infrastructure.adapter.input.rest.exception.CreatePaymentReponseMappingException;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.springframework.lang.Nullable;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface PaymentRestMapper {

    PaymentResponse toResponseMapper(PaymentQuery result);

    default OffsetDateTime map(Instant instant) {
        return instant == null
                ? null
                : instant.atOffset(ZoneOffset.UTC);
    }

    default PaymentResponse toResponse(PaymentQuery result ) {
    try {
           return toResponseMapper(result);
        } catch (RuntimeException e) {
           throw new IllegalArgumentException(e);
        }
    }

}
