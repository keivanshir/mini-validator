package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Size;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

public final class SizeValidator implements ConstraintValidator<Size> {
    public boolean isValid(Object v, Size a) {
        if (v == null) return true;
        if (a.min() < 0 || a.max() < a.min()) throw new IllegalArgumentException("Invalid @Size range");
        int n;
        if (v instanceof CharSequence) n = ((CharSequence) v).length();
        else if (v instanceof Collection<?>) n = ((Collection<?>) v).size();
        else if (v instanceof Map<?, ?>) n = ((Map<?, ?>) v).size();
        else if (v.getClass().isArray()) n = Array.getLength(v);
        else throw new IllegalArgumentException("@Size does not support " + v.getClass().getName());
        return n >= a.min() && n <= a.max();
    }
}