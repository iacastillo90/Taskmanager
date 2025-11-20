package com.ivan.taskmanager.exception;

/**
 * Excepción lanzada cuando un recurso solicitado no existe.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public class ResourceNotFoundException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
