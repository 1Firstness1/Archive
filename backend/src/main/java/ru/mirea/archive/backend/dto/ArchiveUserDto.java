package ru.mirea.archive.backend.dto;

import java.time.LocalDateTime;

public record ArchiveUserDto(
        Long id,
        String fullName,
        String email,
        String phone,
        String department,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
