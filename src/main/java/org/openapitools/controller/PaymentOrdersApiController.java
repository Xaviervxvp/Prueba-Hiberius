package org.openapitools.controller;

import org.openapitools.application.dtos.response.GetPaymentOrderStatusResponse;
import org.openapitools.application.dtos.request.SubmitPaymentOrderRequest;
import org.openapitools.application.dtos.response.SubmitPaymentOrderResponse;
import org.openapitools.application.interfaces.PaymentOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import jakarta.annotation.Generated;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen")
@Controller
@RequestMapping("${openapi.paymentInitiation.base-path:/payment-initiation}")
public class PaymentOrdersApiController implements PaymentOrdersApi {

    @Autowired
    private PaymentOrderService paymentOrderService;

    @Override
    public ResponseEntity<SubmitPaymentOrderResponse> submitPaymentOrder(
            @Valid @RequestBody SubmitPaymentOrderRequest request) {

        SubmitPaymentOrderResponse response = paymentOrderService.submitPaymentOrder(request);
        return ResponseEntity.status(201).body(response);
    }
    @Override
    public ResponseEntity<GetPaymentOrderStatusResponse> getPaymentOrderStatus(String paymentOrderId) {
        GetPaymentOrderStatusResponse response = paymentOrderService.getPaymentOrderStatus(paymentOrderId);
        return ResponseEntity.ok(response);
    }
    @Override
    public ResponseEntity<SubmitPaymentOrderResponse> getPaymentOrder(String paymentOrderId) {
        SubmitPaymentOrderResponse response = paymentOrderService.getPaymentOrder(paymentOrderId);
        return ResponseEntity.ok(response);
    }
}
