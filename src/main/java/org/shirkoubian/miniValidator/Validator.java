package org.shirkoubian.miniValidator;

import org.shirkoubian.miniValidator.annotations.groups.Default;
import org.shirkoubian.miniValidator.validation.ValidationResult;

public interface Validator {

    default ValidationResult validate(Object object) throws IllegalAccessException {
        return validate(object, Default.class);
    };

    ValidationResult validate(Object object, Class<?>... groups) throws IllegalAccessException;
}
