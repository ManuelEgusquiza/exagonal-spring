package com.acme.payment.domain.valueobject;

public record ServiceCode(String value) {

    public ServiceCode {

        if(value == null || value.isBlank()){
            throw new IllegalArgumentException("ServiceCode required");
        }

    }

}