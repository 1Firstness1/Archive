package ru.mirea.archive.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateNoteRequest(
        @NotBlank(message = "Текст заметки не может быть пустым")
        @Size(max = 4000, message = "Текст заметки не должен превышать 4000 символов")
        String content,

        boolean pinned
) {
}
