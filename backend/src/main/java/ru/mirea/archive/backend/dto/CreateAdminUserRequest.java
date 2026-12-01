package ru.mirea.archive.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import ru.mirea.archive.backend.domain.Role;

public record CreateAdminUserRequest(
        @NotBlank(message = "Логин обязателен")
        @Size(min = 3, max = 50, message = "Логин должен содержать от 3 до 50 символов")
        @Pattern(regexp = "^[a-zA-Z0-9_.-]+$", message = "Логин может содержать только латинские буквы, цифры, дефис и подчеркивание")
        String username,

        @NotBlank(message = "ФИО обязательно")
        @Size(min = 2, max = 200, message = "ФИО должно содержать от 2 до 200 символов")
        String fullName,

        @Email(message = "Некорректный формат email")
        @Size(max = 150, message = "Email не должен превышать 150 символов")
        String email,

        @NotNull(message = "Роль обязательна")
        Role role
) {
    public CreateAdminUserRequest {
        if (role == null) {
            role = Role.VIEWER;
        }
    }
}
