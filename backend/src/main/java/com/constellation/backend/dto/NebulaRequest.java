package com.constellation.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record NebulaRequest(
    @NotNull(message = "ID do usuário é obrigatório")
    Long userId,

    @NotBlank(message = "Nome da nebulosa é obrigatório")
    String name,

    String description,
    String color,
    String coverUrl,
    Boolean isPrivate,
    Boolean showOnProfile,
    List<Long> workIds
) {
}