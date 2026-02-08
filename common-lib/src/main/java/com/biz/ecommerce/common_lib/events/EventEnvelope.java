package com.biz.ecommerce.common_lib.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EventEnvelope<T> {


    private UUID eventId;
    private String eventType; // OrderCreated
    private String eventVersion; // v1
    private Instant occurredAt;


    private String sourceService; // order-service
    private String correlationId; // trace across services


    private T payload;


// getters / setters / constructors
}


