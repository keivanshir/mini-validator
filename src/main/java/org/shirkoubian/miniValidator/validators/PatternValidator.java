package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Pattern;

import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.PatternSyntaxException;

public final class PatternValidator implements ConstraintValidator<Pattern> {
    private final ConcurrentHashMap<String, java.util.regex.Pattern> cache = new ConcurrentHashMap<>();

    public boolean isValid(Object v, Pattern a) {
        if (v == null) return true;
        if (!(v instanceof CharSequence)) throw new IllegalArgumentException("@Pattern supports CharSequence");
        try {
            return cache.computeIfAbsent(a.regexp(), java.util.regex.Pattern::compile).matcher((CharSequence) v).matches();
        } catch (PatternSyntaxException e) {
            throw new IllegalArgumentException("Invalid @Pattern regexp: " + a.regexp(), e);
        }
    }
}