package com.upc.hrsystem.domain.enums;

public enum JobType {
    FULL_TIME("Tiempo Completo"),
    PART_TIME("Medio Tiempo"),
    CONTRACT("Contrato"),
    TEMPORARY("Temporal"),
    INTERNSHIP("Pasantía"),
    REMOTE("Remoto"),
    HYBRID("Híbrido"),
    FREELANCE("Freelance");

    private final String name;

    JobType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
