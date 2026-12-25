package org.shirkoubian.miniValidator.annotations;

import org.shirkoubian.miniValidator.annotations.groups.Default;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.RECORD_COMPONENT})
public @interface Max {
    String message() default "must be less than or equal to {max}";

    double max() default Double.NaN;

    String value() default "";

    Class<?>[] groups() default {Default.class};
}
