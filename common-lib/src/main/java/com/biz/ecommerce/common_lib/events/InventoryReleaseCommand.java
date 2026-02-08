package com.biz.ecommerce.common_lib.events;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryReleaseCommand {
    private  String orderId;
    private String correlationId;
}
