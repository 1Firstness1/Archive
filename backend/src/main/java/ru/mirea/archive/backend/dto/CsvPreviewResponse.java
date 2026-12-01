package ru.mirea.archive.backend.dto;

import java.util.List;
import java.util.Map;

public record CsvPreviewResponse(
        int totalRows,
        int validRows,
        int invalidRows,
        List<Map<String, String>> previewData,
        List<RowError> errors
) {
    public CsvPreviewResponse {
        previewData = previewData != null ? List.copyOf(previewData) : List.of();
        errors = errors != null ? List.copyOf(errors) : List.of();
    }

    public record RowError(
            int rowNumber,
            String field,
            String message
    ) {
    }
}
