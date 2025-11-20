package com.ivan.taskmanager.exception;

/**
 * Excepción lanzada cuando hay un intento de acceso no autorizado.
 * 
 * Ejemplo: Usuario intenta acceder a una tarea que no le pertenece.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
public class UnauthorizedException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public UnauthorizedException(String message) {
        super(message);
    }
    
    public UnauthorizedException(String message, Throwable cause) {
        super(message, cause);
    }
}
