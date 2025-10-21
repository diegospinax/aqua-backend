package com.dospax.aqua.person.infrastructure.adapter.inbound;

import com.dospax.aqua.person.application.exception.BusinessException;
import com.dospax.aqua.person.domain.exception.PageFieldException;
import com.dospax.aqua.person.domain.exception.PersonFieldException;
import com.dospax.aqua.person.infrastructure.dto.ExceptionResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({BusinessException.class, PersonFieldException.class, PageFieldException.class})
    public ResponseEntity<ExceptionResponse> handleBusinessException(RuntimeException ex, HttpServletRequest request) {
        String requestPath = buildRequestPath(request);

        ExceptionResponse response = buildExceptionResponse(ex.getMessage(), requestPath);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponse> handleGenericException(RuntimeException ex, HttpServletRequest request) {
        log.error("Exception occurred: {}", ex.getMessage(), ex);
        String requestPath = buildRequestPath(request);

        ExceptionResponse response = buildExceptionResponse("Something went wrong.", requestPath);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    private String buildRequestPath(HttpServletRequest request) {
        String method = request.getMethod();
        String path = request.getRequestURI();
        String queryString = request.getQueryString();

        return method + " " + path + (queryString != null ? "?" + queryString : "");
    }

    private ExceptionResponse buildExceptionResponse(String message, String requestPath){
        return new ExceptionResponse(
                message,
                Instant.now(),
                requestPath
        );
    }
}
