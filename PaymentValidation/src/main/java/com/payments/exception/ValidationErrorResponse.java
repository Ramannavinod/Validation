package com.payments.exception;

import java.util.Map;

public class ValidationErrorResponse {
    private String errorcode;
    private String errormessage;
    private Map<String, FieldValidationError> fieldErrors;

    public ValidationErrorResponse() {}

    public ValidationErrorResponse(String errorcode, String errormessage, Map<String, FieldValidationError> fieldErrors) {
        this.errorcode = errorcode;
        this.errormessage = errormessage;
        this.fieldErrors = fieldErrors;
    }

    public String getErrorcode() {
        return errorcode;
    }

    public void setErrorcode(String errorcode) {
        this.errorcode = errorcode;
    }

    public String getErrormessage() {
        return errormessage;
    }

    public void setErrormessage(String errormessage) {
        this.errormessage = errormessage;
    }

    public Map<String, FieldValidationError> getFieldErrors() {
        return fieldErrors;
    }

    public void setFieldErrors(Map<String, FieldValidationError> fieldErrors) {
        this.fieldErrors = fieldErrors;
    }
}
