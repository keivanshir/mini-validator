package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Size;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

public class SizeValidator implements ConstraintValidator<Size>{

    @Override
    public boolean isValid(Object value, Size annotation) {
        if (value == null) {
            return true;
        }

        int size;

        if (value instanceof CharSequence) {
            size = ((CharSequence) value).length();

        } else if (value instanceof Collection<?>) {
            size = ((Collection<?>) value).size();

        } else if (value instanceof Map<?, ?>) {
            size = ((Map<?, ?>) value).size();

        } else if (value.getClass().isArray()) {
            size = Array.getLength(value);

        } else {
            throw new IllegalArgumentException("@Size does not support " + value.getClass().getName());
        }

        return size >= annotation.min() && size <= annotation.max();
    }
}
