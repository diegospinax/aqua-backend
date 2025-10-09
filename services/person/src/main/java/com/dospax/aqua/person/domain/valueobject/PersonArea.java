package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;
import com.dospax.aqua.person.domain.model.Area;
import com.dospax.aqua.person.domain.util.StringSanitizer;

import java.util.Objects;

public class PersonArea implements ValueObject<String> {
    private final Area value;

    public PersonArea(String value) {
        validate(value);
        this.value = Area.valueOf(StringSanitizer.text(value));
    }

    @Override
    public void validate(String value) {
        if (value == null || value.isBlank())
            throw new PersonFieldException("Person area is required.");

        value = StringSanitizer.text(value);

        try {
            Area.valueOf(value);
        } catch (IllegalArgumentException e) {
            throw new PersonFieldException("Invalid person area provided.");
        }
    }

    public Area getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonArea area)) return false;
        return getValue() == area.getValue();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
