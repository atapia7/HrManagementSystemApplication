package com.upc.hrsystem.domain.enums;

/**
 * Estado de una oferta de empleo enviada a un candidato.
 */
public enum OfferStatus {
    /**
     * Oferta en preparación
     */
    DRAFT("Borrador"),
    
    /**
     * Oferta enviada, pendiente de respuesta
     */
    PENDING("Pendiente"),
    
    /**
     * Candidato aceptó la oferta
     */
    ACCEPTED("Aceptada"),
    
    /**
     * Candidato rechazó la oferta
     */
    REJECTED("Rechazada"),
    
    /**
     * En proceso de negociación
     */
    NEGOTIATING("En Negociación"),
    
    /**
     * Oferta expirada sin respuesta
     */
    EXPIRED("Expirada"),
    
    /**
     * Oferta retirada por la empresa
     */
    WITHDRAWN("Retirada");
    
    private final String displayName;
    
    OfferStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
