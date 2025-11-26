package com.upc.hrsystem.domain.exception;

/**
 * Excepción lanzada cuando un usuario autenticado no tiene permisos para realizar una acción.
 * Representa un error HTTP 403 - Forbidden.
 * 
 * Ejemplos:
 * - Un APPLICANT intentando eliminar una oferta de trabajo
 * - Un usuario intentando modificar datos de otro usuario
 */
public class ForbiddenException extends RuntimeException {
    
    private final String action;
    private final String resource;

    public ForbiddenException(String message) {
        super(message);
        this.action = null;
        this.resource = null;
    }

    public ForbiddenException(String action, String resource) {
        super(String.format("You don't have permission to %s on %s", action, resource));
        this.action = action;
        this.resource = resource;
    }

    public String getAction() {
        return action;
    }

    public String getResource() {
        return resource;
    }
}
