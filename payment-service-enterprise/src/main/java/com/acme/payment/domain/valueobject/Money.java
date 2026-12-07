package com.acme.payment.domain.valueobject;

import com.acme.payment.domain.exception.InvalidAmountException;
import com.acme.payment.application.exception.InvalidCurrencyException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount, Currency currency) {

  public Money {

        if(amount == null){
            throw new InvalidAmountException("Amount required: "+ amount);
        }

        if(amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new InvalidAmountException("Amount must be positive: " + amount);
        }

        if(currency == null){
            throw new InvalidCurrencyException("Currency required: " + currency );
        }
         amount = amount.setScale(2, RoundingMode.HALF_UP);

  }

    public static Money of(BigDecimal amount, Currency currency) {
      return new Money(amount, currency);
    }

    public Money add(Money other) {
        if (this.currency != other.currency) {
            throw new IllegalArgumentException("Cannot add different currencies");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }

}