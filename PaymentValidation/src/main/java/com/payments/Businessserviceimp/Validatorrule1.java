package com.payments.Businessserviceimp;

import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.exception.PaymentException;
import com.payments.exception.ValidationErrorCode;
import com.payments.pojo.CreatePaymentReq;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class Validatorrule1 implements BusinessValidator{

    @Override
    public void ValidatePayment(CreatePaymentReq createPaymentReq) {
        String firstname=createPaymentReq.getUser().getFirstname();
        if(firstname.contains("hello")) {
            throw new PaymentException(ValidationErrorCode.VALIDATOR_RULE1_FAILED);
        }
        log.info("validator one is passed");

    }

}