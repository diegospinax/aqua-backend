package com.dospax.aqua.person.domain.valueobject;

public interface ValueObject<T> {
    void validate(T value);
}
