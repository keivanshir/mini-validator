package org.shirkoubian.miniValidator.validation;

import java.util.Objects;

public final class ValidationError {
    private final String field;
    private final String message;
    private final String annotation;

    public ValidationError(String field, String message) {
        this(field, message, null);
    }

    public ValidationError(String field, String message, String annotation) {
        this.field = Objects.requireNonNull(field);
        this.message = Objects.requireNonNull(message);
        this.annotation = annotation;
    }

    public String getField() {
        return field;
    }

    public String getMessage() {
        return message;
    }

    public String getAnnotation() {
        return annotation;
    }

    @Override
    public String toString() {
        return field + ": " + message;
    }
}
