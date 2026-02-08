package com.biz.ecommerce.common_lib.events;

import lombok.Data;

@Data
public class PaymentFailedEvent {
    private String orderId;
    private String correlationId;
}
