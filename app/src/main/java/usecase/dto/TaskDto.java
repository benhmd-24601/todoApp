package usecase.dto;

import core.TaskStatus;

import java.time.Instant;
import java.util.Set;

public record TaskDto(
        String id,
        String title,
        String notes,
        TaskStatus status,
        Integer plannedEstimateMinutes,
        Set<String> tags,
        Instant createdAt,
        Instant dueAt,
        Instant completedAt
) {}
