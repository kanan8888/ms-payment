package az.paymentservice.service.impl;

import az.paymentservice.annotation.ActionLog;
import az.paymentservice.dao.entity.Payment;
import az.paymentservice.dao.repository.PaymentRepository;
import az.paymentservice.dto.response.PaymentResponse;
import az.paymentservice.event.OrderEvent;
import az.paymentservice.exception.PaymentException;
import az.paymentservice.mapper.PaymentMapper;
import az.paymentservice.messaging.PaymentEventPublisher;
import az.paymentservice.provider.PaymentProvider;
import az.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static az.paymentservice.enums.LogAction.GetPayment;
import static az.paymentservice.enums.LogAction.ProcessPayment;
import static az.paymentservice.enums.PaymentStatus.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentProvider paymentProvider;
    private final PaymentEventPublisher paymentEventPublisher;

    @ActionLog(ProcessPayment)
    @Transactional
    public PaymentResponse processPayment(UUID paymentId, UUID customerId) {
        var payment = findById(paymentId);

        if (!payment.getCustomerId().equals(customerId)) {
            throw PaymentException.forbidden();
        }

        if (payment.getStatus() != PENDING) {
            throw PaymentException.alreadyProcessed(paymentId);
        }

        var reference = paymentProvider.charge(
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentMethod()
        );

        payment.setProviderReference(reference);
        payment.setStatus(COMPLETED);

        log.info("ActionLog.ProcessPayment.info - paymentId: {}, orderId: {}, reference: {}",
                paymentId, payment.getOrderId(), reference);

        paymentEventPublisher.publish(payment, COMPLETED);

        return PaymentMapper.toPaymentResponse(payment);
    }

    @ActionLog(GetPayment)
    public PaymentResponse getPayment(UUID paymentId, UUID customerId) {
        var payment = findById(paymentId);

        if (!payment.getCustomerId().equals(customerId)) {
            throw PaymentException.forbidden();
        }

        return PaymentMapper.toPaymentResponse(payment);
    }


    @Transactional
    public void handleOrderCreated(OrderEvent event) {
        var payment = PaymentMapper.toPayment(event);
        var saved = paymentRepository.save(payment);
        log.info("ActionLog.CreatePayment.info - paymentId: {}", saved.getId());
    }

    @Transactional
    public void handleOrderDelivered(OrderEvent event) {
        var payment = paymentRepository.findByOrderId(event.getOrderId())
                .orElseThrow(() -> PaymentException.notFoundByOrderId(event.getOrderId()));

        if (payment.getStatus() != COMPLETED) {
            log.warn("ActionLog.HandleOrderDelivered.skip - paymentId: {}, status: {}",
                    payment.getId(), payment.getStatus());
            return;
        }

        log.info("ActionLog.HandleOrderDelivered.info - paymentId: {}", payment.getId());
    }

    @Transactional
    public void handleOrderCancelled(OrderEvent event) {
        paymentRepository.findByOrderId(event.getOrderId())
                .ifPresent(payment -> {
                    if (payment.getStatus() == COMPLETED) {
                        paymentProvider.refund(payment.getProviderReference());
                        payment.setStatus(REFUNDED);
                        log.info("ActionLog.RefundPayment.info - paymentId: {}, orderId: {}",
                                payment.getId(), event.getOrderId());
                        paymentEventPublisher.publish(payment, REFUNDED);
                    }
                });
    }


    private Payment findById(UUID id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> PaymentException.notFound(id));
    }
}
