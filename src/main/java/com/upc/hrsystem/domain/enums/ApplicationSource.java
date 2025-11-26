package com.upc.hrsystem.domain.enums;

/**
 * Fuente de origen de una aplicación.
 * Indica cómo el candidato encontró y aplicó a la oferta.
 */
public enum ApplicationSource {
    /**
     * Portal de empleo (LinkedIn, Indeed, etc.)
     */
    JOB_BOARD("Portal de Empleo"),
    
    /**
     * Por referencia de un empleado
     */
    REFERRAL("Referido"),
    
    /**
     * Sitio web de la empresa
     */
    COMPANY_WEBSITE("Sitio Web Empresarial"),
    
    /**
     * Redes sociales (LinkedIn, Facebook, Twitter)
     */
    SOCIAL_MEDIA("Redes Sociales"),
    
    /**
     * Aplicación directa / base de datos interna
     */
    DIRECT_APPLICATION("Aplicación Directa"),
    
    /**
     * Agencia de reclutamiento
     */
    RECRUITMENT_AGENCY("Agencia de Reclutamiento"),
    
    /**
     * Universidad / feria de empleo
     */
    CAMPUS_RECRUITMENT("Reclutamiento Universitario"),
    
    /**
     * Otra fuente
     */
    OTHER("Otro");
    
    private final String displayName;
    
    ApplicationSource(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
