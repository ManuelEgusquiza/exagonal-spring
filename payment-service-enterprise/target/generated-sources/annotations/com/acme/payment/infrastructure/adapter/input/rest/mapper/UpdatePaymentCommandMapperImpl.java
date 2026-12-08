package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.api.model.UpdatePaymentRequest;
import com.acme.payment.application.command.UpdatePaymentCommand;
import com.acme.payment.domain.valueobject.Currency;
import com.acme.payment.domain.valueobject.PaymentStatus;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-07T19:40:48-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.13.1 (Eclipse Adoptium)"
)
@Component
public class UpdatePaymentCommandMapperImpl implements UpdatePaymentCommandMapper {

    @Override
    public UpdatePaymentCommand toCommandMapper(UpdatePaymentRequest updatePaymentRequest, String paymentId) {
        if ( updatePaymentRequest == null && paymentId == null ) {
            return null;
        }

        PaymentStatus status = null;
        BigDecimal amount = null;
        if ( updatePaymentRequest != null ) {
            status = paymentStatusToPaymentStatus( updatePaymentRequest.getStatus() );
            if ( updatePaymentRequest.getAmount() != null ) {
                amount = BigDecimal.valueOf( updatePaymentRequest.getAmount() );
            }
        }
        String paymentId1 = null;
        paymentId1 = paymentId;

        String channel = null;
        String serviceCode = null;
        String customerCode = null;
        Currency currency = null;

        UpdatePaymentCommand updatePaymentCommand = new UpdatePaymentCommand( paymentId1, serviceCode, customerCode, amount, currency, channel, status );

        return updatePaymentCommand;
    }

    protected PaymentStatus paymentStatusToPaymentStatus(com.acme.payment.api.model.PaymentStatus paymentStatus) {
        if ( paymentStatus == null ) {
            return null;
        }

        PaymentStatus paymentStatus1;

        switch ( paymentStatus ) {
            case REGISTERED: paymentStatus1 = PaymentStatus.REGISTERED;
            break;
            case PROCESSED: paymentStatus1 = PaymentStatus.PROCESSED;
            break;
            case CANCELLED: paymentStatus1 = PaymentStatus.CANCELLED;
            break;
            case REVERSED: paymentStatus1 = PaymentStatus.REVERSED;
            break;
            default: throw new IllegalArgumentException( "Unexpected enum constant: " + paymentStatus );
        }

        return paymentStatus1;
    }
}
