package com.upc.hrsystem.domain.enums;

/**
 * Período de pago del salario.
 */
public enum SalaryPeriod {
    /**
     * Pago por hora
     */
    HOURLY("Por Hora"),
    
    /**
     * Pago diario
     */
    DAILY("Diario"),
    
    /**
     * Pago semanal
     */
    WEEKLY("Semanal"),
    
    /**
     * Pago quincenal
     */
    BIWEEKLY("Quincenal"),
    
    /**
     * Pago mensual
     */
    MONTHLY("Mensual"),
    
    /**
     * Salario anual
     */
    ANNUALLY("Anual");
    
    private final String displayName;
    
    SalaryPeriod(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
