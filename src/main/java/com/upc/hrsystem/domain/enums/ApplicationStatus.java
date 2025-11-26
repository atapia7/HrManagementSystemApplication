package com.upc.hrsystem.domain.enums;

/**
 * Estado de una aplicación en el proceso de reclutamiento.
 * Representa las diferentes etapas por las que pasa un candidato.
 */
public enum ApplicationStatus {
    /**
     * Aplicación recién enviada, pendiente de revisión inicial
     */
    SUBMITTED("Enviada"),
    
    /**
     * En proceso de revisión inicial de CV
     */
    SCREENING("En Revisión"),
    
    /**
     * Pre-seleccionado para siguiente etapa
     */
    SHORTLISTED("Pre-seleccionado"),
    
    /**
     * En proceso de entrevistas
     */
    INTERVIEW("En Entrevista"),
    
    /**
     * Realizando pruebas técnicas o evaluaciones
     */
    ASSESSMENT("En Evaluación"),
    
    /**
     * Oferta de empleo enviada al candidato
     */
    OFFER("Oferta Enviada"),
    
    /**
     * Candidato contratado
     */
    HIRED("Contratado"),
    
    /**
     * Aplicación rechazada
     */
    REJECTED("Rechazado"),
    
    /**
     * Candidato se retiró del proceso
     */
    WITHDRAWN("Retirado");
    
    private final String displayName;
    
    ApplicationStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
