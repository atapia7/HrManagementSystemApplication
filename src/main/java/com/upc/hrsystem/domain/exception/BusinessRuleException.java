package com.upc.hrsystem.domain.exception;

/**
 * Excepción lanzada cuando se viola una regla de negocio.
 * Representa un error HTTP 422 - Unprocessable Entity.
 * 
 * Ejemplos:
 * - Intentar aplicar a una oferta que ya ha expirado
 * - Intentar eliminar una empresa que tiene ofertas activas
 * - Intentar duplicar una aplicación a la misma oferta
 */
public class BusinessRuleException extends RuntimeException {
    
    private final String ruleViolated;

    public BusinessRuleException(String message) {
        super(message);
        this.ruleViolated = "UNKNOWN_RULE";
    }

    public BusinessRuleException(String ruleViolated, String message) {
        super(message);
        this.ruleViolated = ruleViolated;
    }

    public String getRuleViolated() {
        return ruleViolated;
    }
}
