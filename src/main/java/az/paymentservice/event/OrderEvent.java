package az.paymentservice.event;

import az.paymentservice.enums.OrderStatus;
import az.paymentservice.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private UUID orderId;
    private UUID customerId;
    private String customerEmail;
    private UUID courierId;
    private OrderStatus status;
    private PaymentMethod paymentMethod;
    private BigDecimal deliveryFee;
    private BigDecimal distanceKm;
    private String timestamp;
}
