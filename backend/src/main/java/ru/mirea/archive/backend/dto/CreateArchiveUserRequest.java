package ru.mirea.archive.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateArchiveUserRequest(
        @NotBlank(message = "ФИО заявителя обязательно")
        @Size(min = 2, max = 200, message = "ФИО должно содержать от 2 до 200 символов")
        String fullName,

        @NotBlank(message = "Email обязателен")
        @Email(message = "Некорректный формат email")
        @Size(max = 150, message = "Email не должен превышать 150 символов")
        String email,

        @Size(max = 30, message = "Телефон не должен превышать 30 символов")
        String phone,

        @Size(max = 150, message = "Отдел не должен превышать 150 символов")
        String department,

        Boolean active
) {
    public CreateArchiveUserRequest {
        if (active == null) {
            active = true;
        }
    }
}
