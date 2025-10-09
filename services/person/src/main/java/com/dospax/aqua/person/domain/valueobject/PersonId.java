package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;

import java.util.Objects;
import java.util.UUID;

public class PersonId implements ValueObject<String> {
    private final UUID value;

    public PersonId(String value) {
        validate(value);
        this.value = UUID.fromString(value);
    }

    @Override
    public void validate(String value) {
        if (value == null)
            throw new PersonFieldException("Person id cannot be null");
        try {
            UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            throw new PersonFieldException("Invalid person id provided.");
        }
    }

    public UUID getValue() {
        return this.value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonId personId)) return false;
        return Objects.equals(getValue(), personId.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}