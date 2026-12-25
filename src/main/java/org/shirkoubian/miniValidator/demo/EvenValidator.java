package org.shirkoubian.miniValidator.demo;

import org.shirkoubian.miniValidator.demo.annotations.Even;
import org.shirkoubian.miniValidator.validators.ConstraintValidator;

public final class EvenValidator implements ConstraintValidator<Even> {
    public boolean isValid(Object value, Even annotation) {
        if (value == null) return true;
        if (!(value instanceof Number)) throw new IllegalArgumentException("@Even requires a number");
        return ((Number) value).longValue() % 2 == 0;
    }
}
