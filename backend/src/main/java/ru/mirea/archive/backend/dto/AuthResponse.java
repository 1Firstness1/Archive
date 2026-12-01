package ru.mirea.archive.backend.dto;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        String tokenType,
        long expiresInMs,
        UserSummaryDto user
) {
    public AuthResponse {
        if (tokenType == null || tokenType.isBlank()) {
            tokenType = "Bearer";
        }
    }

    public AuthResponse(String accessToken, String refreshToken, long expiresInMs, UserSummaryDto user) {
        this(accessToken, refreshToken, "Bearer", expiresInMs, user);
    }
}
