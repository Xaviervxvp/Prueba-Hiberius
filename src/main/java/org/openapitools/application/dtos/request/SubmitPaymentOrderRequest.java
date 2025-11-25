package org.openapitools.application.dtos.request;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Arrays;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;

/**
 * SubmitPaymentOrderRequest
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-21T22:33:55.579947627Z[Etc/UTC]", comments = "Generator version: 7.18.0-SNAPSHOT")
public class SubmitPaymentOrderRequest {

  private String externalId;

  private String debtorIban;

  private String creditorIban;

  private Double amount;

  private String currency;

  private String remittanceInfo;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate requestedExecutionDate;

  public SubmitPaymentOrderRequest() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SubmitPaymentOrderRequest(String externalId, String debtorIban, String creditorIban, Double amount, String currency, LocalDate requestedExecutionDate) {
    this.externalId = externalId;
    this.debtorIban = debtorIban;
    this.creditorIban = creditorIban;
    this.amount = amount;
    this.currency = currency;
    this.requestedExecutionDate = requestedExecutionDate;
  }

  public SubmitPaymentOrderRequest externalId(String externalId) {
    this.externalId = externalId;
    return this;
  }

  /**
   * Get externalId
   * @return externalId
   */
  @NotNull
  @Schema(name = "externalId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("externalId")
  public String getExternalId() {
    return externalId;
  }

  public void setExternalId(String externalId) {
    this.externalId = externalId;
  }

  public SubmitPaymentOrderRequest debtorIban(String debtorIban) {
    this.debtorIban = debtorIban;
    return this;
  }

  /**
   * Get debtorIban
   * @return debtorIban
   */
  @NotNull
  @Schema(name = "debtorIban", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("debtorIban")
  public String getDebtorIban() {
    return debtorIban;
  }

  public void setDebtorIban(String debtorIban) {
    this.debtorIban = debtorIban;
  }

  public SubmitPaymentOrderRequest creditorIban(String creditorIban) {
    this.creditorIban = creditorIban;
    return this;
  }

  /**
   * Get creditorIban
   * @return creditorIban
   */
  @NotNull
  @Schema(name = "creditorIban", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("creditorIban")
  public String getCreditorIban() {
    return creditorIban;
  }

  public void setCreditorIban(String creditorIban) {
    this.creditorIban = creditorIban;
  }

  public SubmitPaymentOrderRequest amount(Double amount) {
    this.amount = amount;
    return this;
  }

  /**
   * Get amount
   * @return amount
   */
  @NotNull
  @Schema(name = "amount", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("amount")
  public Double getAmount() {
    return amount;
  }

  public void setAmount(Double amount) {
    this.amount = amount;
  }

  public SubmitPaymentOrderRequest currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * Get currency
   * @return currency
   */
  @NotNull
  @Schema(name = "currency", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("currency")
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }

  public SubmitPaymentOrderRequest remittanceInfo(String remittanceInfo) {
    this.remittanceInfo = (remittanceInfo);
    return this;
  }

  /**
   * Get remittanceInfo
   * @return remittanceInfo
   */

  @Schema(name = "remittanceInfo", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remittanceInfo")
  public String getRemittanceInfo() {
    return remittanceInfo;
  }

  public void setRemittanceInfo(String remittanceInfo) {
    this.remittanceInfo = remittanceInfo;
  }

  public SubmitPaymentOrderRequest requestedExecutionDate(LocalDate requestedExecutionDate) {
    this.requestedExecutionDate = requestedExecutionDate;
    return this;
  }

  /**
   * Get requestedExecutionDate
   * @return requestedExecutionDate
   */
  @NotNull @Valid
  @Schema(name = "requestedExecutionDate", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("requestedExecutionDate")
  public LocalDate getRequestedExecutionDate() {
    return requestedExecutionDate;
  }

  public void setRequestedExecutionDate(LocalDate requestedExecutionDate) {
    this.requestedExecutionDate = requestedExecutionDate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SubmitPaymentOrderRequest submitPaymentOrderRequest = (SubmitPaymentOrderRequest) o;
    return Objects.equals(this.externalId, submitPaymentOrderRequest.externalId) &&
        Objects.equals(this.debtorIban, submitPaymentOrderRequest.debtorIban) &&
        Objects.equals(this.creditorIban, submitPaymentOrderRequest.creditorIban) &&
        Objects.equals(this.amount, submitPaymentOrderRequest.amount) &&
        Objects.equals(this.currency, submitPaymentOrderRequest.currency) && Objects.equals(this.remittanceInfo, submitPaymentOrderRequest.remittanceInfo) &&
        Objects.equals(this.requestedExecutionDate, submitPaymentOrderRequest.requestedExecutionDate);
  }

  private static <T> boolean equalsNullable(JsonNullable<T> a, JsonNullable<T> b) {
    return a == b || (a != null && b != null && a.isPresent() && b.isPresent() && Objects.deepEquals(a.get(), b.get()));
  }

  @Override
  public int hashCode() {
    return Objects.hash(externalId, debtorIban, creditorIban, amount, currency, remittanceInfo, requestedExecutionDate);
  }

  private static <T> int hashCodeNullable(JsonNullable<T> a) {
    if (a == null) {
      return 1;
    }
    return a.isPresent() ? Arrays.deepHashCode(new Object[]{a.get()}) : 31;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SubmitPaymentOrderRequest {\n");
    sb.append("    externalId: ").append(toIndentedString(externalId)).append("\n");
    sb.append("    debtorIban: ").append(toIndentedString(debtorIban)).append("\n");
    sb.append("    creditorIban: ").append(toIndentedString(creditorIban)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    remittanceInfo: ").append(toIndentedString(remittanceInfo)).append("\n");
    sb.append("    requestedExecutionDate: ").append(toIndentedString(requestedExecutionDate)).append("\n");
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

