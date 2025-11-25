package org.openapitools.infrastructure;


import org.openapitools.domain.entities.PaymentOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentOrderRepository
        extends JpaRepository<PaymentOrderEntity, String> {

    List<PaymentOrderEntity> findByStatus(String status);
}
