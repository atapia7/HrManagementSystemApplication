package com.upc.hrsystem.web.exception;

import com.upc.hrsystem.domain.exception.*;
import com.upc.hrsystem.web.response.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice(basePackages = "com.upc.hrsystem.infrastructure.web")
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleResourceNotFoundException(
            ResourceNotFoundException ex, WebRequest request) {
        
        logger.warn("Resource not found: {}", ex.getMessage());
        return ApiResponse.notFound(ex.getMessage());
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationException(
            ValidationException ex, WebRequest request) {
        
        logger.warn("Validation error: {}", ex.getMessage());
        
        if (!ex.getErrors().isEmpty()) {
            List<String> errorMessages = ex.getErrors().entrySet().stream()
                    .map(entry -> entry.getKey() + ": " + entry.getValue())
                    .collect(Collectors.toList());
            return ApiResponse.validationError(errorMessages);
        }
        
        return ApiResponse.badRequest(ex.getMessage());
    }

    /**
     * Maneja BusinessRuleException (422 Unprocessable Entity)
     * Se lanza cuando se viola una regla de negocio.
     */
    @ExceptionHandler(BusinessRuleException.class)
    public ResponseEntity<ApiResponse<Object>> handleBusinessRuleException(
            BusinessRuleException ex, WebRequest request) {
        
        logger.warn("Business rule violation: {} - {}", ex.getRuleViolated(), ex.getMessage());
        
        Map<String, Object> errorDetails = new HashMap<>();
        errorDetails.put("ruleViolated", ex.getRuleViolated());
        errorDetails.put("message", ex.getMessage());
        
        return ApiResponse.error(HttpStatus.UNPROCESSABLE_ENTITY, 
                "Business rule violation", errorDetails);
    }

    /**
     * Maneja UnauthorizedException (401 Unauthorized)
     * Se lanza cuando se requiere autenticación.
     */
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Object>> handleUnauthorizedException(
            UnauthorizedException ex, WebRequest request) {
        
        logger.warn("Unauthorized access attempt: {}", ex.getMessage());
        return ApiResponse.error(HttpStatus.UNAUTHORIZED, 
                "Authentication required", ex.getMessage());
    }

    /**
     * Maneja ForbiddenException (403 Forbidden)
     * Se lanza cuando el usuario no tiene permisos.
     */
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<Object>> handleForbiddenException(
            ForbiddenException ex, WebRequest request) {
        
        logger.warn("Forbidden access: {}", ex.getMessage());
        return ApiResponse.error(HttpStatus.FORBIDDEN, 
                "Access denied", ex.getMessage());
    }

    // ============ EXCEPCIONES DE SPRING FRAMEWORK ============

    /**
     * Maneja errores de validación de @Valid (400 Bad Request)
     * Se activa cuando un DTO con @Valid falla las validaciones.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex) {

        logger.warn("Validation failed: {}", ex.getBindingResult().toString());

        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        return ApiResponse.validationError(errors);
    }

    /**
     * Maneja IllegalArgumentException (400 Bad Request)
     * Usado para validaciones básicas de negocio.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgumentException(
            IllegalArgumentException ex) {

        logger.warn("Invalid argument: {}", ex.getMessage());
        return ApiResponse.badRequest(ex.getMessage());
    }

    /**
     * Maneja IllegalStateException (409 Conflict)
     * Usado cuando el estado del recurso no permite la operación.
     */
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalStateException(
            IllegalStateException ex) {

        logger.warn("Illegal state: {}", ex.getMessage());
        return ApiResponse.error(HttpStatus.CONFLICT, 
                "Operation not allowed in current state", ex.getMessage());
    }

    /**
     * Maneja DataIntegrityViolationException (409 Conflict)
     * Se lanza cuando hay violación de constraints de BD (unique, foreign key, etc.)
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolation(
            DataIntegrityViolationException ex) {

        logger.error("Data integrity violation: {}", ex.getMessage());
        
        String userMessage = "Database constraint violation. The operation violates data integrity rules.";
        
        // Intentar extraer mensaje más específico
        if (ex.getMessage().contains("Duplicate entry")) {
            userMessage = "A record with this value already exists.";
        } else if (ex.getMessage().contains("foreign key constraint")) {
            userMessage = "Cannot perform operation due to related records.";
        }

        return ApiResponse.error(HttpStatus.CONFLICT, userMessage, ex.getMostSpecificCause().getMessage());
    }

    /**
     * Maneja AuthenticationException de Spring Security (401 Unauthorized)
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Object>> handleAuthenticationException(
            AuthenticationException ex) {

        logger.warn("Authentication failed: {}", ex.getMessage());
        return ApiResponse.error(HttpStatus.UNAUTHORIZED, 
                "Authentication failed", ex.getMessage());
    }

    /**
     * Maneja AccessDeniedException de Spring Security (403 Forbidden)
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException(
            AccessDeniedException ex) {

        logger.warn("Access denied: {}", ex.getMessage());
        return ApiResponse.error(HttpStatus.FORBIDDEN, 
                "Access denied", "You don't have permission to access this resource");
    }

    /**
     * Maneja errores de tipos de parámetros incorrectos (400 Bad Request)
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodArgumentTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        logger.warn("Type mismatch for parameter '{}': {}", ex.getName(), ex.getMessage());
        
        String message = String.format("Invalid value for parameter '%s'. Expected type: %s", 
                ex.getName(), 
                ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown");
        
        return ApiResponse.badRequest(message);
    }

    /**
     * Maneja parámetros requeridos faltantes (400 Bad Request)
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Object>> handleMissingServletRequestParameter(
            MissingServletRequestParameterException ex) {

        logger.warn("Missing required parameter: {}", ex.getParameterName());
        
        String message = String.format("Missing required parameter: '%s' of type %s", 
                ex.getParameterName(), ex.getParameterType());
        
        return ApiResponse.badRequest(message);
    }

    /**
     * Maneja errores de parsing de JSON (400 Bad Request)
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex) {

        logger.warn("Malformed JSON request: {}", ex.getMessage());
        return ApiResponse.badRequest("Malformed JSON request. Please check your request body.");
    }

    /**
     * Maneja métodos HTTP no soportados (405 Method Not Allowed)
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<Object>> handleMethodNotSupported(
            HttpRequestMethodNotSupportedException ex) {

        logger.warn("Method not supported: {}", ex.getMethod());
        
        String message = String.format("HTTP method '%s' is not supported for this endpoint. Supported methods: %s",
                ex.getMethod(),
                ex.getSupportedHttpMethods());
        
        return ApiResponse.error(HttpStatus.METHOD_NOT_ALLOWED, message, null);
    }

    // ============ CATCH-ALL EXCEPTION HANDLER ============

    /**
     * Maneja cualquier otra excepción no controlada (500 Internal Server Error)
     * Este es el último recurso para errores inesperados.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(
            Exception ex, WebRequest request) {

        logger.error("Unexpected error occurred", ex);
        
        String userMessage = "An unexpected error occurred. Please try again later.";
        String devMessage = ex.getMessage();
        
        return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, userMessage, devMessage);
    }
}
