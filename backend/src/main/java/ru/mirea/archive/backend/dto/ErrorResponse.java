package ru.mirea.archive.backend.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        String correlationId,
        Map<String, String> validationErrors
) {
    public ErrorResponse {
        if (timestamp == null) {
            timestamp = LocalDateTime.now();
        }
    }

    public ErrorResponse(int status, String error, String message, String path, String correlationId) {
        this(LocalDateTime.now(), status, error, message, path, correlationId, null);
    }

    public ErrorResponse(int status, String error, String message, String path, String correlationId, Map<String, String> validationErrors) {
        this(LocalDateTime.now(), status, error, message, path, correlationId, validationErrors);
    }
}
