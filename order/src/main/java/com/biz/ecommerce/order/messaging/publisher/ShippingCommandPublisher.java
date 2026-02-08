package com.biz.ecommerce.order.messaging.publisher;

import com.biz.ecommerce.common_lib.events.ShippingCreateCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ShippingCommandPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String CREATE_SHIPMENT_TOPIC = "shipping.create.command";


    public void publishCreateShipment(String orderId, String correlationId) {

        ShippingCreateCommand command = new ShippingCreateCommand();
        command.setOrderId(orderId);
        command.setCorrelationId(correlationId);

        kafkaTemplate.send(CREATE_SHIPMENT_TOPIC, orderId, command);
    }
}