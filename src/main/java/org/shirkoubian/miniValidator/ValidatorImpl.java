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
import java.util.Collection;

public class ValidatorImpl implements Validator{

    private final ValidatorRegistry registry;

    public ValidatorImpl(ValidatorRegistry validatorRegistry) {
        this.registry = validatorRegistry;
    }


    public ValidationResult validate(Object object, Class<?>... groups) {
        return validate(object, "");
    }


    private ValidationResult validate(Object object, String parentPath){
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

                String fieldPath = parentPath.isEmpty()
                        ? field.getName()
                        : parentPath + "." + field.getName();

                Object value = field.get(object);

                if (field.isAnnotationPresent(Valid.class)) {

                    if (value instanceof Collection<?>) {

                        Collection<?> collection = (Collection<?>) value;

                        int index = 0;

                        for (Object element : collection) {

                            if (element != null) {

                                ValidationResult nestedResult = validate(element, fieldPath + "[" + index + "]");

                                result.addErrors(nestedResult.getErrors());
                            }

                            index++;
                        }

                    } else {
                        ValidationResult nestedResult = validate(value, fieldPath);

                        result.addErrors(nestedResult.getErrors());
                    }
                }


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
                                        fieldPath,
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
