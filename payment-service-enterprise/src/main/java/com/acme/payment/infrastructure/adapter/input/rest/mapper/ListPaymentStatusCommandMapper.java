package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.infrastructure.adapter.input.rest.exception.UpdatePaymentRequestMappingException;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ListPaymentStatusCommandMapper {

    default com.acme.payment.domain.valueobject.PaymentStatus toDomainStatus
               (com.acme.payment.api.model.PaymentStatus status) {
        try {
            if (status == null) {
                return null;
            }
            return com.acme.payment.domain.valueobject.PaymentStatus
                    .valueOf(status.name());

        } catch (RuntimeException e) {
            throw new UpdatePaymentRequestMappingException();

        }
    }

}
