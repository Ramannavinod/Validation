package com.payments.exception;

public final class ValidationMessages {
    private ValidationMessages() {}

    public static final String SUCCESS_URL_REQUIRED = "10001|Success URL is required";
    public static final String SUCCESS_URL_INVALID = "10002|Success URL must start with http:// or https://";

    public static final String CANCEL_URL_REQUIRED = "10003|Cancel URL is required";
    public static final String CANCEL_URL_INVALID = "10004|Cancel URL must start with http:// or https://";

    public static final String MODE_REQUIRED = "10005|Mode is required";

    public static final String LINEITEMS_REQUIRED = "10006|At least one line item is required";
}
