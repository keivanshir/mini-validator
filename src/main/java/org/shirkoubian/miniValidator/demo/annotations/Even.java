package org.shirkoubian.miniValidator.demo.annotations;

import org.shirkoubian.miniValidator.annotations.groups.Default;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Even {
    String message() default "must be even";

    Class<?>[] groups() default {Default.class};
}
