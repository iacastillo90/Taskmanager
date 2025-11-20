package com.ivan.taskmanager.controller;

import com.ivan.taskmanager.dto.request.LoginRequest;
import com.ivan.taskmanager.dto.request.RegisterRequest;
import com.ivan.taskmanager.dto.response.AuthResponse;
import com.ivan.taskmanager.service.AuthService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador de autenticación.
 * 
 * Endpoints:
 * - POST /auth/register - Registrar nuevo usuario
 * - POST /auth/login - Autenticar usuario existente
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
    
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    
    private final AuthService authService;
    
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    
    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * Request: POST /auth/register
     * Body: {
     *   "username": "string (3-50 chars, unique)",
     *   "email": "valid-email (unique)",
     *   "fullName": "string (2-100 chars)",
     *   "password": "string (min 6 chars)"
     * }
     * 
     * Response: 201 CREATED
     * {
     *   "token": "jwt-token",
     *   "username": "string",
     *   "email": "string",
     *   "fullName": "string",
     *   "role": "ROLE_USER",
     *   "expiresAt": "2025-11-21T12:34:56"
     * }
     * 
     * @param registerRequest datos de registro validados
     * @return respuesta con token JWT (201 CREATED)
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        log.info("Registration request received for username: {}", registerRequest.getUsername());
        AuthResponse authResponse = authService.register(registerRequest);
        return new ResponseEntity<>(authResponse, HttpStatus.CREATED);
    }
    
    /**
     * Autentica un usuario existente.
     * 
     * Request: POST /auth/login
     * Body: {
     *   "username": "string",
     *   "password": "string"
     * }
     * 
     * Response: 200 OK
     * {
     *   "token": "jwt-token",
     *   "username": "string",
     *   "email": "string",
     *   "fullName": "string",
     *   "role": "ROLE_USER",
     *   "expiresAt": "2025-11-21T12:34:56"
     * }
     * 
     * @param loginRequest credenciales validadas
     * @return respuesta con token JWT (200 OK)
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        log.info("Login request received for username: {}", loginRequest.getUsername());
        AuthResponse authResponse = authService.login(loginRequest);
        return new ResponseEntity<>(authResponse, HttpStatus.OK);
    }
}
