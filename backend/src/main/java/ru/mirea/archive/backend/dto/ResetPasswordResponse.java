package ru.mirea.archive.backend.dto;

public record ResetPasswordResponse(
        String username,
        String temporaryPassword,
        String message
) {
}
