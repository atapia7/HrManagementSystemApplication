package com.upc.hrsystem.domain.enums;

/**
 * Nivel de experiencia requerido o que posee un candidato.
 */
public enum ExperienceLevel {
    /**
     * Nivel inicial - Sin experiencia o menos de 2 años
     */
    ENTRY_LEVEL("Nivel Inicial", 0, 2),
    
    /**
     * Nivel medio - 2 a 5 años de experiencia
     */
    MID_LEVEL("Nivel Medio", 2, 5),
    
    /**
     * Nivel senior - 5 a 10 años de experiencia
     */
    SENIOR("Senior", 5, 10),
    
    /**
     * Líder/Arquitecto - Más de 10 años con experiencia en liderazgo
     */
    LEAD("Líder/Arquitecto", 10, 20),
    
    /**
     * Ejecutivo - Nivel C (CTO, CEO, etc.)
     */
    EXECUTIVE("Ejecutivo", 15, 50);
    
    private final String displayName;
    private final int minYears;
    private final int maxYears;
    
    ExperienceLevel(String displayName, int minYears, int maxYears) {
        this.displayName = displayName;
        this.minYears = minYears;
        this.maxYears = maxYears;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public int getMinYears() {
        return minYears;
    }
    
    public int getMaxYears() {
        return maxYears;
    }
    
    public boolean matches(int years) {
        return years >= minYears && years <= maxYears;
    }
}
