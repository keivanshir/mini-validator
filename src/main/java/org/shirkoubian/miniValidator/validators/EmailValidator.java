package org.shirkoubian.miniValidator.validators;

import org.shirkoubian.miniValidator.annotations.Email;

import java.util.regex.Pattern;

public class EmailValidator implements ConstraintValidator<Email> {

    private static Pattern EMAIL_REGEX = Pattern.compile(
            "^(?=.{1,64}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@"
            + "[^-][A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$");

    @Override
    public boolean isValid(Object value, Email annotation) {

        if (value == null){
            return false;
        }

        if (!(value instanceof String)){
            return false;
        }

        return EMAIL_REGEX.matcher(String.valueOf(value)).matches();
    }
}
