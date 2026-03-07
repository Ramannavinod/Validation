package com.payments.exception;

import lombok.Data;

@Data
public class FieldValidationError {
    private String errorcode;
    private String errormessage;
//    private String field; // optional: name of the field that caused the validation error

    public FieldValidationError() {}

    public FieldValidationError(String errorcode, String errormessage) {
        this.errorcode = errorcode;
        this.errormessage = errormessage;
    }

//    public FieldValidationError(String errorcode, String errormessage, String field) {
//        this.errorcode = errorcode;
//        this.errormessage = errormessage;
////        this.field = field;
//    }

}