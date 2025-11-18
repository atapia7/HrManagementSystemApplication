package com.upc.hrsystem.domain.enums;

public enum EvaluationType {
    INITIAL("Evaluación Inicial"),
    TECHNICAL("Evaluación Técnica"),
    BEHAVIORAL("Evaluación Conductual"),
    FINAL("Evaluación Final"),
    REFERENCE("Verificación de Referencias");

    private final String name;

    EvaluationType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}