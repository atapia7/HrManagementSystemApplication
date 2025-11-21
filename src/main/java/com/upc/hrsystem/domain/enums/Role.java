package com.upc.hrsystem.domain.enums;

/**
 * Roles del sistema.
 * Un usuario puede tener múltiples roles simultáneamente.
 */
public enum Role {
    /**
     * Administrador del sistema
     */
    ADMIN("Administrador"),
    
    /**
     * Reclutador o HR Manager
     */
    RECRUITER("Reclutador"),
    
    /**
     * Candidato/Aplicante
     */
    APPLICANT("Aplicante"),
    
    /**
     * Hiring Manager (toma decisiones de contratación)
     */
    HIRING_MANAGER("Gerente de Contratación"),
    
    /**
     * Entrevistador
     */
    INTERVIEWER("Entrevistador"),
    
    /**
     * Miembro del equipo (puede ver ofertas del equipo)
     */
    TEAM_MEMBER("Miembro de Equipo");
    
    private final String displayName;
    
    Role(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
