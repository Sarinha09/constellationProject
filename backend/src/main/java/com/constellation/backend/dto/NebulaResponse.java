package com.constellation.backend.dto;

import com.constellation.backend.model.Nebula;

import java.time.LocalDateTime;

public record NebulaResponse(
    Long id,
    Long userId,
    String name,
    String description,
    String color,
    String coverUrl,
    Boolean isPrivate,
    Boolean showOnProfile,
    int worksCount,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public static NebulaResponse from(Nebula nebula) {
        return new NebulaResponse(
            nebula.getId(),
            nebula.getUser().getId(),
            nebula.getName(),
            nebula.getDescription(),
            nebula.getColor(),
            nebula.getCoverUrl(),
            nebula.getIsPrivate(),
            nebula.getShowOnProfile(),
            nebula.getWorks().size(),
            nebula.getCreatedAt(),
            nebula.getUpdatedAt()
        );
    }
}