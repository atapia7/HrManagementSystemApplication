package com.upc.hrsystem.domain.enums;

/**
 * Roles del sistema.
 * Un usuario puede tener múltiples roles simultáneamente.
 */
public enum Role {
    ADMIN("Administrador"),
    
    RECRUITER("Reclutador"),
    
    APPLICANT("Aplicante"),
    
    HIRING_MANAGER("Gerente de Contratación"),
    
    INTERVIEWER("Entrevistador"),
    
    TEAM_MEMBER("Miembro de Equipo");
    
    private final String displayName;
    
    Role(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
