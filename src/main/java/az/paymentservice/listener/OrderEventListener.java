package az.paymentservice.listener;

import az.paymentservice.event.OrderEvent;
import az.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderEventListener {

    private final PaymentService paymentService;
    private final ObjectMapper objectMapper;

    //@ActionLog(HandleOrderEvent)
    @RabbitListener(queues = "#{rabbitMQProperties.queues.orderEvents}")
    public void handleOrderEvent(String message) {
        try {
            var event = objectMapper.readValue(message, OrderEvent.class);
            log.info("ActionLog.PaymentEventListener - received event, " +
                    "orderId: {}, status: {}", event.getOrderId(), event.getStatus());

            switch (event.getStatus()) {
                case CREATED   -> paymentService.handleOrderCreated(event);
                case DELIVERED -> paymentService.handleOrderDelivered(event);
                case CANCELLED -> paymentService.handleOrderCancelled(event);
            }
        } catch (Exception ex) {
            log.error("ActionLog.PaymentEventListener - failed to process message: {}", message, ex);
        }
    }
}
