package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Positive;

import java.math.BigDecimal;

public final class PositiveValidator implements ConstraintValidator<Positive> {
    public boolean isValid(Object v, Positive a) {
        if (v == null) return true;
        return NumberUtils.toBigDecimal(v).compareTo(BigDecimal.ZERO) > 0;
    }
}