package ru.mirea.archive.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ru.mirea.archive.backend.domain.Priority;
import ru.mirea.archive.backend.domain.RequestStatus;

import java.util.Set;

public record UpdateDocumentRequest(
        @NotNull(message = "Версия записи обязательна для оптимистичной блокировки")
        Long version,

        @NotNull(message = "ID заявителя обязателен")
        Long userId,

        String requestNumber,

        @NotBlank(message = "Название документа обязательно")
        @Size(min = 2, max = 300, message = "Название документа должно быть от 2 до 300 символов")
        String documentTitle,

        @Size(max = 4000, message = "Описание не должно превышать 4000 символов")
        String description,

        @NotBlank(message = "Категория обязательна")
        @Size(min = 2, max = 100, message = "Категория должна быть от 2 до 100 символов")
        String category,

        @NotNull(message = "Статус обязателен")
        RequestStatus status,

        @NotNull(message = "Приоритет обязателен")
        Priority priority,

        @Min(value = 1, message = "Количество страниц должно быть не менее 1")
        @Max(value = 50000, message = "Количество страниц не должно превышать 50000")
        Integer pageCount,

        boolean confidential,

        boolean archived,

        Set<String> tags
) {
    public UpdateDocumentRequest {
        if (pageCount == null) {
            pageCount = 1;
        }
    }
}
