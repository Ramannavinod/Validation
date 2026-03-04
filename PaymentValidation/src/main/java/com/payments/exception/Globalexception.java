package com.payments.exception;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Globalexception {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ValidationErrorResponse handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, FieldValidationError> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String field = error.getField();
            String defaultMessage = error.getDefaultMessage();
            String code = error.getCode(); // e.g., NotBlank, Pattern, NotEmpty

            String fieldErrorCode = ValidationErrorCode.INVALID_FIELD.getCode();
            String fieldErrorMessage = defaultMessage;

            // If message follows "CODE|Message" format, use it directly
            if (defaultMessage != null && defaultMessage.contains("|")) {
                String[] parts = defaultMessage.split("\\|", 2);
                fieldErrorCode = parts[0];
                fieldErrorMessage = parts[1];
            } else {
                // Fallback: determine code from annotation name
                if ("NotBlank".equals(code) || "NotEmpty".equals(code)) {
                    fieldErrorCode = ValidationErrorCode.LINEITEMS_REQUIRED.getCode();
                    fieldErrorMessage = ValidationErrorCode.LINEITEMS_REQUIRED.getDefaultMessage();
                } else if ("Pattern".equals(code)) {
                    fieldErrorCode = ValidationErrorCode.SUCCESS_URL_INVALID.getCode();
                    fieldErrorMessage = ValidationErrorCode.SUCCESS_URL_INVALID.getDefaultMessage();
                } else {
                    fieldErrorCode = ValidationErrorCode.INVALID_FIELD.getCode();
                    fieldErrorMessage = ValidationErrorCode.INVALID_FIELD.getDefaultMessage();
                }
            }

            FieldValidationError fieldError = new FieldValidationError(fieldErrorCode, fieldErrorMessage);
            errors.put(field, fieldError);
        });

        ValidationErrorResponse response;
        if (errors.size() == 1) {
            // return top-level errorcode/errormessage for single field error
            FieldValidationError only = errors.values().iterator().next();
            response = new ValidationErrorResponse(only.getErrorcode(), only.getErrormessage(), errors);
        } else {
            response = new ValidationErrorResponse(
                    ValidationErrorCode.VALIDATION_FAILED.getCode(),
                    ValidationErrorCode.VALIDATION_FAILED.getDefaultMessage(),
                    errors
            );
        }

        return response;
    }
}