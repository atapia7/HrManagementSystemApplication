package com.upc.hrsystem.domain.enums;

/**
 * Tipo de empleo o contrato.
 */
public enum EmploymentType {
    /**
     * Tiempo completo (40+ horas/semana)
     */
    FULL_TIME("Tiempo Completo"),
    
    /**
     * Medio tiempo (<40 horas/semana)
     */
    PART_TIME("Medio Tiempo"),
    
    /**
     * Contrato por proyecto o tiempo determinado
     */
    CONTRACT("Contrato"),
    
    /**
     * Temporal / estacional
     */
    TEMPORARY("Temporal"),
    
    /**
     * Freelance / independiente
     */
    FREELANCE("Freelance"),
    
    /**
     * Pasantía / internship
     */
    INTERNSHIP("Pasantía"),
    
    /**
     * Voluntariado
     */
    VOLUNTEER("Voluntariado");
    
    private final String displayName;
    
    EmploymentType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
