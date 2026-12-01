package ru.mirea.archive.backend.dto;

import ru.mirea.archive.backend.domain.Role;

import java.time.LocalDateTime;

public record AdminUserDto(
        Long id,
        String username,
        String fullName,
        String email,
        Role role,
        boolean active,
        boolean mustChangePassword,
        int failedLoginAttempts,
        LocalDateTime lockedUntil,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
