package org.shirkoubian.miniValidator.metadata;

import java.lang.reflect.*;

public final class GenericTypes {
    private GenericTypes() {
    }

    public static Type argument(Type t, int i) {
        if (t instanceof ParameterizedType) {
            Type[] a = ((ParameterizedType) t).getActualTypeArguments();
            if (i >= 0 && i < a.length) return a[i];
        }
        if (t instanceof GenericArrayType && i == 0) return ((GenericArrayType) t).getGenericComponentType();
        if (t instanceof Class<?> && ((Class<?>) t).isArray() && i == 0) return ((Class<?>) t).getComponentType();
        return Object.class;
    }

    public static Class<?> rawClass(Type t) {
        if (t instanceof Class<?>) return (Class<?>) t;
        if (t instanceof ParameterizedType) return rawClass(((ParameterizedType) t).getRawType());
        if (t instanceof GenericArrayType) {
            Class<?> c = rawClass(((GenericArrayType) t).getGenericComponentType());
            return c == null ? null : Array.newInstance(c, 0).getClass();
        }
        if (t instanceof WildcardType) {
            Type[] b = ((WildcardType) t).getUpperBounds();
            return b.length == 0 ? Object.class : rawClass(b[0]);
        }
        if (t instanceof TypeVariable<?>) {
            Type[] b = ((TypeVariable<?>) t).getBounds();
            return b.length == 0 ? Object.class : rawClass(b[0]);
        }
        return null;
    }
}
