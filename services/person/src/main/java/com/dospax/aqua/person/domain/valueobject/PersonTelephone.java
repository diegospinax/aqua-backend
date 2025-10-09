package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import com.dospax.aqua.person.domain.util.StringSanitizer;

import java.util.Objects;

public class PersonTelephone implements ValueObject<String> {
    private final String value;

    public PersonTelephone(String value) {
        validate(value);
        this.value = StringSanitizer.digits(value);
    }

    @Override
    public void validate(String value) {
        if (value == null || value.isBlank())
            throw new PersonFieldException("Person telephone is required.");

        value = StringSanitizer.digits(value);
        String regex = "^\\d{10}$";

        if (!value.matches(regex))
            throw new PersonFieldException("Person telephone must be 10 digits.");
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonTelephone telephone)) return false;
        return Objects.equals(getValue(), telephone.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
