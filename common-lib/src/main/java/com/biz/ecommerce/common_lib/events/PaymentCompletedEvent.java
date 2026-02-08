package com.biz.ecommerce.common_lib.events;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class PaymentCompletedEvent {
private String correlationId;
    private String orderId;
    private String paymentId;
    private BigDecimal paidAmount;
    private String paymentMethod;
    private String status; // SUCCESS / FAILED
}
