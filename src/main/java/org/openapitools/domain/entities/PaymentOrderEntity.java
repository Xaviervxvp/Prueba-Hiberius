package org.openapitools.domain.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Setter
@Getter
@Entity
@Table(name = "payment_orders")
public class PaymentOrderEntity{

    @Id
    @Column(name = "payment_order_id")
    private String paymentOrderId;

    @Column(name = "external_reference")
    private String externalReference;

    @Column(name = "debtor_iban")
    private String debtorIban;

    @Column(name = "creditor_iban")
    private String creditorIban;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "currency")
    private String currency;

    @Column(name = "remittance_information")
    private String remittanceInformation;

    @Column(name = "requested_execution_date")
    private LocalDate requestedExecutionDate;

    @Column(name = "status")
    private String status;

    @Column(name = "last_update")
    private OffsetDateTime lastUpdate;

    public PaymentOrderEntity() {}
}
