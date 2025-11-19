package com.upc.hrsystem.infrastructure.config;

import com.upc.hrsystem.infrastructure.config.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice(basePackages = "com.upc.hrsystem.infrastructure.web")
public class GlobalExceptionHandler {

    /**
     * Manejador para errores de validación de @Valid (Errores 400).
     * Se activa cuando un DTO (como CreateLocationRequest) falla la validación.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        // Obtenemos todos los mensajes de error de la validación
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        return ApiResponse.validationError(errors);
    }

    /**
     * Manejador para errores de lógica de negocio (Errores 400).
     * ¡Este es el que atrapará el error de tu LocationDomainService!
     * (Ej. "Postal code already exists")
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgumentException(
            IllegalArgumentException ex) {

        return ApiResponse.badRequest(ex.getMessage());
    }

    /**
     * Manejador para cualquier otra excepción no controlada (Errores 500).
     * (Ej. NullPointerException, Error de Conexión a BD, etc.)
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(
            Exception ex, WebRequest request) {

        String message = "Ocurrió un error inesperado en el servidor.";
        return ApiResponse.error(HttpStatus.INTERNAL_SERVER_ERROR, message, ex.getMessage());
    }
}
