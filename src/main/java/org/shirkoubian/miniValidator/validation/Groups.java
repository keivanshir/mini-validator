package org.shirkoubian.miniValidator.validation;

import org.shirkoubian.miniValidator.annotations.groups.Default;

public final class Groups {
    private Groups() {
    }

    public static Class<?>[] normalize(Class<?>... groups) {
        if (groups == null || groups.length == 0) return new Class<?>[]{Default.class};
        for (Class<?> g : groups)
            if (g == null || !g.isInterface())
                throw new IllegalArgumentException("Validation groups must be non-null interfaces: " + g);
        return groups.clone();
    }

    public static boolean matches(Class<?>[] declared, Class<?>[] requested) {
        for (Class<?> d : declared) for (Class<?> r : requested) if (d.isAssignableFrom(r)) return true;
        return false;
    }
}
