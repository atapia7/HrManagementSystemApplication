package com.upc.hrsystem.domain.exception;

import java.util.HashMap;
import java.util.Map;

/**
 * Excepción lanzada cuando falla la validación de datos de entrada.
 * Representa un error HTTP 400 - Bad Request.
 */
public class ValidationException extends RuntimeException {
    
    private final Map<String, String> errors;

    public ValidationException(String message) {
        super(message);
        this.errors = new HashMap<>();
    }

    public ValidationException(String field, String errorMessage) {
        super(String.format("Validation failed for field '%s': %s", field, errorMessage));
        this.errors = new HashMap<>();
        this.errors.put(field, errorMessage);
    }

    public ValidationException(Map<String, String> errors) {
        super("Validation failed for multiple fields");
        this.errors = errors;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void addError(String field, String errorMessage) {
        this.errors.put(field, errorMessage);
    }
}
