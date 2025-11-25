package org.openapitools.application.dtos.response;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;


import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import jakarta.annotation.Generated;
/**
 * SubmitPaymentOrderResponse
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-21T22:33:55.579947627Z[Etc/UTC]", comments = "Generator version: 7.18.0-SNAPSHOT")
public class SubmitPaymentOrderResponse {

  private String paymentOrderId;

  private String status;

  public SubmitPaymentOrderResponse() {
    super();
  }

  /**
   * Constructor with only required parameters
   */
  public SubmitPaymentOrderResponse(String paymentOrderId, String status) {
    this.paymentOrderId = paymentOrderId;
    this.status = status;
  }

  public SubmitPaymentOrderResponse paymentOrderId(String paymentOrderId) {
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

  public SubmitPaymentOrderResponse status(String status) {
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

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SubmitPaymentOrderResponse submitPaymentOrderResponse = (SubmitPaymentOrderResponse) o;
    return Objects.equals(this.paymentOrderId, submitPaymentOrderResponse.paymentOrderId) &&
        Objects.equals(this.status, submitPaymentOrderResponse.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(paymentOrderId, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SubmitPaymentOrderResponse {\n");
    sb.append("    paymentOrderId: ").append(toIndentedString(paymentOrderId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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

