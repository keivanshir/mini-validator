package org.shirkoubian.miniValidator.metadata;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * ClassValue avoids a global strong-key map retaining application class loaders.
 */
public final class MetadataProvider {
    private final ClassValue<List<FieldMetadata>> cache = new ClassValue<List<FieldMetadata>>() {
        @Override
        protected List<FieldMetadata> computeValue(Class<?> type) {
            return extract(type);
        }
    };

    public List<FieldMetadata> getMetadata(Class<?> type) {
        return cache.get(Objects.requireNonNull(type, "type"));
    }

    private List<FieldMetadata> extract(Class<?> type) {
        List<Class<?>> hierarchy = new ArrayList<>();
        for (Class<?> c = type; c != null && c != Object.class; c = c.getSuperclass()) hierarchy.add(c);
        Collections.reverse(hierarchy);
        List<FieldMetadata> out = new ArrayList<>();
        for (Class<?> c : hierarchy)
            for (Field f : c.getDeclaredFields())
                if (!Modifier.isStatic(f.getModifiers()) && !f.isSynthetic()) out.add(new FieldMetadata(f));
        return Collections.unmodifiableList(out);
    }
}