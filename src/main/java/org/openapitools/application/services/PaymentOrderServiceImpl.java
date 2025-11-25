package org.openapitools.application.services;


import org.openapitools.application.dtos.response.GetPaymentOrderStatusResponse;
import org.openapitools.application.dtos.request.SubmitPaymentOrderRequest;
import org.openapitools.application.dtos.response.SubmitPaymentOrderResponse;
import org.openapitools.application.interfaces.PaymentOrderService;
import org.openapitools.application.mapper.PaymentOrderMapper;
import org.openapitools.domain.entities.PaymentOrderEntity;
import org.openapitools.domain.services.PaymentOrderDomainService;
import org.openapitools.infrastructure.PaymentOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentOrderServiceImpl implements PaymentOrderService {

    private final PaymentOrderDomainService paymentOrderDomainService;
    public PaymentOrderServiceImpl(PaymentOrderDomainService paymentOrderDomainService) {
     this.paymentOrderDomainService = paymentOrderDomainService;
    }

    // Guardamos el estado completo de la orden
    private final Map<String, GetPaymentOrderStatusResponse> paymentOrders = new HashMap<>();

    @Override
    public SubmitPaymentOrderResponse submitPaymentOrder(SubmitPaymentOrderRequest request) {

        String generatedId = "PO-" + UUID.randomUUID().toString().substring(0, 8);

        // Mapear manualmente request a entidad
        PaymentOrderEntity entity = PaymentOrderMapper.toEntity(request, generatedId);
        entity.setStatus("ACCEPTED");
        entity.setLastUpdate(OffsetDateTime.now());
        // Guardar
        PaymentOrderEntity saved = paymentOrderDomainService.save(entity);

        // Construir response desde lo guardado
        SubmitPaymentOrderResponse response = new SubmitPaymentOrderResponse();
        response.setPaymentOrderId(saved.getPaymentOrderId());
        response.setStatus(saved.getStatus());

        return response;
    }


    @Override
    public SubmitPaymentOrderResponse getPaymentOrder(String paymentOrderId) {
        SubmitPaymentOrderResponse submitPaymentOrderResponse =new SubmitPaymentOrderResponse();
        if (paymentOrderId == null) {
            return null;
        }
        Optional<PaymentOrderEntity> paymentOrder = paymentOrderDomainService.findById(paymentOrderId);
        submitPaymentOrderResponse.setPaymentOrderId(paymentOrder.get().getPaymentOrderId());
        submitPaymentOrderResponse.setStatus(paymentOrder.get().getStatus());
        return submitPaymentOrderResponse;
    }

    @Override
    public GetPaymentOrderStatusResponse getPaymentOrderStatus(String paymentOrderId) {
        GetPaymentOrderStatusResponse getPaymentOrderStatusResponse =new GetPaymentOrderStatusResponse();
        Optional<PaymentOrderEntity> paymentOrder = paymentOrderDomainService.findById(paymentOrderId);
        getPaymentOrderStatusResponse.setPaymentOrderId(paymentOrder.get().getPaymentOrderId());
        getPaymentOrderStatusResponse.setStatus(paymentOrder.get().getStatus());
        getPaymentOrderStatusResponse.setLastUpdate(paymentOrder.get().getLastUpdate());
        return getPaymentOrderStatusResponse;
    }
}
