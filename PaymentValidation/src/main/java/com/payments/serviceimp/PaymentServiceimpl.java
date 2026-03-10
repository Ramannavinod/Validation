package com.payments.serviceimp;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.Businessservice.ValidatorRuleEnum;
import com.payments.exception.PaymentException;
import com.payments.exception.ValidationErrorCode;
import com.payments.pojo.CreatePaymentReq;
import com.payments.service.HmacSha256;
import com.payments.serviceinter.PaymentServiceinter;
import com.payments.util.UtilJsonUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceimpl implements PaymentServiceinter {

    @Value("${business.validator.rule}")
    private String rule;

    private final ApplicationContext applicationContext;
    private final UtilJsonUtil jsonUtil;
    
    private final HmacSha256 hmacSha256;

    @Override
    public String createPayment(CreatePaymentReq createPaymentReq, String hmacSignature) {
    	
    	if(hmacSignature==null||hmacSignature.isEmpty()) {
    		throw new PaymentException(ValidationErrorCode.SIGNATURE_NULL.getCode(),
    				ValidationErrorCode.SIGNATURE_NULL.getDefaultMessage(),
    				HttpStatus.BAD_REQUEST);
    	}

        if (createPaymentReq == null) {
            throw new RuntimeException("CreatePaymentReq cannot be null");
        }

        log.info("Received HMAC Signature: {}", hmacSignature);
        
        String jsoninput=jsonUtil.convertObjectToJson(createPaymentReq);
        
        String calculatedsignature =hmacSha256.computehmacsha256(jsoninput);
        log.info(calculatedsignature);

        
        if(!calculatedsignature.equals(hmacSignature)) {
        	log.info("does not match");
        	throw new PaymentException(ValidationErrorCode.KEY_DOES_NOT_MATCH.getCode(),
        			ValidationErrorCode.KEY_DOES_NOT_MATCH.getDefaultMessage(),
        			HttpStatus.BAD_REQUEST);
        }
        // Split validators from properties file
        String[] validators = rule.split(",");

        for (String validator : validators) {

            String validatorName = validator.trim();

            log.info("Executing validator: {}", validatorName);

            Optional<Class<? extends BusinessValidator>> validatorClass =
                    ValidatorRuleEnum.getValidatorClassByRule(validatorName);

            if (validatorClass.isEmpty()) {
                log.warn("No validator found for rule: {}", validatorName);
                continue;
            }

            BusinessValidator businessValidator =
                    applicationContext.getBean(validatorClass.get());

            businessValidator.ValidatePayment(createPaymentReq);
        }

        log.info("Payment successfully created for MerchantTxnRef: {}",
                createPaymentReq.getPayment().getMerchantTxnRef());

        return "Payment successfully created";
    }
}