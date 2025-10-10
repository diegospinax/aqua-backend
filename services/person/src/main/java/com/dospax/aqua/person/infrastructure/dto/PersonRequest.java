package com.dospax.aqua.person.infrastructure.dto;

public record PersonRequest(
        String id,
        String name,
        String lastname,
        String telephone,
        String color,
        String area
) {

    public PersonRequest withId(String id) {
        return new PersonRequest(id, name, lastname, telephone, color, area);
    }
}
