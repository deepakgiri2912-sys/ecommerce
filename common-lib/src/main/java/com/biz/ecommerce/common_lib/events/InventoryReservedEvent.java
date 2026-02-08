package com.biz.ecommerce.common_lib.events;

import lombok.Data;

import java.util.List;

@Data
public class InventoryReservedEvent {
    private String orderId;
    private String correlationId;
    private List<ReservedItem> items;
    public static class ReservedItem {
        private String productId;
        private int reservedQty;
    }
}
