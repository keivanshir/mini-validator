package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Size;

import java.util.Collection;

public class SizeValidator implements ConstraintValidator<Size>{

    @Override
    public boolean isValid(Object value, Size annotation) {

        if ((value instanceof String)){
            int valueLength = String.valueOf(value).length();
            return valueLength >= annotation.min() && valueLength <= annotation.max();
        }

        if ((value instanceof Collection<?> castedObject)) {
            int valueLength = castedObject.size();
            return valueLength >= annotation.min() && valueLength <= annotation.max();
        }

        return false;
    }
}
