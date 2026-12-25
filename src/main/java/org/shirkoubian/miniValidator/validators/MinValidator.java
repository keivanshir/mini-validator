package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Min;

import java.math.BigDecimal;

public final class MinValidator implements ConstraintValidator<Min> {
    @Override
    public boolean isValid(Object value, Min annotation) {
        if (value == null) return true;
        String configured = annotation.value().isEmpty()
                ? BigDecimal.valueOf(annotation.min()).toPlainString()
                : annotation.value();
        BigDecimal bound;
        try {
            bound = new BigDecimal(configured);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid @Min bound: " + configured, ex);
        }
        return NumberUtils.toBigDecimal(value).compareTo(bound) >= 0;
    }
}
