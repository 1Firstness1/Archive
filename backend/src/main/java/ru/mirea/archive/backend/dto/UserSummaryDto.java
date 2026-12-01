package ru.mirea.archive.backend.dto;

import ru.mirea.archive.backend.domain.Role;

public record UserSummaryDto(
        Long id,
        String username,
        String fullName,
        String email,
        Role role,
        boolean mustChangePassword
) {
}
