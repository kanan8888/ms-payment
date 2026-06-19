package az.paymentservice.messaging;

import az.paymentservice.config.properties.RabbitMQProperties;
import az.paymentservice.dao.entity.Payment;
import az.paymentservice.enums.PaymentStatus;
import az.paymentservice.mapper.PaymentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentEventPublisher {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitMQProperties rabbitMQProperties;
    private final ObjectMapper objectMapper;

    public void publish(Payment payment, PaymentStatus status) {
        log.info("ActionLog.PaymentEventPublisher.publish.start - paymentId: {}, orderId: {}, status: {}",
                payment.getId(), payment.getOrderId(), status);
        try {
            var event = PaymentMapper.toPaymentEvent(payment, status);
            var message = objectMapper.writeValueAsString(event);

            rabbitTemplate.convertAndSend(
                    rabbitMQProperties.getExchange(),
                    rabbitMQProperties.getRoutingKeys().getPaymentCompleted(),
                    message
            );

            log.info("ActionLog.PaymentEventPublisher.publish.success - orderId: {}, status: {}",
                    payment.getOrderId(), status);

        } catch (Exception ex) {
            log.error("ActionLog.PaymentEventPublisher.publish.error - orderId: {}, reason: {}",
                    payment.getOrderId(), ex.getMessage());
        }
    }
}
