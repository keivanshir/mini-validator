package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Max;

import java.math.BigDecimal;

public final class MaxValidator implements ConstraintValidator<Max> {
    @Override
    public boolean isValid(Object value, Max annotation) {
        if (value == null) return true;
        String configured = annotation.value().isEmpty()
                ? BigDecimal.valueOf(annotation.max()).toPlainString()
                : annotation.value();
        BigDecimal bound;
        try {
            bound = new BigDecimal(configured);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid @Max bound: " + configured, ex);
        }
        return NumberUtils.toBigDecimal(value).compareTo(bound) <= 0;
    }
}
