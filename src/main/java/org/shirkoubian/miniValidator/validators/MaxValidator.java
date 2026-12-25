package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Max;
import org.shirkoubian.miniValidator.utils.NumberUtils;

import java.math.BigDecimal;

public class MaxValidator implements ConstraintValidator<Max> {
    @Override
    public boolean isValid(Object value, Max annotation) {
        if (value == null){
            return true;
        }

        BigDecimal actual = NumberUtils.toBigDecimal(value);
        BigDecimal maximum = BigDecimal.valueOf(annotation.max());

        return actual.compareTo(maximum) <= 0;
    }
}
