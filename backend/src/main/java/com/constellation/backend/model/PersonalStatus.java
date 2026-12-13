package com.constellation.backend.model;

public enum PersonalStatus {
    IN_PROGRESS,   // Em andamento (lendo / assistindo)
    CAUGHT_UP,     // Em dia (acompanhando lançamentos)
    COMPLETED,     // Finalizado
    PLAN_TO_START, // Planejo começar
    ON_HOLD,       // Pausado
    DROPPED        // Abandonado
}