package com.upc.hrsystem.domain.enums;

public enum AdvertisementAppUserStatus {
    PRE_SELECTION("Pre-selección", "PRE_SELECTION"),
    INTERVIEW("Entrevista", "INTERVIEW"),
    EVALUATION("Evaluación", "EVALUATION"),
    FINALIST("Finalista", "FINALIST"),
    HIRED("Contratado", "HIRED"),
    DISCARDED("Descartado", "DISCARDED");

    private final String definition;
    private final String code;

    AdvertisementAppUserStatus(String definition, String code) {
        this.definition = definition;
        this.code = code;
    }

    public String getDefinition() {
        return definition;
    }

    public String getCode() {
        return code;
    }
}
