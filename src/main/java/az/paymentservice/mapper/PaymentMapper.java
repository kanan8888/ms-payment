package az.paymentservice.mapper;

import az.paymentservice.dao.entity.Payment;
import az.paymentservice.dto.response.PaymentResponse;
import az.paymentservice.enums.PaymentStatus;
import az.paymentservice.event.OrderEvent;
import az.paymentservice.event.PaymentEvent;
import lombok.experimental.UtilityClass;

import java.time.Instant;

@UtilityClass
public class PaymentMapper {

    public PaymentEvent toPaymentEvent(Payment payment, PaymentStatus status) {
        return PaymentEvent.builder()
                .paymentId(payment.getId())
                .orderId(payment.getOrderId())
                .customerId(payment.getCustomerId())
                .customerEmail(payment.getCustomerEmail())
                .amount(payment.getAmount())
                .status(status)
                .timestamp(Instant.now().toString())
                .build();
    }

    public PaymentResponse toPaymentResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .orderId(payment.getOrderId())
                .customerId(payment.getCustomerId())
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .paymentMethod(payment.getPaymentMethod())
                .providerReference(payment.getProviderReference())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }

    public Payment toPayment(OrderEvent event) {
        return Payment.builder()
                .orderId(event.getOrderId())
                .customerId(event.getCustomerId())
                .customerEmail(event.getCustomerEmail())
                .amount(event.getDeliveryFee())
                .paymentMethod(event.getPaymentMethod())
                .build();
    }
}
