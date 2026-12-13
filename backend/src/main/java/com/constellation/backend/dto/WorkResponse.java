package com.constellation.backend.dto;

import com.constellation.backend.model.PersonalStatus;
import com.constellation.backend.model.Work;
import com.constellation.backend.model.WorkStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record WorkResponse(
    Long id,
    Long userId,
    Long typeWorkId,
    String typeWorkName,
    String title,
    String description,
    String coverUrl,
    String note,
    Integer currentProgress,
    Integer totalProgress,
    PersonalStatus status,
    WorkStatus workStatus,
    Double rating,
    Boolean favorite,
    Boolean isPrivate,
    LocalDate startedAt,
    LocalDate finishedAt,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public static WorkResponse from(Work work) {
        return new WorkResponse(
            work.getId(),
            work.getUser().getId(),
            work.getTypeWork().getId(),
            work.getTypeWork().getName(),
            work.getTitle(),
            work.getDescription(),
            work.getCoverUrl(),
            work.getNote(),
            work.getCurrentProgress(),
            work.getTotalProgress(),
            work.getStatus(),
            work.getWorkStatus(),
            work.getRating(),
            work.getFavorite(),
            work.getIsPrivate(),
            work.getStartedAt(),
            work.getFinishedAt(),
            work.getCreatedAt(),
            work.getUpdatedAt()
        );
    }
}