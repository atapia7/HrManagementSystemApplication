package com.upc.hrsystem.domain.exception;

/**
 * Excepción lanzada cuando un usuario intenta realizar una acción sin autorización.
 * Representa un error HTTP 401 - Unauthorized.
 * 
 * Ejemplos:
 * - Intentar acceder sin estar autenticado
 * - Token JWT inválido o expirado
 */
public class UnauthorizedException extends RuntimeException {
    
    public UnauthorizedException(String message) {
        super(message);
    }

    public UnauthorizedException() {
        super("Authentication is required to access this resource");
    }
}
