package org.openapitools.application.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.openapitools.application.dtos.request.SubmitPaymentOrderRequest;
import org.openapitools.application.dtos.response.GetPaymentOrderStatusResponse;
import org.openapitools.application.dtos.response.SubmitPaymentOrderResponse;
import org.openapitools.application.mapper.PaymentOrderMapper;
import org.openapitools.domain.entities.PaymentOrderEntity;
import org.openapitools.domain.services.PaymentOrderDomainService;

import java.time.OffsetDateTime;
import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class PaymentOrderServiceImplTest {

    private PaymentOrderDomainService domainService;
    private PaymentOrderServiceImpl service;

    @BeforeEach
    void setUp() {
        domainService = mock(PaymentOrderDomainService.class);
        service = new PaymentOrderServiceImpl(domainService);
    }

    // ---------------------------------------------------------
    // TEST submitPaymentOrder
    // ---------------------------------------------------------

    @Test
    void submitPaymentOrder_shouldSaveEntityAndReturnResponse() {
        // Arrange
        SubmitPaymentOrderRequest request = new SubmitPaymentOrderRequest();
        request.setExternalId("EXT-1");
        request.setDebtorIban("DEBTOR-123");
        request.setCreditorIban("CREDITOR-456");
        request.setAmount(150.75);
        request.setCurrency("USD");
        request.setRemittanceInfo("Factura 001");
        request.setRequestedExecutionDate(LocalDate.of(2025, 10, 31));

        PaymentOrderEntity savedEntity = new PaymentOrderEntity();
        savedEntity.setPaymentOrderId("PO-ABCDE12");
        savedEntity.setStatus("ACCEPTED");

        when(domainService.save(any())).thenReturn(savedEntity);

        // Act
        SubmitPaymentOrderResponse response = service.submitPaymentOrder(request);

        // Assert
        ArgumentCaptor<PaymentOrderEntity> captor = ArgumentCaptor.forClass(PaymentOrderEntity.class);
        verify(domainService).save(captor.capture());

        PaymentOrderEntity captured = captor.getValue();
        assertThat(captured.getDebtorIban()).isEqualTo("DEBTOR-123");
        assertThat(captured.getCreditorIban()).isEqualTo("CREDITOR-456");
        assertThat(captured.getAmount()).isEqualTo(150.75);
        assertThat(captured.getCurrency()).isEqualTo("USD");
        assertThat(captured.getStatus()).isEqualTo("ACCEPTED");

        assertThat(response.getPaymentOrderId()).isEqualTo("PO-ABCDE12");
        assertThat(response.getStatus()).isEqualTo("ACCEPTED");
    }

    // ---------------------------------------------------------
    // TEST getPaymentOrder
    // ---------------------------------------------------------

    @Test
    void getPaymentOrder_shouldReturnResponseWhenFound() {
        // Arrange
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setPaymentOrderId("PO-1111");
        entity.setStatus("ACCEPTED");

        when(domainService.findById("PO-1111")).thenReturn(Optional.of(entity));

        // Act
        SubmitPaymentOrderResponse response = service.getPaymentOrder("PO-1111");

        // Assert
        assertThat(response.getPaymentOrderId()).isEqualTo("PO-1111");
        assertThat(response.getStatus()).isEqualTo("ACCEPTED");
    }

    @Test
    void getPaymentOrder_shouldReturnNullWhenIdIsNull() {
        // Act
        SubmitPaymentOrderResponse response = service.getPaymentOrder(null);

        // Assert
        assertThat(response).isNull();
    }

    // ---------------------------------------------------------
    // TEST getPaymentOrderStatus
    // ---------------------------------------------------------

    @Test
    void getPaymentOrderStatus_shouldReturnStatusResponse() {
        // Arrange
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setPaymentOrderId("PO-2222");
        entity.setStatus("SETTLED");
        entity.setLastUpdate(OffsetDateTime.parse("2025-01-01T10:00:00Z"));

        when(domainService.findById("PO-2222")).thenReturn(Optional.of(entity));

        // Act
        GetPaymentOrderStatusResponse response = service.getPaymentOrderStatus("PO-2222");

        // Assert
        assertThat(response.getPaymentOrderId()).isEqualTo("PO-2222");
        assertThat(response.getStatus()).isEqualTo("SETTLED");
        assertThat(response.getLastUpdate()).isEqualTo(OffsetDateTime.parse("2025-01-01T10:00:00Z"));
    }
}

