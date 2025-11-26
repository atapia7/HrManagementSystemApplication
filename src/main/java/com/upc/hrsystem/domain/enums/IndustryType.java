package com.upc.hrsystem.domain.enums;

/**
 * Tipo de industria o sector empresarial.
 */
public enum IndustryType {
    INFORMATION_TECHNOLOGY("Tecnología de la Información"),
    FINANCE("Finanzas y Banca"),
    HEALTHCARE("Salud"),
    EDUCATION("Educación"),
    RETAIL("Comercio Minorista"),
    MANUFACTURING("Manufactura"),
    CONSTRUCTION("Construcción"),
    TELECOMMUNICATIONS("Telecomunicaciones"),
    HOSPITALITY("Hospitalidad y Turismo"),
    TRANSPORTATION("Transporte y Logística"),
    REAL_ESTATE("Bienes Raíces"),
    ENERGY("Energía"),
    AGRICULTURE("Agricultura"),
    ENTERTAINMENT("Entretenimiento y Medios"),
    CONSULTING("Consultoría"),
    GOVERNMENT("Gobierno y Sector Público"),
    NON_PROFIT("Organización Sin Fines de Lucro"),
    LEGAL("Legal"),
    MARKETING("Marketing y Publicidad"),
    PHARMACEUTICALS("Farmacéutica"),
    AUTOMOTIVE("Automotriz"),
    AEROSPACE("Aeroespacial"),
    BIOTECHNOLOGY("Biotecnología"),
    INSURANCE("Seguros"),
    OTHER("Otro");
    
    private final String displayName;
    
    IndustryType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
