package com.biz.ecommerce.order.messaging.publisher;


import com.biz.ecommerce.common_lib.events.InventoryReleaseCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryCommandPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String RELEASE_TOPIC = "inventory.release.command";

    public void publishReleaseInventory(String orderId, String correlationId) {

        InventoryReleaseCommand command = new InventoryReleaseCommand();
        command.setOrderId(orderId);
        command.setCorrelationId(correlationId);

        kafkaTemplate.send(RELEASE_TOPIC, orderId, command);
    }
}