package com.biz.ecommerce.order.saga;

import com.biz.ecommerce.common_lib.events.EventEnvelope;
import com.biz.ecommerce.common_lib.events.PaymentCompletedEvent;
import com.biz.ecommerce.common_lib.events.PaymentFailedEvent;
import com.biz.ecommerce.order.entity.OrderEntity;
import com.biz.ecommerce.order.enums.OrderStatus;
import com.biz.ecommerce.order.messaging.publisher.InventoryCommandPublisher;
import com.biz.ecommerce.order.messaging.publisher.ShippingCommandPublisher;
import com.biz.ecommerce.order.repo.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentSagaListener {

    private final OrderRepository orderRepository;
    private final InventoryCommandPublisher inventoryPublisher;
    private final ShippingCommandPublisher shippingPublisher;

    @KafkaListener(topics = "payment.payment.completed")
    public void onPaymentCompleted(EventEnvelope<PaymentCompletedEvent> envelope) {

        OrderEntity order = orderRepository.findById(
                envelope.getPayload().getOrderId()).orElseThrow();

        order.setStatus(OrderStatus.PAYMENT_COMPLETED);
        orderRepository.save(order);

        // Move saga forward → shipping
        shippingPublisher.publishCreateShipment(order.getOrderId(), envelope.getCorrelationId());
    }

    @KafkaListener(topics = "payment.payment.failed")
    public void onPaymentFailed(EventEnvelope<PaymentFailedEvent> envelope) {

        String orderId = envelope.getPayload().getOrderId();

        // Compensate inventory
        inventoryPublisher.publishReleaseInventory(orderId, envelope.getCorrelationId());

        cancelOrder(orderId);
    }

    private void cancelOrder(String orderId) {
        OrderEntity order = orderRepository.findById(orderId).orElseThrow();
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }
}
