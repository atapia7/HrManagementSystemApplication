package com.upc.hrsystem.domain.enums;

public enum Gender {
    MALE("Masculino"),
    FEMALE("Femenino"),
    OTHER("Otro"),
    PREFER_NOT_TO_SAY("Prefiero no decir");

    private final String definition;

    Gender(String definition) {
        this.definition = definition;
    }

    public String getDefinition() {
        return definition;
    }
}
