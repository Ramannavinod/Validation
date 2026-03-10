package com.payments.Businessservice;

import java.util.Optional;

import com.payments.Businessservice.BusinessValidator;
import com.payments.Businessserviceimp.DuplicationTxnrefrence;

import lombok.RequiredArgsConstructor;
public enum ValidatorRuleEnum {
    DUPLICATIONTXTREF("DUPLICATIONTXTREF", DuplicationTxnrefrence.class);
    
    private final String ruleName;
    private final Class<? extends BusinessValidator> validatorClass;

    ValidatorRuleEnum(String ruleName, Class<? extends BusinessValidator> validatorClass) {
        this.ruleName = ruleName;
        this.validatorClass = validatorClass;
    }

    public String getRuleName() {
        return ruleName;
    }

    public Class<? extends BusinessValidator> getValidatorClass() {
        return validatorClass;
    }

    public static Optional<Class<? extends BusinessValidator>> getValidatorClassByRule(String ruleName) {
        if (ruleName == null) return Optional.empty();
        for (ValidatorRuleEnum v : values()) {
            if (v.ruleName.equalsIgnoreCase(ruleName.trim())) {
                return Optional.of(v.validatorClass);
            }
        }
        return Optional.empty();
    }
}
