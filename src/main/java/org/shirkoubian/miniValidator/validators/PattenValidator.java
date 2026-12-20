package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Pattern;

public class PattenValidator implements ConstraintValidator<Pattern> {
    @Override
    public boolean isValid(Object value, Pattern annotation) {
        if (value == null) {
            return true;
        }

        if (value instanceof String castedObject){
            return java.util.regex.Pattern.matches(annotation.regexp(), castedObject);
        }
        return false;
    }
}
