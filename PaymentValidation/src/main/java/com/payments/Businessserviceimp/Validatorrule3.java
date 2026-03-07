package com.payments.Businessserviceimp;

import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.exception.PaymentException;
import com.payments.exception.ValidationErrorCode;
import com.payments.pojo.CreatePaymentReq;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class Validatorrule3 implements BusinessValidator {

    @Override
    public void ValidatePayment(CreatePaymentReq createPaymentReq) {
        Long amount = createPaymentReq.getPayment().getAmount();
        if (amount != null && amount > 500) {
            throw new PaymentException(ValidationErrorCode.VALIDATOR_RULE3_FAILED);
        }
        log.info("Validator three is passed");
    }
}