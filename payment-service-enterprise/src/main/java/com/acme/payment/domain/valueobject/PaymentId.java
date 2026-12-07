package com.acme.payment.domain.valueobject;

import java.util.UUID;

public record PaymentId(String value) {

  public PaymentId {

      if(value == null || value.isBlank()){
            throw new IllegalArgumentException("PaymentId required");
      }
      try {
          UUID.fromString(value.trim());
      } catch (IllegalArgumentException e) {
          throw new IllegalArgumentException("Invalid PaymentId format: " + value);
      }
      value = value.trim();

  }

  public static PaymentId generate() {

      return new PaymentId(UUID.randomUUID().toString());
    }

}
