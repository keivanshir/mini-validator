package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Min;

public class MinValidator implements ConstraintValidator<Min>{
    @Override
    public boolean isValid(Object value, Min annotation) {

        if (value == null){
            return false;
        }

        if (!(value instanceof Double)){
            return false;
        }

        return ((Double) value).compareTo(annotation.min()) > 0;
    }
}
