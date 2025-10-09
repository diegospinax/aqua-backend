package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import com.dospax.aqua.person.domain.util.StringSanitizer;

import java.util.Objects;

public class PersonLastname implements ValueObject<String> {
    private final String value;

    public PersonLastname(String value) {
        validate(value);
        this.value = StringSanitizer.text(value);
    }

    @Override
    public void validate(String value) {
        if (value == null || value.isBlank())
            throw new PersonFieldException("Person lastname is required.");

        value = StringSanitizer.text(value);
        String regex = "^\\p{Lu}+(?:_\\p{Lu}+)?$";

        if (!value.matches(regex))
            throw new PersonFieldException("Invalid person lastname provided.");
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonLastname lastname)) return false;
        return Objects.equals(getValue(), lastname.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
