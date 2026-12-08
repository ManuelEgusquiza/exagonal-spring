package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.api.model.PaymentResponse;
import com.acme.payment.api.model.PaymentStatus;
import com.acme.payment.application.query.PaymentQuery;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-07T19:40:47-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.13.1 (Eclipse Adoptium)"
)
@Component
public class PaymentRestMapperImpl implements PaymentRestMapper {

    @Override
    public PaymentResponse toResponseMapper(PaymentQuery result) {
        if ( result == null ) {
            return null;
        }

        PaymentResponse paymentResponse = new PaymentResponse();

        paymentResponse.setPaymentId( result.paymentId() );
        paymentResponse.setServiceCode( result.serviceCode() );
        paymentResponse.setCustomerCode( result.customerCode() );
        if ( result.amount() != null ) {
            paymentResponse.setAmount( result.amount().doubleValue() );
        }
        if ( result.currency() != null ) {
            paymentResponse.setCurrency( Enum.valueOf( PaymentResponse.CurrencyEnum.class, result.currency() ) );
        }
        if ( result.status() != null ) {
            paymentResponse.setStatus( Enum.valueOf( PaymentStatus.class, result.status() ) );
        }
        paymentResponse.setCreatedAt( map( result.createdAt() ) );
        paymentResponse.setUpdatedAt( map( result.updatedAt() ) );

        return paymentResponse;
    }
}
