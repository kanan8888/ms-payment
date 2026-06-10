package az.paymentservice.service;

import az.paymentservice.dto.response.PaymentResponse;
import az.paymentservice.event.OrderEvent;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse processPayment(UUID paymentId, UUID customerId);
    PaymentResponse getPayment(UUID paymentId, UUID customerId);
    void handleOrderCreated(OrderEvent event);
    void handleOrderDelivered(OrderEvent event);
    void handleOrderCancelled(OrderEvent event);
}
