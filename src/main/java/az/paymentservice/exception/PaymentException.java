package az.paymentservice.exception;

import az.paymentservice.enums.ErrorCode;
import az.paymentservice.exception.base.AppException;

import java.util.UUID;

public class PaymentException extends AppException {

    public PaymentException(ErrorCode errorCode, String logMessage) {
        super(errorCode, logMessage);
    }

    public static PaymentException notFound(UUID paymentId) {
        return new PaymentException(ErrorCode.PAYMENT_NOT_FOUND,
                "Payment not found with id: " + paymentId);
    }

    public static PaymentException alreadyProcessed(UUID paymentId) {
        return new PaymentException(ErrorCode.PAYMENT_ALREADY_PROCESSED,
                "Payment already processed: " + paymentId);
    }

    public static PaymentException failed(String reason) {
        return new PaymentException(ErrorCode.PAYMENT_FAILED,
                "Payment failed: " + reason);
    }

    public static PaymentException notRefundable(UUID paymentId) {
        return new PaymentException(ErrorCode.PAYMENT_NOT_REFUNDABLE,
                "Payment is not refundable: " + paymentId);
    }

    public static PaymentException forbidden() {
        return new PaymentException(ErrorCode.PAYMENT_FORBIDDEN,
                "Access to this payment is forbidden");
    }

    public static PaymentException notFoundByOrderId(UUID orderId) {
        return new PaymentException(ErrorCode.PAYMENT_NOT_FOUND,
                "Payment not found for orderId: " + orderId);
    }
}
