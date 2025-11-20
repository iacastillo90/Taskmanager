package com.ivan.taskmanager.dto.response;

import java.time.LocalDateTime;

/**
 * DTO para respuesta de tareas.
 * 
 * Es un Java Record para inmutabilidad y concisión.
 * Contiene toda la información de una tarea para enviar al cliente.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public record TaskResponse(
        Long id,
        String title,
        String description,
        Boolean completed,
        LocalDateTime dueDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
