package az.paymentservice.provider;

import az.paymentservice.enums.PaymentMethod;

import java.math.BigDecimal;
import java.util.UUID;

public interface PaymentProvider {
    String charge(UUID orderId, BigDecimal amount, PaymentMethod method);
    void refund(String providerReference);
}
