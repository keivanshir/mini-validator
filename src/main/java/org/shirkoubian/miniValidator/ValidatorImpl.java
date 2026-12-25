package org.shirkoubian.miniValidator;

import org.shirkoubian.miniValidator.annotations.groups.Default;
import org.shirkoubian.miniValidator.metadata.ConstraintMetadata;
import org.shirkoubian.miniValidator.metadata.FieldMetadata;
import org.shirkoubian.miniValidator.metadata.GenericTypes;
import org.shirkoubian.miniValidator.metadata.MetadataProvider;
import org.shirkoubian.miniValidator.validation.Groups;
import org.shirkoubian.miniValidator.validation.ValidationError;
import org.shirkoubian.miniValidator.validation.ValidationResult;
import org.shirkoubian.miniValidator.validation.ValidatorRegistry;
import org.shirkoubian.miniValidator.validators.ConstraintValidator;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.*;

/**
 * Reflection-based validation engine. Instances are safe to share when registered validators are thread-safe.
 */
public final class ValidatorImpl implements Validator {
    private final ValidatorRegistry registry;
    private final MetadataProvider metadataProvider;

    public ValidatorImpl(ValidatorRegistry registry) {
        this(registry, new MetadataProvider());
    }

    public ValidatorImpl(ValidatorRegistry registry, MetadataProvider provider) {
        this.registry = Objects.requireNonNull(registry);
        this.metadataProvider = Objects.requireNonNull(provider);
    }

    @Override
    public ValidationResult validate(Object object) {
        return validate(object, Default.class);
    }

    @Override
    public ValidationResult validate(Object object, Class<?>... groups) {
        if (object == null) throw new IllegalArgumentException("Object to validate cannot be null");
        Class<?>[] normalized = Groups.normalize(groups);
        ValidationResult result = new ValidationResult();
        Set<Object> active = Collections.newSetFromMap(new IdentityHashMap<>());
        validateObject(object, "", normalized, active, result);
        return result;
    }

    private void validateObject(Object object, String path, Class<?>[] groups, Set<Object> active, ValidationResult result) {
        if (object == null || isSimple(object.getClass())) return;
        if (!active.add(object)) return;
        try {
            for (FieldMetadata fm : metadataProvider.getMetadata(object.getClass())) {
                Field field = fm.getField();
                String fieldPath = path.isEmpty() ? field.getName() : path + "." + field.getName();
                Object value;
                try {
                    value = field.get(object);
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Cannot read " + fieldPath, e);
                }
                for (ConstraintMetadata cm : fm.getConstraints()) {
                    Annotation annotation = cm.getAnnotation();
                    ConstraintValidator<?> validator = registry.getValidator(annotation.annotationType());
                    if (validator == null) continue;
                    if (!cm.belongsTo(groups)) continue;
                    boolean valid;
                    try {
                        valid = invokeValidator(validator, value, annotation);
                    } catch (RuntimeException e) {
                        throw new IllegalArgumentException("Invalid constraint configuration at '" + fieldPath + "' (" + annotation.annotationType().getSimpleName() + "): " + e.getMessage(), e);
                    }
                    if (!valid)
                        result.addError(new ValidationError(fieldPath, interpolate(cm.getMessage(), annotation), annotation.annotationType().getSimpleName()));
                }
                if (fm.isCascaded() && value != null)
                    cascade(value, fm.getGenericType(), fieldPath, groups, active, result);
            }
        } finally {
            active.remove(object);
        }
    }

    private void cascade(Object value, Type declaredType, String path, Class<?>[] groups, Set<Object> active, ValidationResult result) {
        if (value == null) return;
        if (value instanceof Optional<?>) {
            Optional<?> optional = (Optional<?>) value;
            Type elementType = GenericTypes.argument(declaredType, 0);
            optional.ifPresent(element -> cascadeElement(element, elementType, path, groups, active, result));
            return;
        }
        if (value instanceof Map<?, ?>) {
            Type valueType = GenericTypes.argument(declaredType, 1);
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
                String key = String.valueOf(entry.getKey()).replace("\\", "\\\\").replace("]", "\\]");
                cascadeElement(entry.getValue(), valueType, path + "[" + key + "]", groups, active, result);
            }
            return;
        }
        if (value instanceof Iterable<?>) {
            Type elementType = GenericTypes.argument(declaredType, 0);
            int i = 0;
            for (Object element : (Iterable<?>) value) {
                cascadeElement(element, elementType, path + "[" + i + "]", groups, active, result);
                i++;
            }
            return;
        }
        if (value.getClass().isArray()) {
            Type component = GenericTypes.argument(declaredType, 0);
            for (int i = 0; i < Array.getLength(value); i++)
                cascadeElement(Array.get(value, i), component, path + "[" + i + "]", groups, active, result);
            return;
        }
        Class<?> expected = GenericTypes.rawClass(declaredType);
        if (expected != null && expected != Object.class && !expected.isAssignableFrom(value.getClass())) {
            result.addError(new ValidationError(path, "Expected " + expected.getTypeName() + " but found " + value.getClass().getTypeName(), "TYPE_MISMATCH"));
            return;
        }
        validateObject(value, path, groups, active, result);
    }

    private void cascadeElement(Object element, Type expectedType, String path, Class<?>[] groups, Set<Object> active, ValidationResult result) {
        if (element == null) return;
        Class<?> expected = GenericTypes.rawClass(expectedType);
        if (expected != null && expected != Object.class && !expected.isAssignableFrom(element.getClass())) {
            result.addError(new ValidationError(path, "Expected " + expected.getTypeName() + " but found " + element.getClass().getTypeName(), "TYPE_MISMATCH"));
            return;
        }
        cascade(element, expectedType, path, groups, active, result);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static boolean invokeValidator(ConstraintValidator validator, Object value, Annotation annotation) {
        return validator.isValid(value, annotation);
    }

    private static boolean isSimple(Class<?> c) {
        return c.isPrimitive() || c.isEnum() || c == String.class || c == Boolean.class || Number.class.isAssignableFrom(c) || c == Character.class || c.getName().startsWith("java.time.") || c.getName().startsWith("java.lang.");
    }

    private static String interpolate(String message, Annotation a) {
        String out = message;
        for (Method m : a.annotationType().getDeclaredMethods()) {
            if (m.getParameterCount() != 0 || m.getName().equals("message") || m.getName().equals("groups")) continue;
            try {
                m.trySetAccessible();
                out = out.replace("{" + m.getName() + "}", String.valueOf(m.invoke(a)));
            } catch (ReflectiveOperationException ignored) {
            }
        }
        if (a instanceof org.shirkoubian.miniValidator.annotations.Min) {
            org.shirkoubian.miniValidator.annotations.Min x = (org.shirkoubian.miniValidator.annotations.Min) a;
            out = message.replace("{min}", x.value().isEmpty() ? String.valueOf(x.min()) : x.value());
        } else if (a instanceof org.shirkoubian.miniValidator.annotations.Max) {
            org.shirkoubian.miniValidator.annotations.Max x = (org.shirkoubian.miniValidator.annotations.Max) a;
            out = message.replace("{max}", x.value().isEmpty() ? String.valueOf(x.max()) : x.value());
        }
        return out;
    }
}
