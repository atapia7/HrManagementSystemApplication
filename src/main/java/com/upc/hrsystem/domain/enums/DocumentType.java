package com.upc.hrsystem.domain.enums;

/**
 * Tipo de documento adjunto en una aplicación.
 */
public enum DocumentType {
    /**
     * Currículum Vitae  
     */
    CV("CV / Currículum"),
    
    /**
     * Carta de presentación
     */
    COVER_LETTER("Carta de Presentación"),
    
    /**
     * Portafolio de trabajos
     */
    PORTFOLIO("Portafolio"),
    
    /**
     * Certificado académico o profesional
     */
    CERTIFICATE("Certificado"),
    
    /**
     * Diploma o título
     */
    DIPLOMA("Diploma"),
    
    /**
     * Carta de recomendación
     */
    RECOMMENDATION_LETTER("Carta de Recomendación"),
    
    /**
     * Documento de identidad
     */
    IDENTIFICATION("Identificación"),
    
    /**
     * Comprobante de domicilio
     */
    PROOF_OF_ADDRESS("Comprobante de Domicilio"),
    
    /**
     * Prueba técnica completada
     */
    TECHNICAL_TEST("Prueba Técnica"),
    
    /**
     * Otro tipo de documento
     */
    OTHER("Otro");
    
    private final String displayName;
    
    DocumentType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
