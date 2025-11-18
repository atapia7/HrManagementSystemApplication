package com.upc.hrsystem.domain.enums;

public enum MilitaryStatus {
    COMPLETED("Completado"),
    EXEMPT("Exento"),
    DEFERRED("Diferido"),
    NOT_APPLICABLE("No aplica");

    private final String definition;

    MilitaryStatus(String definition) {
        this.definition = definition;
    }

    public String getDefinition() {
        return definition;
    }
}