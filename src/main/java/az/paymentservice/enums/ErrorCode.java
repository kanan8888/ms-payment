package az.paymentservice.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    PAYMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "payment.not.found"),
    PAYMENT_ALREADY_PROCESSED(HttpStatus.CONFLICT, "payment.already.processed"),
    PAYMENT_FAILED(HttpStatus.BAD_REQUEST, "payment.failed"),
    PAYMENT_NOT_REFUNDABLE(HttpStatus.BAD_REQUEST, "payment.not.refundable"),
    PAYMENT_FORBIDDEN(HttpStatus.FORBIDDEN, "payment.forbidden"),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "general.validation.error"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "general.internal.server.error"),
    INVALID_REQUEST_FORMAT(HttpStatus.BAD_REQUEST, "general.invalid.request.format"),
    CONFLICT(HttpStatus.CONFLICT, "general.conflict");

    private final HttpStatus status;
    private final String messageKey;
}
