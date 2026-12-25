package org.shirkoubian.miniValidator.annotations;

import org.shirkoubian.miniValidator.annotations.groups.Default;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.RECORD_COMPONENT})
public @interface Min {
    String message() default "must be greater than or equal to {min}";

    double min() default Double.NaN;

    String value() default "";

    Class<?>[] groups() default {Default.class};
}
