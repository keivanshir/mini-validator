package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.NotBlank;

public final class NotBlankValidator implements ConstraintValidator<NotBlank> {
    public boolean isValid(Object v, NotBlank a) {
        return v == null || !(v instanceof CharSequence) ? false : !v.toString().trim().isEmpty();
    }
}