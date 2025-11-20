package com.ivan.taskmanager.exception;

/**
 * Excepción lanzada cuando los datos de solicitud son inválidos o incompletos.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public class BadRequestException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public BadRequestException(String message) {
        super(message);
    }
    
    public BadRequestException(String message, Throwable cause) {
        super(message, cause);
    }
}
