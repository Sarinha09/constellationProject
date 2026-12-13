package com.constellation.backend.dto;

import com.constellation.backend.model.TypeWork;

public record TypeWorkResponse(
    Long id,
    String name
) {
    public static TypeWorkResponse from(TypeWork typeWork) {
        return new TypeWorkResponse(
            typeWork.getId(),
            typeWork.getName()
        );
    }
}