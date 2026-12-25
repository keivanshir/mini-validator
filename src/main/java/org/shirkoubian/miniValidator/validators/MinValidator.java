package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Min;
import org.shirkoubian.miniValidator.utils.NumberUtils;

import java.math.BigDecimal;

public class MinValidator implements ConstraintValidator<Min>{
    @Override
    public boolean isValid(Object value, Min annotation) {

        if (value == null) {
            return true;
        }

        BigDecimal actual = NumberUtils.toBigDecimal(value);
        BigDecimal minimum = BigDecimal.valueOf(annotation.min());

        return actual.compareTo(minimum) >= 0;
    }
}
