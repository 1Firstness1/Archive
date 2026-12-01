package ru.mirea.archive.backend.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import ru.mirea.archive.backend.domain.RequestStatus;

import java.util.List;
import java.util.UUID;

public record BulkOperationRequest(
        @NotEmpty(message = "Список UUID не может быть пустым")
        List<UUID> uuids,

        @NotNull(message = "Действие обязательно")
        BulkAction action,

        RequestStatus targetStatus,

        String tag
) {
    public enum BulkAction {
        ARCHIVE,
        RESTORE,
        CHANGE_STATUS,
        ADD_TAG,
        REMOVE_TAG
    }
}
