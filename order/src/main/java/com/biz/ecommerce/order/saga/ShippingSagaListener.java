package com.biz.ecommerce.order.saga;

import com.biz.ecommerce.common_lib.events.EventEnvelope;
import com.biz.ecommerce.common_lib.events.ShipmentCreatedEvent;
import com.biz.ecommerce.common_lib.events.ShipmentFailedEvent;
import com.biz.ecommerce.order.entity.OrderEntity;
import com.biz.ecommerce.order.enums.OrderStatus;
import com.biz.ecommerce.order.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShippingSagaListener {

    private final OrderRepository orderRepository;

    @KafkaListener(topics = "shipping.shipment.created")
    public void onShipmentCreated(EventEnvelope<ShipmentCreatedEvent> envelope) {

        OrderEntity order = orderRepository.findById(
                envelope.getPayload().getOrderId()).orElseThrow();

        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
    }

    @KafkaListener(topics = "shipping.shipment.failed")
    public void onShipmentFailed(EventEnvelope<ShipmentFailedEvent> envelope) {

        OrderEntity order = orderRepository.findById(
                envelope.getPayload().getOrderId()).orElseThrow();

        // TODO: refund payment + release inventory
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
