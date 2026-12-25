package org.shirkoubian.miniValidator.validators;

import java.lang.annotation.Annotation;

@FunctionalInterface
public interface ConstraintValidator<A extends Annotation> {
    boolean isValid(Object value, A annotation);
}
