package com.constellation.backend.dto;

import jakarta.validation.constraints.Size;

public record UserProfileRequest(
    @Size(max = 100, message = "Nome de exibição deve ter no máximo 100 caracteres")
    String displayName,

    @Size(max = 150, message = "Modificador deve ter no máximo 150 caracteres")
    String modifier,

    String bio,

    @Size(max = 500, message = "URL do avatar muito longa")
    String avatarUrl,

    @Size(max = 500, message = "URL do banner muito longa")
    String bannerUrl,

    @Size(max = 20, message = "Cor do tema inválida")
    String themeColor,

    Boolean isLibraryPrivate
) {
}