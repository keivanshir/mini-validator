package org.shirkoubian.miniValidator.validation;

import org.shirkoubian.miniValidator.annotations.*;
import org.shirkoubian.miniValidator.validators.*;

import java.lang.annotation.Annotation;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public final class ValidatorRegistry {
    private final Map<Class<? extends Annotation>, ConstraintValidator<?>> validators = new ConcurrentHashMap<>();

    public ValidatorRegistry() {
        register(NotNull.class, new NotNullValidator());
        register(NotBlank.class, new NotBlankValidator());
        register(NotEmpty.class, new NotEmptyValidator());
        register(Min.class, new MinValidator());
        register(Max.class, new MaxValidator());
        register(Size.class, new SizeValidator());
        register(Email.class, new EmailValidator());
        register(Pattern.class, new PatternValidator());
        register(Positive.class, new PositiveValidator());
    }

    public <A extends Annotation> void register(Class<A> type, ConstraintValidator<A> validator) {
        validators.put(Objects.requireNonNull(type), Objects.requireNonNull(validator));
    }

    public ConstraintValidator<?> getValidator(Class<? extends Annotation> type) {
        return validators.get(type);
    }

    public boolean supports(Class<? extends Annotation> type) {
        return validators.containsKey(type);
    }
}
