package com.payments.exception;

public enum ValidationErrorCode {
    VALIDATION_FAILED("10000", "Validation failed"),
    SUCCESS_URL_REQUIRED("10001", "Success URL is required"),
    SUCCESS_URL_INVALID("10002", "Success URL must start with http:// or https://"),
    CANCEL_URL_REQUIRED("10003", "Cancel URL is required"),
    CANCEL_URL_INVALID("10004", "Cancel URL must start with http:// or https://"),
    MODE_REQUIRED("10005", "Mode is required"),
    LINEITEMS_REQUIRED("10006", "At least one line item is required"),
    INVALID_FIELD("10007", "Invalid field value"),
    PRIMARY_KEY_NOT_GENERATED("10008","Primary key is not generated"),
    DUPLICATION_KEY("10009","Duplication merchant txt"),
    KEY_DOES_NOT_MATCH("10010","Key does not match"),
    SIGNATURE_NULL("10011","HEADER IS NULL");

    private final String code;
    private final String defaultMessage;

    ValidationErrorCode(String code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public String getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
}
