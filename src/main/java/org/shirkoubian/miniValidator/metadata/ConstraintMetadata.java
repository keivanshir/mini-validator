package org.shirkoubian.miniValidator.metadata;

import org.shirkoubian.miniValidator.annotations.groups.Default;
import org.shirkoubian.miniValidator.validation.Groups;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

public final class ConstraintMetadata {
    private final Annotation annotation;
    private final Method messageMethod, groupsMethod;

    public ConstraintMetadata(Annotation a) {
        annotation = a;
        messageMethod = find(a.annotationType(), "message");
        groupsMethod = find(a.annotationType(), "groups");
    }

    private static Method find(Class<?> c, String n) {
        try {
            Method m = c.getMethod(n);
            m.trySetAccessible();
            return m;
        } catch (NoSuchMethodException e) {
            return null;
        }
    }

    public Annotation getAnnotation() {
        return annotation;
    }

    public String getMessage() {
        if (messageMethod == null) return "Validation failed";
        try {
            return String.valueOf(messageMethod.invoke(annotation));
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot read annotation message", e);
        }
    }

    public boolean belongsTo(Class<?>[] requested) {
        Class<?>[] declared = {Default.class};
        if (groupsMethod != null) try {
            declared = (Class<?>[]) groupsMethod.invoke(annotation);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Cannot read groups", e);
        }
        return Groups.matches(declared, requested);
    }
}
