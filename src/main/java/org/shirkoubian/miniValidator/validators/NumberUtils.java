package org.shirkoubian.miniValidator.validators;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class NumberUtils {
    private NumberUtils() {
    }

    public static BigDecimal toBigDecimal(Object value) {
        if (!(value instanceof Number))
            throw new IllegalArgumentException("Expected a numeric value but got " + value.getClass().getName());
        if (value instanceof BigDecimal) return (BigDecimal) value;
        if (value instanceof BigInteger) return new BigDecimal((BigInteger) value);
        if (value instanceof Byte || value instanceof Short || value instanceof Integer || value instanceof Long)
            return BigDecimal.valueOf(((Number) value).longValue());
        double d = ((Number) value).doubleValue();
        if (!Double.isFinite(d)) throw new IllegalArgumentException("NaN and infinity are not supported");
        return new BigDecimal(value.toString());
    }
}
