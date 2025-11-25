package org.openapitools.application.dtos.response;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;

/**
 * GetPaymentOrderStatusResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-21T22:33:55.579947627Z[Etc/UTC]", comments = "Generator version: 7.18.0-SNAPSHOT")
public class GetPaymentOrderStatusResponse {

  private String paymentOrderId;

  private String status;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  private OffsetDateTime lastUpdate;

  public GetPaymentOrderStatusResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public GetPaymentOrderStatusResponse(String paymentOrderId, String status, OffsetDateTime lastUpdate) {
    this.paymentOrderId = paymentOrderId;
    this.status = status;
    this.lastUpdate = lastUpdate;
  }

  public GetPaymentOrderStatusResponse paymentOrderId(String paymentOrderId) {
    this.paymentOrderId = paymentOrderId;
    return this;
  }

  /**
   * Get paymentOrderId
   * @return paymentOrderId
   */
  @NotNull 
  @Schema(name = "paymentOrderId", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("paymentOrderId")
  public String getPaymentOrderId() {
    return paymentOrderId;
  }

  public void setPaymentOrderId(String paymentOrderId) {
    this.paymentOrderId = paymentOrderId;
  }

  public GetPaymentOrderStatusResponse status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @NotNull 
  @Schema(name = "status", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public GetPaymentOrderStatusResponse lastUpdate(OffsetDateTime lastUpdate) {
    this.lastUpdate = lastUpdate;
    return this;
  }

  /**
   * Get lastUpdate
   * @return lastUpdate
   */
  @NotNull @Valid 
  @Schema(name = "lastUpdate", requiredMode = Schema.RequiredMode.REQUIRED)
  @JsonProperty("lastUpdate")
  public OffsetDateTime getLastUpdate() {
    return lastUpdate;
  }

  public void setLastUpdate(OffsetDateTime lastUpdate) {
    this.lastUpdate = lastUpdate;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetPaymentOrderStatusResponse getPaymentOrderStatusResponse = (GetPaymentOrderStatusResponse) o;
    return Objects.equals(this.paymentOrderId, getPaymentOrderStatusResponse.paymentOrderId) &&
        Objects.equals(this.status, getPaymentOrderStatusResponse.status) &&
        Objects.equals(this.lastUpdate, getPaymentOrderStatusResponse.lastUpdate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(paymentOrderId, status, lastUpdate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetPaymentOrderStatusResponse {\n");
    sb.append("    paymentOrderId: ").append(toIndentedString(paymentOrderId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    lastUpdate: ").append(toIndentedString(lastUpdate)).append("\n");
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

