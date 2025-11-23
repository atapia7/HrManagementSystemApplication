package com.upc.hrsystem.infrastructure.config;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@Data
// Esta anotación es CLAVE: Oculta los campos nulos (como 'data' en un error)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private final boolean success;
    private final int code;
    private final String message;
    private final T data;
    private final Object errorDetails;

    private ApiResponse(boolean success, HttpStatus status, String message, T data, Object errorDetails) {
        this.success = success;
        this.code = status.value();
        this.message = message;
        this.data = data;
        this.errorDetails = errorDetails;
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(T data) {
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK, "Success", data, null)
        );
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(String message) {
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK, message, null, null)
        );
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(T data,String message) {
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK, message, data, null)
        );
    }

    // ÉXITO (201 Created)x
    public static <T> ResponseEntity<ApiResponse<T>> created(T data, String message) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(true, HttpStatus.CREATED, message, data, null)
        );
    }

    // ÉXITO (204 No Content - para Delete/Update)
    public static <T> ResponseEntity<ApiResponse<T>> noContent() {
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(
                new ApiResponse<>(true, HttpStatus.NO_CONTENT, "Operation successful", null, null)
        );
    }

    // ERROR Genérico
    public static <T> ResponseEntity<ApiResponse<T>> error(HttpStatus status, String message, Object details) {
        return ResponseEntity.status(status).body(
                new ApiResponse<>(false, status, message, null, details)
        );
    }

    // ERROR 404 Not Found
    public static <T> ResponseEntity<ApiResponse<T>> notFound(String message) {
        return error(HttpStatus.NOT_FOUND, message, null);
    }

    // ERROR 400 Bad Request
    public static <T> ResponseEntity<ApiResponse<T>> badRequest(String message) {
        return error(HttpStatus.BAD_REQUEST, message, null);
    }

    // ERROR 400 Bad Request (con detalles de validación)
    public static <T> ResponseEntity<ApiResponse<T>> validationError(Object details) {
        return error(HttpStatus.BAD_REQUEST, "Validation failed", details);
    }
}