package org.openapitools.application.services.dtos.response;

import org.junit.jupiter.api.Test;
import org.assertj.core.api.Assertions;
import org.openapitools.application.dtos.response.GetPaymentOrderStatusResponse;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

class GetPaymentOrderStatusResponseTest {

    @Test
    void constructorWithRequiredParams_shouldInitializeFields() {
        OffsetDateTime now = OffsetDateTime.of(2025, 1, 1, 10, 0, 0, 0, ZoneOffset.UTC);

        GetPaymentOrderStatusResponse response =
                new GetPaymentOrderStatusResponse("PO-123", "ACCEPTED", now);

        Assertions.assertThat(response.getPaymentOrderId()).isEqualTo("PO-123");
        Assertions.assertThat(response.getStatus()).isEqualTo("ACCEPTED");
        Assertions.assertThat(response.getLastUpdate()).isEqualTo(now);
    }

    @Test
    void settersAndGetters_shouldWorkCorrectly() {
        OffsetDateTime now = OffsetDateTime.now();

        GetPaymentOrderStatusResponse response = new GetPaymentOrderStatusResponse();
        response.setPaymentOrderId("PO-999");
        response.setStatus("SETTLED");
        response.setLastUpdate(now);

        Assertions.assertThat(response.getPaymentOrderId()).isEqualTo("PO-999");
        Assertions.assertThat(response.getStatus()).isEqualTo("SETTLED");
        Assertions.assertThat(response.getLastUpdate()).isEqualTo(now);
    }

    @Test
    void fluentMethods_shouldReturnSameObject() {
        OffsetDateTime now = OffsetDateTime.now();

        GetPaymentOrderStatusResponse response = new GetPaymentOrderStatusResponse()
                .paymentOrderId("PO-ABC")
                .status("REJECTED")
                .lastUpdate(now);

        Assertions.assertThat(response.getPaymentOrderId()).isEqualTo("PO-ABC");
        Assertions.assertThat(response.getStatus()).isEqualTo("REJECTED");
        Assertions.assertThat(response.getLastUpdate()).isEqualTo(now);
    }

    @Test
    void equals_shouldReturnTrueForSameValues() {
        OffsetDateTime now = OffsetDateTime.now();

        GetPaymentOrderStatusResponse r1 =
                new GetPaymentOrderStatusResponse("PO-123", "ACCEPTED", now);

        GetPaymentOrderStatusResponse r2 =
                new GetPaymentOrderStatusResponse("PO-123", "ACCEPTED", now);

        Assertions.assertThat(r1).isEqualTo(r2);
        Assertions.assertThat(r1.hashCode()).isEqualTo(r2.hashCode());
    }

    @Test
    void equals_shouldReturnFalseForDifferentValues() {
        GetPaymentOrderStatusResponse r1 =
                new GetPaymentOrderStatusResponse("PO-111", "ACCEPTED", OffsetDateTime.now());

        GetPaymentOrderStatusResponse r2 =
                new GetPaymentOrderStatusResponse("PO-222", "FAILED", OffsetDateTime.now());

        Assertions.assertThat(r1).isNotEqualTo(r2);
    }

    @Test
    void toString_shouldContainFields() {
        OffsetDateTime now = OffsetDateTime.of(2025, 2, 1, 12, 0, 0, 0, ZoneOffset.UTC);

        GetPaymentOrderStatusResponse response =
                new GetPaymentOrderStatusResponse("PO-XYZ", "PENDING", now);

        String result = response.toString();

        Assertions.assertThat(result).contains("PO-XYZ");
        Assertions.assertThat(result).contains("PENDING");
        Assertions.assertThat(result).contains("2025");
    }
}
