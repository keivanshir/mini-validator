package org.shirkoubian.miniValidator;

import org.junit.jupiter.api.Test;
import org.shirkoubian.miniValidator.annotations.groups.Default;
import org.shirkoubian.miniValidator.validation.ValidatorRegistry;
import org.shirkoubian.miniValidator.validators.ConstraintValidator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static org.junit.jupiter.api.Assertions.assertFalse;

class CustomValidatorTest {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    @interface StartsWithA {
        String message() default "must start with A";

        Class<?>[] groups() default {Default.class};
    }

    static class StartsWithAValidator implements ConstraintValidator<StartsWithA> {
        public boolean isValid(Object v, StartsWithA a) {
            return v == null || v.toString().startsWith("A");
        }
    }

    static class Model {
        @StartsWithA
        String code = "bad";
    }

    @Test
    void customValidatorsCanBeRegisteredWithoutChangingEngine() {
        ValidatorRegistry r = new ValidatorRegistry();
        r.register(StartsWithA.class, new StartsWithAValidator());
        assertFalse(new ValidatorImpl(r).validate(new Model()).isValid());
    }
}
