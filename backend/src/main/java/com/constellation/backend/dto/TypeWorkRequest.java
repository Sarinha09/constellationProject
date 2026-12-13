package com.constellation.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record TypeWorkRequest(
    @NotBlank(message = "Nome do tipo é obrigatório")
    String name
) {
}