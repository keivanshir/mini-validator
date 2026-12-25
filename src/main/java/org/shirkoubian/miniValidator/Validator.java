package org.shirkoubian.miniValidator;

import org.shirkoubian.miniValidator.validation.ValidationResult;

public interface Validator {
    ValidationResult validate(Object object);

    ValidationResult validate(Object object, Class<?>... groups);
}
