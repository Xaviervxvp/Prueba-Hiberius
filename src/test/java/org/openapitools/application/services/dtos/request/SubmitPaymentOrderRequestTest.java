package org.openapitools.application.services.dtos.request;

import org.junit.jupiter.api.Test;
import org.assertj.core.api.Assertions;
import org.openapitools.application.dtos.request.SubmitPaymentOrderRequest;

import java.time.LocalDate;

class SubmitPaymentOrderRequestTest {

    @Test
    void constructorWithRequiredParams_shouldInitializeFields() {
        LocalDate date = LocalDate.of(2025, 1, 1);

        SubmitPaymentOrderRequest request =
                new SubmitPaymentOrderRequest(
                        "EXT-123",
                        "EC00DEBTOR",
                        "EC00CREDITOR",
                        100.50,
                        "USD",
                        date
                );

        Assertions.assertThat(request.getExternalId()).isEqualTo("EXT-123");
        Assertions.assertThat(request.getDebtorIban()).isEqualTo("EC00DEBTOR");
        Assertions.assertThat(request.getCreditorIban()).isEqualTo("EC00CREDITOR");
        Assertions.assertThat(request.getAmount()).isEqualTo(100.50);
        Assertions.assertThat(request.getCurrency()).isEqualTo("USD");
        Assertions.assertThat(request.getRequestedExecutionDate()).isEqualTo(date);
    }

    @Test
    void settersAndGetters_shouldWorkCorrectly() {
        SubmitPaymentOrderRequest request = new SubmitPaymentOrderRequest();

        LocalDate date = LocalDate.of(2030, 12, 31);

        request.setExternalId("EXT-999");
        request.setDebtorIban("DEBTOR-IBAN");
        request.setCreditorIban("CREDITOR-IBAN");
        request.setAmount(250.75);
        request.setCurrency("EUR");
        request.setRemittanceInfo("Invoice #1000");
        request.setRequestedExecutionDate(date);

        Assertions.assertThat(request.getExternalId()).isEqualTo("EXT-999");
        Assertions.assertThat(request.getDebtorIban()).isEqualTo("DEBTOR-IBAN");
        Assertions.assertThat(request.getCreditorIban()).isEqualTo("CREDITOR-IBAN");
        Assertions.assertThat(request.getAmount()).isEqualTo(250.75);
        Assertions.assertThat(request.getCurrency()).isEqualTo("EUR");
        Assertions.assertThat(request.getRemittanceInfo()).isEqualTo("Invoice #1000");
        Assertions.assertThat(request.getRequestedExecutionDate()).isEqualTo(date);
    }

    @Test
    void fluentMethods_shouldReturnSameObject() {
        LocalDate date = LocalDate.now();

        SubmitPaymentOrderRequest request = new SubmitPaymentOrderRequest()
                .externalId("EXT-ABC")
                .debtorIban("DEBTOR-X")
                .creditorIban("CREDITOR-Y")
                .amount(999.99)
                .currency("USD")
                .remittanceInfo("Payment for service")
                .requestedExecutionDate(date);

        Assertions.assertThat(request.getExternalId()).isEqualTo("EXT-ABC");
        Assertions.assertThat(request.getDebtorIban()).isEqualTo("DEBTOR-X");
        Assertions.assertThat(request.getCreditorIban()).isEqualTo("CREDITOR-Y");
        Assertions.assertThat(request.getAmount()).isEqualTo(999.99);
        Assertions.assertThat(request.getCurrency()).isEqualTo("USD");
        Assertions.assertThat(request.getRemittanceInfo()).isEqualTo("Payment for service");
        Assertions.assertThat(request.getRequestedExecutionDate()).isEqualTo(date);
    }

    @Test
    void equals_shouldReturnTrueForSameValues() {
        LocalDate date = LocalDate.of(2030, 5, 20);

        SubmitPaymentOrderRequest r1 =
                new SubmitPaymentOrderRequest("EXT-1", "D1", "C1", 10.0, "USD", date);

        SubmitPaymentOrderRequest r2 =
                new SubmitPaymentOrderRequest("EXT-1", "D1", "C1", 10.0, "USD", date);

        Assertions.assertThat(r1).isEqualTo(r2);
        Assertions.assertThat(r1.hashCode()).isEqualTo(r2.hashCode());
    }

    @Test
    void equals_shouldReturnFalseForDifferentValues() {
        SubmitPaymentOrderRequest r1 =
                new SubmitPaymentOrderRequest("EXT-1", "D1", "C1", 10.0, "USD", LocalDate.now());

        SubmitPaymentOrderRequest r2 =
                new SubmitPaymentOrderRequest("EXT-2", "D2", "C2", 20.0, "EUR", LocalDate.now());

        Assertions.assertThat(r1).isNotEqualTo(r2);
    }

    @Test
    void toString_shouldContainFields() {
        SubmitPaymentOrderRequest request =
                new SubmitPaymentOrderRequest(
                        "EXT-ZZZ",
                        "IBAN-1",
                        "IBAN-2",
                        500.0,
                        "USD",
                        LocalDate.of(2024, 10, 10)
                );

        String text = request.toString();

        Assertions.assertThat(text).contains("EXT-ZZZ");
        Assertions.assertThat(text).contains("IBAN-1");
        Assertions.assertThat(text).contains("500.0");
        Assertions.assertThat(text).contains("SubmitPaymentOrderRequest");
    }
}


