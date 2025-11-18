package com.upc.hrsystem.domain.enums;

public enum NotificationType {
    STATUS_CHANGE("Cambio de Estado"),
    INTERVIEW_SCHEDULED("Entrevista Programada"),
    INTERVIEW_CANCELLED("Entrevista Cancelada"),
    APPLICATION_RECEIVED("Aplicación Recibida"),
    APPLICATION_REJECTED("Aplicación Rechazada"),
    APPLICATION_ACCEPTED("Aplicación Aceptada"),
    PROFILE_UPDATE("Actualización de Perfil"),
    SYSTEM_NOTIFICATION("Notificación del Sistema");

    private final String description;

    NotificationType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
