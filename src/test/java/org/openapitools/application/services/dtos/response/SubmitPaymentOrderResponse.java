package org.openapitools.application.services.dtos.response;

import org.junit.jupiter.api.Test;
import org.assertj.core.api.Assertions;
import org.openapitools.application.dtos.response.SubmitPaymentOrderResponse;

class SubmitPaymentOrderResponseTest {

    @Test
    void constructorWithRequiredParams_shouldInitializeFields() {
        SubmitPaymentOrderResponse response =
                new SubmitPaymentOrderResponse("PO-123", "ACCEPTED");

        Assertions.assertThat(response.getPaymentOrderId()).isEqualTo("PO-123");
        Assertions.assertThat(response.getStatus()).isEqualTo("ACCEPTED");
    }

    @Test
    void settersAndGetters_shouldWorkCorrectly() {
        SubmitPaymentOrderResponse response = new SubmitPaymentOrderResponse();

        response.setPaymentOrderId("PO-999");
        response.setStatus("FAILED");

        Assertions.assertThat(response.getPaymentOrderId()).isEqualTo("PO-999");
        Assertions.assertThat(response.getStatus()).isEqualTo("FAILED");
    }

    @Test
    void fluentMethods_shouldReturnSameObject() {
        SubmitPaymentOrderResponse response = new SubmitPaymentOrderResponse()
                .paymentOrderId("PO-ABC")
                .status("PENDING");

        Assertions.assertThat(response.getPaymentOrderId()).isEqualTo("PO-ABC");
        Assertions.assertThat(response.getStatus()).isEqualTo("PENDING");
    }

    @Test
    void equals_shouldReturnTrueForSameValues() {
        SubmitPaymentOrderResponse r1 =
                new SubmitPaymentOrderResponse("PO-123", "ACCEPTED");

        SubmitPaymentOrderResponse r2 =
                new SubmitPaymentOrderResponse("PO-123", "ACCEPTED");

        Assertions.assertThat(r1).isEqualTo(r2);
        Assertions.assertThat(r1.hashCode()).isEqualTo(r2.hashCode());
    }

    @Test
    void equals_shouldReturnFalseForDifferentValues() {
        SubmitPaymentOrderResponse r1 =
                new SubmitPaymentOrderResponse("PO-111", "FAILED");

        SubmitPaymentOrderResponse r2 =
                new SubmitPaymentOrderResponse("PO-222", "ACCEPTED");

        Assertions.assertThat(r1).isNotEqualTo(r2);
    }

    @Test
    void toString_shouldContainFields() {
        SubmitPaymentOrderResponse response =
                new SubmitPaymentOrderResponse("PO-XYZ", "SETTLED");

        String text = response.toString();

        Assertions.assertThat(text).contains("PO-XYZ");
        Assertions.assertThat(text).contains("SETTLED");
        Assertions.assertThat(text).contains("SubmitPaymentOrderResponse");
    }
}

