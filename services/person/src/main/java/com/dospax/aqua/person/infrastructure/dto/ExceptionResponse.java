package com.dospax.aqua.person.infrastructure.dto;

import java.time.Instant;

public record ExceptionResponse(
        String message,
        Instant timestamp,
        String requestPath
) {
}
