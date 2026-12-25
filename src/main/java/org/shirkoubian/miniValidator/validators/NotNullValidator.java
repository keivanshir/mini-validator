package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.NotNull;

public final class NotNullValidator implements ConstraintValidator<NotNull> {
    public boolean isValid(Object v, NotNull a) {
        return v != null;
    }
}