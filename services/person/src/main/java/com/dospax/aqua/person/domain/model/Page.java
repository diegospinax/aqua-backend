package com.dospax.aqua.person.domain.model;

import java.util.List;

public record Page<T>(
        List<T> data,
        int page,
        int size,
        boolean hasNext
) {
}
