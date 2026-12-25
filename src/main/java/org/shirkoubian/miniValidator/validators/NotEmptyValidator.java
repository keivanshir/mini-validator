package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.NotEmpty;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

public final class NotEmptyValidator implements ConstraintValidator<NotEmpty> {
    public boolean isValid(Object v, NotEmpty a) {
        if (v == null) return false;
        if (v instanceof CharSequence) return ((CharSequence) v).length() > 0;
        if (v instanceof Collection<?>) return !((Collection<?>) v).isEmpty();
        if (v instanceof Map<?, ?>) return !((Map<?, ?>) v).isEmpty();
        if (v.getClass().isArray()) return Array.getLength(v) > 0;
        throw new IllegalArgumentException("@NotEmpty does not support " + v.getClass().getName());
    }
}