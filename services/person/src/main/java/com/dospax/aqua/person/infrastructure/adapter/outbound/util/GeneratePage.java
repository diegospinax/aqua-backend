package com.dospax.aqua.person.infrastructure.adapter.outbound.util;

import com.dospax.aqua.person.domain.model.Page;
import org.springframework.data.domain.Slice;

import java.util.function.Function;

public interface GeneratePage {
    static <T, R> Page<R> fromSlice(Slice<T> slice, int pageNumber, Function<T, R> mapFunction) {
        return new Page<>(
                slice.getContent().stream()
                        .map(mapFunction).toList(),
                pageNumber,
                slice.hasNext()
        );
    }
}
