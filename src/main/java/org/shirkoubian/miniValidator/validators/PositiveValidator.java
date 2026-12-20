package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Positive;

public class PositiveValidator implements ConstraintValidator<Positive> {

    @Override
    public boolean isValid(Object value, Positive annotation) {
        if (value == null){
            return false;
        }

        if (value instanceof Number){
            return ((Number) value).doubleValue() > 0x0;
        }

        return false;
    }
}
