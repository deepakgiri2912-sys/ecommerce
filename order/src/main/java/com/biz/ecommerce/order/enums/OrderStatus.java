package com.biz.ecommerce.order.enums;


public enum OrderStatus {

    // Initial
    CREATED,

    // Saga progress states
    INVENTORY_RESERVED,
    PAYMENT_INITIATED,
    PAYMENT_COMPLETED,
    SHIPMENT_CREATED,

    // Final states
    CONFIRMED,
    CANCELLED,
    FAILED
}