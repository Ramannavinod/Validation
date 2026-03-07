package com.payments.exception;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Globalexception {

    @ExceptionHandler(PaymentException.class)
    public ResponseEntity<FieldValidationError> handlePaymentException(PaymentException e) {

        HttpStatus status = e != null && e.getHttpStatus() != null ? e.getHttpStatus() : HttpStatus.INTERNAL_SERVER_ERROR;
        String code = e != null && e.getErrorcode() != null ? e.getErrorcode() : ValidationErrorCode.VALIDATION_FAILED.getCode();
        String message = e != null && e.getErrormessage() != null ? e.getErrormessage() : "Validation failed";

        FieldValidationError fv = new FieldValidationError(code, message);

        return new ResponseEntity<>(fv, status);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<FieldValidationError> handleValidationException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();

        // default fallback
        String code = ValidationErrorCode.VALIDATION_FAILED.getCode();
        String message = e.getMessage();

        if (!fieldErrors.isEmpty()) {
            FieldError fe = fieldErrors.get(0); // prefer the first error for the response
            String field = fe.getField() != null ? fe.getField().toLowerCase() : "";
            String msg = fe.getDefaultMessage() != null ? fe.getDefaultMessage() : "";
            message = msg;

            if (field.contains("successurl")) {
                if (msg.toLowerCase().contains("required")) {
                    code = ValidationErrorCode.SUCCESS_URL_REQUIRED.getCode();
                } else {
                    code = ValidationErrorCode.SUCCESS_URL_INVALID.getCode();
                }
            } else if (field.contains("cancelurl")) {
                if (msg.toLowerCase().contains("required")) {
                    code = ValidationErrorCode.CANCEL_URL_REQUIRED.getCode();
                } else {
                    code = ValidationErrorCode.CANCEL_URL_INVALID.getCode();
                }
            } else if (field.contains("mode")) {
                code = ValidationErrorCode.MODE_REQUIRED.getCode();
            } else if (field.contains("lineitems") || msg.toLowerCase().contains("line item")) {
                code = ValidationErrorCode.LINEITEMS_REQUIRED.getCode();
            } else {
                // Generic field-level validation
                code = ValidationErrorCode.INVALID_FIELD.getCode();
            }
        }

        FieldValidationError fv = new FieldValidationError(code, message);
        return new ResponseEntity<>(fv, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<FieldValidationError> handleGenericException(Exception e) {
        FieldValidationError fv = new FieldValidationError(ValidationErrorCode.VALIDATION_FAILED.getCode(), e.getMessage());
        return new ResponseEntity<>(fv, HttpStatus.INTERNAL_SERVER_ERROR);
    }
   
}