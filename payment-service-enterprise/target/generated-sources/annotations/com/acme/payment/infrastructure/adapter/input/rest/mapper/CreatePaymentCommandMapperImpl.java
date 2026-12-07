package com.acme.payment.infrastructure.adapter.input.rest.mapper;

import com.acme.payment.api.model.CreatePaymentRequest;
import com.acme.payment.application.command.CreatePaymentCommand;
import com.acme.payment.domain.valueobject.Currency;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-04T18:14:10-0500",
    comments = "version: 1.6.3, compiler: javac, environment: Java 21.0.13.1 (Eclipse Adoptium)"
)
@Component
public class CreatePaymentCommandMapperImpl implements CreatePaymentCommandMapper {

    @Override
    public CreatePaymentCommand toCommandMapper(CreatePaymentRequest createPaymentRequest) {
        if ( createPaymentRequest == null ) {
            return null;
        }

        String serviceCode = null;
        String customerCode = null;
        BigDecimal amount = null;
        Currency currency = null;

        serviceCode = createPaymentRequest.getServiceCode();
        customerCode = createPaymentRequest.getCustomerCode();
        amount = createPaymentRequest.getAmount();
        currency = currencyEnumToCurrency( createPaymentRequest.getCurrency() );

        String channel = null;

        CreatePaymentCommand createPaymentCommand = new CreatePaymentCommand( serviceCode, customerCode, amount, currency, channel );

        return createPaymentCommand;
    }

    protected Currency currencyEnumToCurrency(CreatePaymentRequest.CurrencyEnum currencyEnum) {
        if ( currencyEnum == null ) {
            return null;
        }

        Currency currency;

        switch ( currencyEnum ) {
            case PEN: currency = Currency.PEN;
            break;
            case USD: currency = Currency.USD;
            break;
            case EUR: currency = Currency.EUR;
            break;
            default: throw new IllegalArgumentException( "Unexpected enum constant: " + currencyEnum );
        }

        return currency;
    }
}
