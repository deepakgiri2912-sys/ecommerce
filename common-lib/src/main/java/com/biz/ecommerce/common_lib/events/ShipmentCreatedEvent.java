package com.biz.ecommerce.common_lib.events;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShipmentCreatedEvent {
    private String orderId;
    private String correlationId;
}
