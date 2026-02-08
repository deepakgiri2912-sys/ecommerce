package com.biz.ecommerce.order.saga;

import com.biz.ecommerce.common_lib.events.EventEnvelope;
import com.biz.ecommerce.common_lib.events.InventoryReserveFailedEvent;
import com.biz.ecommerce.common_lib.events.InventoryReservedEvent;
import com.biz.ecommerce.order.entity.OrderEntity;
import com.biz.ecommerce.order.enums.OrderStatus;
import com.biz.ecommerce.order.event.OrderEventPublisher;
import com.biz.ecommerce.order.messaging.publisher.PaymentCommandPublisher;
import com.biz.ecommerce.order.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventorySagaListener {

    private final OrderRepository orderRepository;
    private final PaymentCommandPublisher paymentPublisher;
    private final OrderEventPublisher orderEventPublisher;

    @KafkaListener(topics = "inventory.stock.reserved")
    public void onInventoryReserved(EventEnvelope<InventoryReservedEvent> envelope) {

        OrderEntity order = orderRepository
                .findById(envelope.getPayload().getOrderId())
                .orElseThrow();

        order.setStatus(OrderStatus.INVENTORY_RESERVED);
        orderRepository.save(order);

        // Move saga forward → payment
        paymentPublisher.publishProcessPayment(order.getOrderId(), envelope.getCorrelationId());
    }

    @KafkaListener(topics = "inventory.stock.reservation.failed")
    public void onInventoryFailed(EventEnvelope<InventoryReserveFailedEvent> envelope) {

        cancelOrder(envelope.getPayload().getOrderId());
    }

    private void cancelOrder(String orderId) {
        OrderEntity order = orderRepository.findById(orderId).orElseThrow();
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
