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

    // Validator-specific error codes
    VALIDATOR_RULE1_FAILED("10101", "FirstName Contains Hello"),
    VALIDATOR_RULE2_FAILED("10102", "LastName Contains Hello"),
    VALIDATOR_RULE3_FAILED("10103", "Amount is greater than excepted amount");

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