package com.upc.hrsystem.domain.enums;

/**
 * Categoría de una habilidad o skill.
 */
public enum SkillCategory {
    /**
     * Habilidades técnicas: programación, herramientas, tecnologías
     */
    TECHNICAL("Técnica"),
    
    /**
     * Habilidades blandas: comunicación, liderazgo, trabajo en equipo
     */
    SOFT_SKILL("Habilidad Blanda"),
    
    /**
     * Idiomas
     */
    LANGUAGE("Idioma"),
    
    /**
     * Certificaciones profesionales
     */
    CERTIFICATION("Certificación"),
    
    /**
     * Conocimiento de dominio o industria específica
     */
    DOMAIN_KNOWLEDGE("Conocimiento de Dominio");
    
    private final String displayName;
    
    SkillCategory(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
