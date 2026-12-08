package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.api.model.CreatePaymentRequest;
import com.acme.payment.api.model.UpdatePaymentRequest;
import com.acme.payment.application.command.UpdatePaymentCommand;
import com.acme.payment.infrastructure.adapter.input.rest.exception.UpdatePaymentRequestMappingException;
import com.acme.payment.infrastructure.adapter.input.rest.exception.UpdatePaymentRequestPaymentIdMappingException;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface UpdatePaymentCommandMapper {


    @Mapping(target = "channel", ignore = true)
    @Mapping(target = "serviceCode", ignore = true)
    @Mapping(target = "customerCode", ignore = true)
    @Mapping(target = "currency", ignore = true)
    //@Mapping(target = "paymentId", source = "paymentId")
    @Mapping(target = "status", source = "updatePaymentRequest.status")

    UpdatePaymentCommand toCommandMapper(UpdatePaymentRequest updatePaymentRequest, String paymentId);


    default UpdatePaymentCommand toCommand(UpdatePaymentRequest updatePaymentRequest ,
                                           String paymentId) {
        try {
            if (paymentId != null) {
            return toCommandMapper(updatePaymentRequest, paymentId);
        } else {
           throw new UpdatePaymentRequestPaymentIdMappingException();
        }
        } catch ( RuntimeException e) {
            throw new UpdatePaymentRequestMappingException();

        }
    }
}
