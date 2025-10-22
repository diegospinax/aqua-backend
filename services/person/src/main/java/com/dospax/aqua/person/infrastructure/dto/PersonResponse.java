package com.dospax.aqua.person.infrastructure.dto;

import com.dospax.aqua.person.domain.model.Area;

import java.util.UUID;

public record PersonResponse(
        UUID id,
        String name,
        String lastname,
        String telephone,
        String color,
        Area area,
        Boolean isActive
) {
}
