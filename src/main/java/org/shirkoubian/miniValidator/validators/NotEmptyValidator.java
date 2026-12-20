package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.NotEmpty;

import java.util.Collection;

public class NotEmptyValidator implements ConstraintValidator<NotEmpty> {

    @Override
    public boolean isValid(Object value, NotEmpty annotation) {
        if (value != null){
            if (value instanceof String stringObject){
                return !stringObject.isEmpty();
            }
            if (value instanceof Collection<?> collectionObject) {
                return !collectionObject.isEmpty();
            }
        }
        return false;
    }
}
