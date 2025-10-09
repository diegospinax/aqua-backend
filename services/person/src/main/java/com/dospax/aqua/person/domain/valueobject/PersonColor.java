package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;

import java.util.Objects;

public class PersonColor implements ValueObject<String> {
    private final String value;

    public PersonColor(String value) {
        validate(value);
        this.value = value.replaceAll("\\s", "");
    }

    @Override
    public void validate(String value) {
        if (value == null || value.isBlank())
            throw new PersonFieldException("Person color is required.");

        value = value.replaceAll("\\s", "");
        String regex = "^#([a-fA-F0-9]{6}|[a-fA-F0-9]{3})$";

        if (!value.matches(regex))
            throw new PersonFieldException("Invalid person color provided.");
    }

    public String getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonColor color)) return false;
        return Objects.equals(getValue(), color.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
