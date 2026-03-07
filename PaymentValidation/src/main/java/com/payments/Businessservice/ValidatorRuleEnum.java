package com.payments.Businessservice;

import java.util.Optional;

import com.payments.Businessservice.BusinessValidator;
import com.payments.Businessserviceimp.Validatorrule1;
import com.payments.Businessserviceimp.Validatorrule2;
import com.payments.Businessserviceimp.Validatorrule3;

public enum ValidatorRuleEnum {
    VALIDATOR_RULE1("VALIDATOR_RULE1", Validatorrule1.class),
    VALIDATOR_RULE2("VALIDATOR_RULE2", Validatorrule2.class),
    VALIDATOR_RULE3("VALIDATOR_RULE3", Validatorrule3.class);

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
