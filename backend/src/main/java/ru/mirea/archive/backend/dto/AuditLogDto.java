package ru.mirea.archive.backend.dto;

import java.time.LocalDateTime;

public record AuditLogDto(
        Long id,
        String username,
        String event,
        String entityType,
        String entityId,
        String correlationId,
        String details,
        LocalDateTime createdAt
) {
}
