package ru.mirea.archive.backend.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record DocumentNoteDto(
        UUID id,
        UUID requestUuid,
        String authorUsername,
        String content,
        boolean pinned,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
