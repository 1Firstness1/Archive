package ru.mirea.archive.backend.dto;

import java.util.List;
import java.util.UUID;

public record BulkOperationResult(
        int totalRequested,
        int successCount,
        int failureCount,
        List<UUID> successUuids,
        List<Failure> failures
) {
    public BulkOperationResult {
        successUuids = successUuids != null ? List.copyOf(successUuids) : List.of();
        failures = failures != null ? List.copyOf(failures) : List.of();
    }

    public record Failure(
            UUID uuid,
            String reason
    ) {
    }
}
