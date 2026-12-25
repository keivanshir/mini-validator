package org.shirkoubian.miniValidator.validation;

import java.util.*;

public final class ValidationResult {
    private final List<ValidationError> errors = new ArrayList<>();

    public void addError(ValidationError error) {
        errors.add(Objects.requireNonNull(error));
    }

    public void addErrors(Collection<ValidationError> values) {
        errors.addAll(values);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public List<ValidationError> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    public int getErrorCount() {
        return errors.size();
    }

    @Override
    public String toString() {
        return "ValidationResult{valid=" + isValid() + ", errors=" + errors + '}';
    }
}
