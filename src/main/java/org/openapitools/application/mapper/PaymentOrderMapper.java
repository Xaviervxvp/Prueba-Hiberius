package org.openapitools.application.mapper;

import org.openapitools.application.dtos.request.SubmitPaymentOrderRequest;
import org.openapitools.domain.entities.PaymentOrderEntity;

public class PaymentOrderMapper {

    public static PaymentOrderEntity toEntity(SubmitPaymentOrderRequest request, String generatedId) {

        PaymentOrderEntity entity = new PaymentOrderEntity();

        entity.setPaymentOrderId(generatedId);

        entity.setDebtorIban(request.getDebtorIban());
        entity.setCreditorIban(request.getCreditorIban());
        entity.setAmount(request.getAmount());
        entity.setCurrency(request.getCurrency());
        entity.setRemittanceInformation(request.getRemittanceInfo().toString());
        entity.setRequestedExecutionDate(request.getRequestedExecutionDate());
        return entity;
    }
}
