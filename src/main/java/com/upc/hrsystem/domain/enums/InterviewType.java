package com.upc.hrsystem.domain.enums;

public enum InterviewType {
    PRESENTIAL("Presencial"),
    VIRTUAL("Virtual"),
    PHONE("Telefónica"),
    VIDEO_CALL("Videollamada");

    private final String name;

    InterviewType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
