package ru.mirea.archive.backend.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Map;

public record CsvApplyRequest(
        @NotNull(message = "Режим импорта обязателен")
        ImportMode mode,

        @NotEmpty(message = "Данные для импорта не должны быть пустыми")
        List<Map<String, String>> rows
) {
    public enum ImportMode {
        CREATE_ONLY,
        UPDATE_EXISTING
    }
}
