package com.dospax.aqua.person.application.util;

import com.dospax.aqua.person.domain.model.Person;

public interface UpdateHelper {

    static Person updatePersonFields(Person existing, Person updated) {
        return new Person(
                existing.id(),
                updated.name() != null ? updated.name() : existing.name(),
                updated.lastname() != null ? updated.lastname() : existing.lastname(),
                updated.telephone() != null ? updated.telephone() : existing.telephone(),
                updated.color() != null ? updated.color() : existing.color(),
                updated.area() != null ? updated.area() : existing.area(),
                updated.isActive() != null ? updated.isActive() : existing.isActive()
        );
    }
}
