package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.NotNull;

public class NotNullValidator implements ConstraintValidator<NotNull>{
    @Override
    public boolean isValid(Object value, NotNull annotation) {
        return value != null;
    }
}
