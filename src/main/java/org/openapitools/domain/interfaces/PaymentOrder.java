package org.openapitools.domain.interfaces;


import org.openapitools.domain.entities.PaymentOrderEntity;

import java.util.List;
import java.util.Optional;

public interface PaymentOrder {
    PaymentOrderEntity save(PaymentOrderEntity order);
    Optional<PaymentOrderEntity> findById(String id);
    List<PaymentOrderEntity> findByStatus(String status);
}
