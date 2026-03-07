package com.payments.serviceimp;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.payments.Businessservice.BusinessValidator;
import com.payments.Businessservice.ValidatorRuleEnum;
import com.payments.pojo.CreatePaymentReq;
import com.payments.serviceinter.PaymentServiceinter;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceimpl implements PaymentServiceinter {

    @Value("${business.validator.rule}")
    private String rule;

    private final ApplicationContext applicationContext;

    @Override
    public String createPayment(CreatePaymentReq createPaymentReq) {

        if (createPaymentReq == null) {
            throw new RuntimeException("Object is null");
        }

        String[] validators = rule.split(",");

        for (String validator : validators) {

            String validatorName = validator.trim();

            log.info("Executing validator: {}", validatorName);

            Optional<Class<? extends BusinessValidator>> validation =
                    ValidatorRuleEnum.getValidatorClassByRule(validatorName);

            if (!validation.isPresent()) {
                log.warn("Validator not found for rule: {}", validatorName);
                continue;
            }

            BusinessValidator valid = applicationContext.getBean(validation.get());

            valid.ValidatePayment(createPaymentReq);
        }

        log.info("Payment is successfully created: {}", createPaymentReq);

        return "Payment is successfully created";
    }
}