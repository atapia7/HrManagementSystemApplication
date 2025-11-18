package com.upc.hrsystem.domain.enums;

public enum UserActionType {
    CREATED_VACANCY("Creó Vacante"),
    UPDATED_VACANCY("Actualizó Vacante"),
    DELETED_VACANCY("Eliminó Vacante"),
    CREATED_USER("Creó Usuario"),
    UPDATED_USER("Actualizó Usuario"),
    DELETED_USER("Eliminó Usuario"),
    STATUS_CHANGED("Cambió Estado"),
    EVALUATION_CREATED("Creó Evaluación"),
    INTERVIEW_SCHEDULED("Programó Entrevista"),
    PROFILE_UPDATED("Actualizó Perfil"),
    APPLICATION_SUBMITTED("Envió Aplicación");

    private final String description;

    UserActionType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
