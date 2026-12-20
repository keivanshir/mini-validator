package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Max;

public class MaxValidator implements ConstraintValidator<Max> {
    @Override
    public boolean isValid(Object value, Max annotation) {
        if (value == null){
            return false;
        }

        if (!(value instanceof Double)){
            return false;
        }

        return ((Double) value).compareTo(annotation.max()) < 0;
    }
}
