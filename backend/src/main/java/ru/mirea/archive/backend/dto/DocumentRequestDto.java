package ru.mirea.archive.backend.dto;

import ru.mirea.archive.backend.domain.Priority;
import ru.mirea.archive.backend.domain.RequestStatus;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

public record DocumentRequestDto(
        UUID uuid,
        String requestNumber,
        Long userId,
        String userName,
        String userDepartment,
        String documentTitle,
        String description,
        String category,
        RequestStatus status,
        Priority priority,
        int pageCount,
        boolean confidential,
        int estimatedDays,
        boolean archived,
        Long version,
        Set<String> tags,
        int notesCount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public DocumentRequestDto {
        tags = tags != null ? Set.copyOf(tags) : Set.of();
    }
}
