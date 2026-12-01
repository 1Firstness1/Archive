package ru.mirea.archive.backend.dto;

import java.util.List;

public record CsvApplyResponse(
        int totalProcessed,
        int createdCount,
        int updatedCount,
        int skippedCount,
        int errorCount,
        List<String> errors
) {
    public CsvApplyResponse {
        errors = errors != null ? List.copyOf(errors) : List.of();
    }
}
