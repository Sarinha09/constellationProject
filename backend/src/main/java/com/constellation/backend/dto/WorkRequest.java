package com.constellation.backend.dto;

import com.constellation.backend.model.PersonalStatus;
import com.constellation.backend.model.WorkStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record WorkRequest(

    @NotNull(message = "Usuário é obrigatório")
    Long userId,
    @NotNull(message = "Tipo da obra obrigatório")
    Long typeWorkId,
    @NotBlank(message = "Titulo Obrigatório")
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
    LocalDate finishedAt

) 
{
    
}
