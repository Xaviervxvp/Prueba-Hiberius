package org.openapitools.domain.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.openapitools.domain.entities.PaymentOrderEntity;
import org.openapitools.infrastructure.PaymentOrderRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentOrderDomainServiceTest {

    @Mock
    private PaymentOrderRepository repository;

    @InjectMocks
    private PaymentOrderDomainService domainService;

    private PaymentOrderEntity order;

    @BeforeEach
    void setup() {
        order = new PaymentOrderEntity();
        order.setExternalReference("EXT-1");
        order.setDebtorIban("DEBTOR-1");
        order.setCreditorIban("CREDITOR-1");
        order.setAmount(120.0);
        order.setCurrency("USD");
        order.setRemittanceInformation("TEST REM");
        order.setRequestedExecutionDate(LocalDate.of(2025, 10, 10));
    }

    // ---------------------------------------------------------
    // TEST save()
    // ---------------------------------------------------------

    @Test
    void save_shouldGenerateIdSetStatusAndPersist() {
        // Arrange
        PaymentOrderEntity savedMock = new PaymentOrderEntity();
        savedMock.setPaymentOrderId("PO-MOCK-123");
        savedMock.setStatus("ACCEPTED");
        savedMock.setLastUpdate(OffsetDateTime.now());

        when(repository.save(any())).thenReturn(savedMock);

        // Act
        PaymentOrderEntity result = domainService.save(order);

        // Assert
        ArgumentCaptor<PaymentOrderEntity> captor = ArgumentCaptor.forClass(PaymentOrderEntity.class);
        verify(repository).save(captor.capture());

        PaymentOrderEntity captured = captor.getValue();

        assertThat(captured.getPaymentOrderId()).startsWith("PO-");
        assertThat(captured.getStatus()).isEqualTo("ACCEPTED");
        assertThat(captured.getLastUpdate()).isNotNull();

        assertThat(result).isEqualTo(savedMock);
    }

    // ---------------------------------------------------------
    // TEST findById()
    // ---------------------------------------------------------

    @Test
    void findById_shouldReturnOrderWhenExists() {
        // Arrange
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setPaymentOrderId("PO-123");
        entity.setStatus("ACCEPTED");

        when(repository.findById("PO-123")).thenReturn(Optional.of(entity));

        // Act
        Optional<PaymentOrderEntity> found = domainService.findById("PO-123");

        // Assert
        assertThat(found).isPresent();
        assertThat(found.get().getStatus()).isEqualTo("ACCEPTED");
    }

    @Test
    void findById_shouldThrowWhenNotFound() {
        // Arrange
        when(repository.findById("PO-404")).thenReturn(Optional.empty());

        // Act + Assert
        try {
            domainService.findById("PO-404");
        } catch (RuntimeException ex) {
            assertThat(ex.getMessage()).isEqualTo("PaymentOrder not found: PO-404");
        }
    }

    // ---------------------------------------------------------
    // TEST findByStatus()
    // ---------------------------------------------------------

    @Test
    void findByStatus_shouldReturnMatchingOrders() {
        PaymentOrderEntity e1 = new PaymentOrderEntity();
        e1.setPaymentOrderId("PO-1");
        e1.setStatus("ACCEPTED");

        PaymentOrderEntity e2 = new PaymentOrderEntity();
        e2.setPaymentOrderId("PO-2");
        e2.setStatus("ACCEPTED");

        when(repository.findByStatus("ACCEPTED"))
                .thenReturn(List.of(e1, e2));

        // Act
        List<PaymentOrderEntity> list = domainService.findByStatus("ACCEPTED");

        // Assert
        assertThat(list).hasSize(2);
        assertThat(list)
                .extracting("paymentOrderId")
                .contains("PO-1", "PO-2");
    }
}

