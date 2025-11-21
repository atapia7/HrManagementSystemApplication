package com.upc.hrsystem.domain.enums;

/**
 * Nivel educativo alcanzado o requerido.
 */
public enum EducationLevel {
    /**
     * Educación secundaria completa
     */
    HIGH_SCHOOL("Secundaria"),
    
    /**
     * Técnico o Associate degree (2 años)
     */
    ASSOCIATE("Técnico Superior"),
    
    /**
     * Licenciatura o Bachelor's degree (4-5 años)
     */
    BACHELOR("Licenciatura"),
    
    /**
     * Maestría o Master's degree
     */
    MASTER("Maestría"),
    
    /**
     * Doctorado o PhD
     */
    PHD("Doctorado"),
    
    /**
     * Certificación profesional
     */
    CERTIFICATION("Certificación Profesional");
    
    private final String displayName;
    
    EducationLevel(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
