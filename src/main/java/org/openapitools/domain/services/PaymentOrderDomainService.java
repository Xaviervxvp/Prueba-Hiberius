package org.openapitools.domain.services;

import org.openapitools.domain.entities.PaymentOrderEntity;
import org.openapitools.domain.interfaces.PaymentOrder;
import org.openapitools.infrastructure.PaymentOrderRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentOrderDomainService implements PaymentOrder {

    private final PaymentOrderRepository repository;

    public PaymentOrderDomainService(PaymentOrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public PaymentOrderEntity save(PaymentOrderEntity order) {
        String id = "PO-" + UUID.randomUUID();
        order.setPaymentOrderId(id);
        order.setStatus("ACCEPTED");
        order.setLastUpdate(OffsetDateTime.now());

        return repository.save(order);

    }

    @Override
    public Optional<PaymentOrderEntity> findById(String id) {
        return Optional.ofNullable(repository.findById(id).orElseThrow(() -> new RuntimeException("PaymentOrder not found: " + id)));
    }

    @Override
    public List<PaymentOrderEntity> findByStatus(String status) {
        return repository.findByStatus(status);
    }
}
