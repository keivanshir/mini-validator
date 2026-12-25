package org.shirkoubian.miniValidator.utils;

import java.math.BigDecimal;

public final class NumberUtils {

    private NumberUtils() {}

    public static BigDecimal toBigDecimal(Object value) {

        if (!(value instanceof Number)) {
            throw new IllegalArgumentException(
                    "Value must be numeric"
            );
        }

        return new BigDecimal(value.toString());
    }
}
