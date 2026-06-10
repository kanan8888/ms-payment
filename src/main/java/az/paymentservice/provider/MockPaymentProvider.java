package az.paymentservice.provider;

import az.paymentservice.enums.PaymentMethod;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Slf4j
@Component
public class MockPaymentProvider implements PaymentProvider {

    @Override
    public String charge(UUID orderId, BigDecimal amount, PaymentMethod method) {
        log.info("ActionLog.MockPaymentProvider.charge - orderId: {}, amount: {}, method: {}",
                orderId, amount, method);
        return "MOCK-" + UUID.randomUUID();
    }

    @Override
    public void refund(String providerReference) {
        log.info("ActionLog.MockPaymentProvider.refund - providerReference: {}", providerReference);
    }
}
