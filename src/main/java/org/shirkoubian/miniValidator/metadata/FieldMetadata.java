package org.shirkoubian.miniValidator.metadata;

import org.shirkoubian.miniValidator.annotations.Valid;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class FieldMetadata {
    private final Field field;
    private final Type genericType;
    private final List<ConstraintMetadata> constraints;
    private final boolean cascaded;

    public FieldMetadata(Field f) {
        field = f;
        genericType = f.getGenericType();
        try {
            if (!f.trySetAccessible()) throw new IllegalStateException("Cannot access field " + f);
        } catch (RuntimeException e) {
            throw new IllegalStateException("Cannot access field " + f, e);
        }
        List<ConstraintMetadata> c = new ArrayList<>();
        for (Annotation a : f.getDeclaredAnnotations()) if (!(a instanceof Valid)) c.add(new ConstraintMetadata(a));
        constraints = Collections.unmodifiableList(c);
        cascaded = f.isAnnotationPresent(Valid.class);
    }

    public Field getField() {
        return field;
    }

    public Type getGenericType() {
        return genericType;
    }

    public List<ConstraintMetadata> getConstraints() {
        return constraints;
    }

    public boolean isCascaded() {
        return cascaded;
    }
}
