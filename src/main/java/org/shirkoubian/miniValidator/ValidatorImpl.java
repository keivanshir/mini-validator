package org.shirkoubian.miniValidator;

import org.shirkoubian.miniValidator.annotations.Valid;
import org.shirkoubian.miniValidator.validation.ValidationError;
import org.shirkoubian.miniValidator.validation.ValidationResult;
import org.shirkoubian.miniValidator.validation.ValidatorRegistry;
import org.shirkoubian.miniValidator.validators.ConstraintValidator;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ValidatorImpl implements Validator{

    private final ValidatorRegistry registry;

    public ValidatorImpl(ValidatorRegistry validatorRegistry) {
        this.registry = validatorRegistry;
    }

    public ValidationResult validate(Object object, Class<?>... groups) {

        ValidationResult result = new ValidationResult();

        if (object == null) {
            throw new IllegalArgumentException(
                    "Object cannot be null"
            );
        }

        Class<?> clazz = object.getClass();

        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {

            field.setAccessible(true);

            try {

                if (field.isAnnotationPresent(Valid.class)) {

                    Object nestedObject = field.get(object);

                    if (nestedObject != null) {
                        ValidationResult nestedResult = validate(nestedObject);
                        result.addErrors(nestedResult.getErrors());
                    }
                }

                Object value = field.get(object);

                Annotation[] annotations = field.getDeclaredAnnotations();

                for (Annotation annotation : annotations) {

                    ConstraintValidator validator = registry.getValidator(annotation.annotationType());

                    if (validator == null) {
                        continue;
                    }

                    boolean valid = validator.isValid(value,  annotation);

                    if (!valid) {

                        Method method = annotation.annotationType().getDeclaredMethod("message", null);
                        Object message = method.invoke(annotation);

                        result.addError(
                                new ValidationError(
                                        field.getName(),
                                        String.valueOf(message)
                                )
                        );
                    }
                }

            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }

        return result;
    }
}
