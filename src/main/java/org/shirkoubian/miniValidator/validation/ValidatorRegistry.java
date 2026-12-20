package org.shirkoubian.miniValidator.validation;

import org.shirkoubian.miniValidator.annotations.*;
import org.shirkoubian.miniValidator.validators.*;

import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;

public class ValidatorRegistry {

    private final Map<Class<? extends Annotation>, ConstraintValidator> validatorMap = new HashMap<>();

    public ValidatorRegistry() {
        register(Email.class, new EmailValidator());
        register(Max.class, new MaxValidator());
        register(Min.class, new MinValidator());
        register(NotBlank.class, new NotBlankValidator());
        register(NotEmpty.class, new NotEmptyValidator());
        register(NotNull.class, new NotNullValidator());
        register(Pattern.class, new PattenValidator());
        register(Positive.class, new PositiveValidator());
        register(Size.class, new SizeValidator());
    }

    public <A extends Annotation> void register(Class<A> annotationType, ConstraintValidator<A> validator) {
        validatorMap.put(annotationType, validator);
    }

    public ConstraintValidator getValidator(Class<? extends Annotation> annotationType){
        return validatorMap.get(annotationType);
    }
}
