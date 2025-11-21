package com.upc.hrsystem.domain.enums;

/**
 * Estado de una entrevista programada.
 */
public enum InterviewStatus {
    /**
     * Entrevista programada, pendiente
     */
    SCHEDULED("Programada"),
    
    /**
     * Entrevista completada
     */
    COMPLETED("Completada"),
    
    /**
     * Entrevista cancelada
     */
    CANCELLED("Cancelada"),
    
    /**
     * Candidato no se presentó
     */
    NO_SHOW("No Asistió"),
    
    /**
     * Entrevista reprogramada
     */
    RESCHEDULED("Reprogramada");
    
    private final String displayName;
    
    InterviewStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
