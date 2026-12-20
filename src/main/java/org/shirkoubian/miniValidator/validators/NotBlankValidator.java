package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.NotBlank;

public class NotBlankValidator implements ConstraintValidator<NotBlank>{
    @Override
    public boolean isValid(Object value, NotBlank annotation) {

        if (value == null) {
            return false;
        }

        if (!(value instanceof String)) {
            return false;
        }

        return !((String) value).trim().isEmpty();
    }
}
