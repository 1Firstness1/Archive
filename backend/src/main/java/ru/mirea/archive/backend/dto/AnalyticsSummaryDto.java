package ru.mirea.archive.backend.dto;

import java.util.Map;

public record AnalyticsSummaryDto(
        long totalCount,
        long activeCount,
        long archivedCount,
        long confidentialCount,
        long nonConfidentialCount,
        double averagePageCount,
        Map<String, Long> byStatus,
        Map<String, Long> byCategory,
        Map<String, Long> byUser,
        Map<String, Long> byCalculatedMetric
) {
}
