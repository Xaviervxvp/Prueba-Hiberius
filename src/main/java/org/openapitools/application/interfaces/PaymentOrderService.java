package org.openapitools.application.interfaces;

import org.openapitools.application.dtos.request.SubmitPaymentOrderRequest;
import org.openapitools.application.dtos.response.SubmitPaymentOrderResponse;
import org.openapitools.application.dtos.response.GetPaymentOrderStatusResponse;

public interface PaymentOrderService {

    SubmitPaymentOrderResponse submitPaymentOrder(SubmitPaymentOrderRequest request);

    SubmitPaymentOrderResponse getPaymentOrder(String paymentOrderId);

    GetPaymentOrderStatusResponse getPaymentOrderStatus(String paymentOrderId);
}
