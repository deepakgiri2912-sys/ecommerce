package com.biz.ecommerce.order.messaging.publisher;
import com.biz.ecommerce.common_lib.events.PaymentProcessCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentCommandPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "payment.process.command";

    public void publishProcessPayment(
            String orderId,
            String correlationId
    ) {
        PaymentProcessCommand command = new PaymentProcessCommand();
        command.setOrderId(orderId);
        command.setCorrelationId(correlationId);

        kafkaTemplate.send(TOPIC, orderId, command);
    }
}
