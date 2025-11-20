package com.ivan.taskmanager.dto.response;

import java.time.LocalDateTime;

/**
 * DTO para respuestas de error.
 * 
 * Es un Java Record para inmutabilidad y concisión.
 * Devuelto por GlobalExceptionHandler en caso de errores.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public record ErrorResponse(
        int status,
        String message,
        String error,
        LocalDateTime timestamp,
        String path
) {
}
