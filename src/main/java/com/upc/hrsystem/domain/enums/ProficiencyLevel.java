package com.upc.hrsystem.domain.enums;

/**
 * Nivel de competencia en una habilidad específica.
 */
public enum ProficiencyLevel {
    /**
     * Principiante - Menos de 1 año de experiencia
     */
    BEGINNER("Principiante", 0, 1),
    
    /**
     * Intermedio - 1 a 3 años de experiencia
     */
    INTERMEDIATE("Intermedio", 1, 3),
    
    /**
     * Avanzado - 3 a 5 años de experiencia
     */
    ADVANCED("Avanzado", 3, 5),
    
    /**
     * Experto - Más de 5 años de experiencia
     */
    EXPERT("Experto", 5, 20);
    
    private final String displayName;
    private final int minYears;
    private final int maxYears;
    
    ProficiencyLevel(String displayName, int minYears, int maxYears) {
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
}
