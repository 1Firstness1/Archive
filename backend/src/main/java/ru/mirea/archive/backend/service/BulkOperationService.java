package ru.mirea.archive.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mirea.archive.backend.domain.DocumentRequest;
import ru.mirea.archive.backend.dto.BulkOperationRequest;
import ru.mirea.archive.backend.dto.BulkOperationResult;
import ru.mirea.archive.backend.repository.DocumentRequestRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BulkOperationService {

    private final DocumentRequestRepository documentRequestRepository;
    private final AuditService auditService;

    public BulkOperationService(DocumentRequestRepository documentRequestRepository, AuditService auditService) {
        this.documentRequestRepository = documentRequestRepository;
        this.auditService = auditService;
    }

    @Transactional
    public BulkOperationResult execute(BulkOperationRequest request, String currentUsername) {
        List<UUID> successUuids = new ArrayList<>();
        List<BulkOperationResult.Failure> failures = new ArrayList<>();

        for (UUID uuid : request.uuids()) {
            try {
                Optional<DocumentRequest> opt = documentRequestRepository.findByUuid(uuid);
                if (opt.isEmpty()) {
                    failures.add(new BulkOperationResult.Failure(uuid, "Запись не найдена в базе данных"));
                    continue;
                }

                DocumentRequest doc = opt.get();
                switch (request.action()) {
                    case ARCHIVE -> {
                        if (doc.isArchived()) {
                            failures.add(new BulkOperationResult.Failure(uuid, "Запись уже архивирована"));
                            continue;
                        }
                        doc.setArchived(true);
                    }
                    case RESTORE -> {
                        if (!doc.isArchived()) {
                            failures.add(new BulkOperationResult.Failure(uuid, "Запись не является архивной"));
                            continue;
                        }
                        doc.setArchived(false);
                    }
                    case CHANGE_STATUS -> {
                        if (request.targetStatus() == null) {
                            failures.add(new BulkOperationResult.Failure(uuid, "Целевой статус не указан"));
                            continue;
                        }
                        doc.setStatus(request.targetStatus());
                    }
                    case ADD_TAG -> {
                        if (request.tag() == null || request.tag().isBlank()) {
                            failures.add(new BulkOperationResult.Failure(uuid, "Тег для добавления не указан"));
                            continue;
                        }
                        doc.getTags().add(request.tag().trim().toLowerCase());
                    }
                    case REMOVE_TAG -> {
                        if (request.tag() == null || request.tag().isBlank()) {
                            failures.add(new BulkOperationResult.Failure(uuid, "Тег для удаления не указан"));
                            continue;
                        }
                        doc.getTags().remove(request.tag().trim().toLowerCase());
                    }
                }

                documentRequestRepository.save(doc);
                successUuids.add(uuid);

            } catch (Exception e) {
                failures.add(new BulkOperationResult.Failure(uuid, e.getMessage()));
            }
        }

        BulkOperationResult result = new BulkOperationResult(
                request.uuids().size(),
                successUuids.size(),
                failures.size(),
                successUuids,
                failures
        );

        auditService.log(currentUsername, "BULK_OPERATION", "DOCUMENT_REQUEST", null,
                "Массовая операция " + request.action() + ": успешно " + result.successCount() + ", ошибок " + result.failureCount());

        return result;
    }
}
