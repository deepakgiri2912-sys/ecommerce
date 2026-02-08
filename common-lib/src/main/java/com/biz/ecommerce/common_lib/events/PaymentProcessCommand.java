package com.biz.ecommerce.common_lib.events;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PaymentProcessCommand {
    private String orderId;
    private BigDecimal amount;
    private String correlationId;
}
