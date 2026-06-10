package az.paymentservice.contoller;

import az.paymentservice.dto.response.PaymentResponse;
import az.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/{paymentId}/process")
    @ResponseStatus(OK)
    public PaymentResponse processPayment(
            @PathVariable UUID paymentId,
            @RequestHeader("X-User-Id") UUID customerId) {
        return paymentService.processPayment(paymentId, customerId);
    }

    @PreAuthorize("hasRole('CUSTOMER')")
    @GetMapping("/{paymentId}")
    @ResponseStatus(OK)
    public PaymentResponse getPayment(
            @PathVariable UUID paymentId,
            @RequestHeader("X-User-Id") UUID customerId) {
        return paymentService.getPayment(paymentId, customerId);
    }
}
