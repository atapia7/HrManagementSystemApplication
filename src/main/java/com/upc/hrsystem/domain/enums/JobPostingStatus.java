package com.upc.hrsystem.domain.enums;

/**
 * Estado de una oferta de trabajo en el sistema.
 */
public enum JobPostingStatus {
    /**
     * Oferta en borrador, no visible para candidatos
     */
    DRAFT("Borrador"),
    
    /**
     * Oferta publicada y activa
     */
    PUBLISHED("Publicada"),
    
    /**
     * Oferta temporalmente pausada
     */
    ON_HOLD("En Espera"),
    
    /**
     * Oferta cerrada exitosamente (posición cubierta)
     */
    CLOSED("Cerrada"),
    
    /**
     * Oferta cancelada
     */
    CANCELLED("Cancelada");
    
    private final String displayName;
    
    JobPostingStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
