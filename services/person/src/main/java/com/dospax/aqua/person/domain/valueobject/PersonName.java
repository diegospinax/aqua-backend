package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import com.dospax.aqua.person.domain.util.StringSanitizer;

import java.util.Objects;

public class PersonName implements ValueObject<String> {
    private final String value;

    public PersonName(String value) {
        validate(value);
        this.value = StringSanitizer.text(value);
    }

    @Override
    public void validate(String value) {
        if (value == null || value.isBlank())
            throw new PersonFieldException("Person name is required.");

        value = StringSanitizer.text(value);
        String regex = "^\\p{Lu}+(?:_\\p{Lu}+)?$";

        if (!value.matches(regex))
            throw new PersonFieldException("Invalid person name provided.");
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonName name)) return false;
        return Objects.equals(getValue(), name.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
