package com.payments.exception;

import org.springframework.http.HttpStatus;

public class PaymentException extends RuntimeException{

    private static final long serialVersionUID = 1L;

    private final String errorcode;
    private final String errormessage;
    private final HttpStatus httpStatus;

    public PaymentException() {
        super();
        this.errorcode = null;
        this.errormessage = null;
        this.httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
    }

    public PaymentException(String errorcode, String errormessage, HttpStatus httpStatus) {
        super(errormessage);
        this.errorcode = errorcode;
        this.errormessage = errormessage;
        this.httpStatus = httpStatus != null ? httpStatus : HttpStatus.INTERNAL_SERVER_ERROR;
    }

    public PaymentException(String errorcode, String errormessage) {
        this(errorcode, errormessage, HttpStatus.BAD_REQUEST);
    }

    // Convenience: create from ValidationErrorCode
    public PaymentException(ValidationErrorCode code, HttpStatus httpStatus) {
        this(code != null ? code.getCode() : null, code != null ? code.getDefaultMessage() : null, httpStatus);
    }

    public PaymentException(ValidationErrorCode code) {
        this(code, HttpStatus.BAD_REQUEST);
    }

    public String getErrorcode() {
        return errorcode;
    }

    public String getErrormessage() {
        return errormessage;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

}