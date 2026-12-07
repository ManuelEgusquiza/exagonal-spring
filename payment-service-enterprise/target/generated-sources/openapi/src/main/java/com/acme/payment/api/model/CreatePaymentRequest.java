package com.acme.payment.api.model;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.math.BigDecimal;
import org.springframework.lang.Nullable;
import org.openapitools.jackson.nullable.JsonNullable;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * CreatePaymentRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-04T18:14:06.550855100-05:00[America/Lima]", comments = "Generator version: 7.12.0")
public class CreatePaymentRequest {

  private String serviceCode;

  private String customerCode;

  private BigDecimal amount;

  /**
   * Código de moneda en formato ISO 4217
   */
  public enum CurrencyEnum {
    PEN("PEN"),
    
    USD("USD"),
    
    EUR("EUR");

    private String value;

    CurrencyEnum(String value) {
      this.value = value;
    }

    @JsonValue
    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    @JsonCreator
    public static CurrencyEnum fromValue(String value) {
      for (CurrencyEnum b : CurrencyEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
  }

  private CurrencyEnum currency;

  public CreatePaymentRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public CreatePaymentRequest(String serviceCode, String customerCode, BigDecimal amount, CurrencyEnum currency) {
    this.serviceCode = serviceCode;
    this.customerCode = customerCode;
    this.amount = amount;
    this.currency = currency;
  }

  public CreatePaymentRequest serviceCode(String serviceCode) {
    this.serviceCode = serviceCode;
    return this;
  }

  /**
   * Get serviceCode
   * @return serviceCode
   */
  @NotNull 
  @Schema(name = "serviceCode", example = "ENEL", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("serviceCode")
  public String getServiceCode() {
    return serviceCode;
  }

  public void setServiceCode(String serviceCode) {
    this.serviceCode = serviceCode;
  }

  public CreatePaymentRequest customerCode(String customerCode) {
    this.customerCode = customerCode;
    return this;
  }

  /**
   * Get customerCode
   * @return customerCode
   */
  @NotNull 
  @Schema(name = "customerCode", example = "ENEL12345678", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("customerCode")
  public String getCustomerCode() {
    return customerCode;
  }

  public void setCustomerCode(String customerCode) {
    this.customerCode = customerCode;
  }

  public CreatePaymentRequest amount(BigDecimal amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Get amount
   * @return amount
   */
  @NotNull @Valid 
  @Schema(name = "amount", example = "150.5", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("amount")
  public BigDecimal getAmount() {
    return amount;
  }

  public void setAmount(BigDecimal amount) {
    this.amount = amount;
  }

  public CreatePaymentRequest currency(CurrencyEnum currency) {
    this.currency = currency;
    return this;
  }

  /**
   * Código de moneda en formato ISO 4217
   * @return currency
   */
  @NotNull 
  @Schema(name = "currency", example = "PEN", description = "Código de moneda en formato ISO 4217", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("currency")
  public CurrencyEnum getCurrency() {
    return currency;
  }

  public void setCurrency(CurrencyEnum currency) {
    this.currency = currency;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentRequest createPaymentRequest = (CreatePaymentRequest) o;
    return Objects.equals(this.serviceCode, createPaymentRequest.serviceCode) &&
        Objects.equals(this.customerCode, createPaymentRequest.customerCode) &&
        Objects.equals(this.amount, createPaymentRequest.amount) &&
        Objects.equals(this.currency, createPaymentRequest.currency);
  }

  @Override
  public int hashCode() {
    return Objects.hash(serviceCode, customerCode, amount, currency);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentRequest {\n");
    sb.append("    serviceCode: ").append(toIndentedString(serviceCode)).append("\n");
    sb.append("    customerCode: ").append(toIndentedString(customerCode)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

