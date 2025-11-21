package com.upc.hrsystem.domain.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no se encuentra en el sistema.
 * Representa un error HTTP 404 - Not Found.
 */
public class ResourceNotFoundException extends RuntimeException {
    
    private final String resourceType;
    private final Object resourceId;

    public ResourceNotFoundException(String resourceType, Object resourceId) {
        super(String.format("%s with id %s not found", resourceType, resourceId));
        this.resourceType = resourceType;
        this.resourceId = resourceId;
    }

    public ResourceNotFoundException(String resourceType, Object resourceId, String additionalMessage) {
        super(String.format("%s with id %s not found. %s", resourceType, resourceId, additionalMessage));
        this.resourceType = resourceType;
        this.resourceId = resourceId;
    }

    public ResourceNotFoundException(String message) {
        super(message);
        this.resourceType = "Resource";
        this.resourceId = null;
    }

    public String getResourceType() {
        return resourceType;
    }

    public Object getResourceId() {
        return resourceId;
    }
}
