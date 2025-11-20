package com.ivan.taskmanager.dto.response;

import java.time.LocalDateTime;

/**
 * DTO para respuesta de autenticación.
 * 
 * Es un Java Record para inmutabilidad y concisión.
 * Contiene el token JWT y información del usuario autenticado.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public record AuthResponse(
        String token,
        String username,
        String email,
        String fullName,
        String role,
        LocalDateTime expiresAt
) {
}
