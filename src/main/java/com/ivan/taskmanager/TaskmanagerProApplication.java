package com.ivan.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación TaskManager Pro.
 * 
 * Punto de entrada de la aplicación Spring Boot.
 * 
 * Características habilitadas:
 * - Spring Data JPA (acceso a BD)
 * - Spring Security (autenticación y autorización)
 * - Spring MVC (REST controllers)
 * - Bean Validation (validación de datos)
 * - Manejo global de excepciones
 * - CORS configurado
 * - JWT stateless authentication
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@SpringBootApplication
public class TaskmanagerProApplication {
    
    /**
     * Punto de entrada de la aplicación.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(TaskmanagerProApplication.class, args);
    }
}
