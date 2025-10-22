package com.dospax.aqua.person.domain.valueobject;

import com.dospax.aqua.person.domain.exception.PersonFieldException;

import java.util.Objects;

public class PersonIsActive implements ValueObject<Boolean> {

    private final Boolean value;

    public PersonIsActive(Boolean value) {
        validate(value);
        this.value = value;
    }

    @Override
    public void validate(Boolean value) {
        if (value == null) {
            throw new PersonFieldException("Person active status cannot be null.");
        }
    }

    public Boolean getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonIsActive that)) return false;
        return Objects.equals(getValue(), that.getValue());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getValue());
    }
}
