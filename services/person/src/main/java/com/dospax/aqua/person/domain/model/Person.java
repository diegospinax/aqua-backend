package com.dospax.aqua.person.domain.model;

import com.dospax.aqua.person.domain.valueobject.*;

public record Person(
        PersonId id,
        PersonName name,
        PersonLastname lastname,
        PersonTelephone telephone,
        PersonColor color,
        PersonArea area,
        PersonIsActive isActive
) {
}
