package com.upc.hrsystem.domain.enums;

/**
 * Recomendación de un evaluador sobre un candidato.
 */
public enum EvaluationRecommendation {
    /**
     * Recomendar fuertemente para contratación
     */
    STRONGLY_HIRE("Contratar Fuertemente"),
    
    /**
     * Recomendar para contratación
     */
    HIRE("Contratar"),
    
    /**
     * Tal vez / incierto
     */
    MAYBE("Tal Vez"),
    
    /**
     * No recomendar
     */
    NO_HIRE("No Contratar"),
    
    /**
     * Definitivamente no contratar
     */
    STRONG_NO_HIRE("Definitivamente No Contratar");
    
    private final String displayName;
    
    EvaluationRecommendation(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
