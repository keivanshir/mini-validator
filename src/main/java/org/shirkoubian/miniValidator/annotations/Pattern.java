package org.shirkoubian.miniValidator.annotations;

import org.shirkoubian.miniValidator.annotations.groups.Default;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.RECORD_COMPONENT})
public @interface Pattern {
    String regexp();

    String message() default "must match the required pattern";

    Class<?>[] groups() default {Default.class};
}
