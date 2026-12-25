package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Email;

import java.util.regex.Pattern;

public final class EmailValidator implements ConstraintValidator<Email> {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9.!#$%&'*+/=?^_`{|}~-]+@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$");

    public boolean isValid(Object v, Email a) {
        if (v == null) return true;
        if (!(v instanceof CharSequence)) throw new IllegalArgumentException("@Email supports CharSequence");
        return EMAIL.matcher((CharSequence) v).matches();
    }
}