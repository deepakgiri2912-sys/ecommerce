package com.biz.ecommerce.order.event;

import com.biz.ecommerce.common_lib.dto.OrderRequest;
import com.biz.ecommerce.common_lib.events.EventEnvelope;
import com.biz.ecommerce.common_lib.events.OrderCreatedEvent;
import com.biz.ecommerce.order.entity.OrderEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishOrderCreated(
            OrderEntity order,
            OrderRequest request,
            String correlationId) {

        OrderCreatedEvent event = new OrderCreatedEvent();
        event.setOrderId(order.getOrderId());
        event.setCustomerId(order.getCustomerId());
        event.setTotalAmount(order.getTotalAmount());

        EventEnvelope<OrderCreatedEvent> envelope =
                new EventEnvelope<>();

        envelope.setEventId(UUID.randomUUID());
        envelope.setEventType("OrderCreated");
        envelope.setEventVersion("v1");
        envelope.setOccurredAt(Instant.now());
        envelope.setSourceService("order-service");
        envelope.setCorrelationId(correlationId);
        envelope.setPayload(event);

        kafkaTemplate.send("order.order.created", order.getOrderId(), envelope);
    }
}
