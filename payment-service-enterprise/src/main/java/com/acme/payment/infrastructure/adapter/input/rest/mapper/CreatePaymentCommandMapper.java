package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.api.model.CreatePaymentRequest;
import com.acme.payment.application.command.CreatePaymentCommand;
import com.acme.payment.application.exception.CreatePaymentRequestMappingException;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface CreatePaymentCommandMapper {

   // @Mapping( target = "serviceCode", source = "createPaymentRequest.serviceCode")
   // @Mapping(target = "customerCode", source = "createPaymentRequest.customerCode")
   // @Mapping(target = "amount", source = "createPaymentRequest.amount")
   // @Mapping(target = "currency", source = "createPaymentRequest.currency")
    @Mapping(target = "channel", ignore = true)
    CreatePaymentCommand toCommandMapper(CreatePaymentRequest createPaymentRequest);


    default CreatePaymentCommand toCommand(CreatePaymentRequest createPaymentRequest) {
        try {
            return toCommandMapper(createPaymentRequest);
        } catch ( RuntimeException e) {
            throw new CreatePaymentRequestMappingException(e);

        }
    }

}




