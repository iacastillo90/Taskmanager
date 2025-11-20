package com.ivan.taskmanager.controller;

import com.ivan.taskmanager.dto.request.TaskRequest;
import com.ivan.taskmanager.dto.response.TaskResponse;
import com.ivan.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador de tareas.
 * 
 * Todos los endpoints requieren autenticación JWT (header Authorization: Bearer <token>).
 * 
 * Endpoints:
 * - GET    /api/tasks - Listar todas las tareas del usuario
 * - GET    /api/tasks/{id} - Obtener tarea específica
 * - POST   /api/tasks - Crear nueva tarea
 * - PUT    /api/tasks/{id} - Actualizar tarea
 * - DELETE /api/tasks/{id} - Eliminar tarea
 * - GET    /api/tasks/completed - Listar tareas completadas
 * - GET    /api/tasks/pending - Listar tareas pendientes
 * - PATCH  /api/tasks/{id}/complete - Marcar tarea como completada
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    
    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
    
    private final TaskService taskService;
    
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    /**
     * Obtiene el username del usuario autenticado.
     * 
     * @param authentication objeto de autenticación de Spring Security
     * @return username del usuario autenticado
     */
    private String getAuthenticatedUsername(Authentication authentication) {
        return authentication.getName();
    }
    
    /**
     * Obtiene todas las tareas del usuario autenticado.
     * 
     * Request: GET /api/tasks
     * Header: Authorization: Bearer <jwt-token>
     * 
     * Response: 200 OK
     * [
     *   {
     *     "id": 1,
     *     "title": "string",
     *     "description": "string",
     *     "completed": false,
     *     "dueDate": "2025-12-01T10:00:00",
     *     "createdAt": "2025-11-20T12:00:00",
     *     "updatedAt": "2025-11-20T12:00:00"
     *   }
     * ]
     * 
     * @param authentication usuario autenticado
     * @return lista de tareas (200 OK)
     */
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks(Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.debug("Get all tasks request for user: {}", username);
        
        List<TaskResponse> tasks = taskService.getAllUserTasks(username);
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
    
    /**
     * Obtiene una tarea específica del usuario autenticado.
     * 
     * Request: GET /api/tasks/{id}
     * Header: Authorization: Bearer <jwt-token>
     * 
     * Response: 200 OK
     * {
     *   "id": 1,
     *   "title": "string",
     *   "description": "string",
     *   "completed": false,
     *   "dueDate": "2025-12-01T10:00:00",
     *   "createdAt": "2025-11-20T12:00:00",
     *   "updatedAt": "2025-11-20T12:00:00"
     * }
     * 
     * @param id ID de la tarea
     * @param authentication usuario autenticado
     * @return tarea solicitada (200 OK)
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable Long id,
            Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.debug("Get task request - Task ID: {}, User: {}", id, username);
        
        TaskResponse task = taskService.getTaskById(id, username);
        return new ResponseEntity<>(task, HttpStatus.OK);
    }
    
    /**
     * Crea una nueva tarea para el usuario autenticado.
     * 
     * Request: POST /api/tasks
     * Header: Authorization: Bearer <jwt-token>
     * Body: {
     *   "title": "string (requerido, max 200)",
     *   "description": "string (opcional, max 2000)",
     *   "dueDate": "2025-12-01T10:00:00 (opcional)",
     *   "completed": false (opcional, default false)
     * }
     * 
     * Response: 201 CREATED
     * {
     *   "id": 1,
     *   "title": "string",
     *   "description": "string",
     *   "completed": false,
     *   "dueDate": "2025-12-01T10:00:00",
     *   "createdAt": "2025-11-20T12:00:00",
     *   "updatedAt": "2025-11-20T12:00:00"
     * }
     * 
     * @param taskRequest datos de la tarea validados
     * @param authentication usuario autenticado
     * @return tarea creada (201 CREATED)
     */
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest taskRequest,
            Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.info("Create task request for user: {} - Title: {}", username, taskRequest.getTitle());
        
        TaskResponse createdTask = taskService.createTask(username, taskRequest);
        return new ResponseEntity<>(createdTask, HttpStatus.CREATED);
    }
    
    /**
     * Actualiza una tarea del usuario autenticado.
     * 
     * Request: PUT /api/tasks/{id}
     * Header: Authorization: Bearer <jwt-token>
     * Body: {
     *   "title": "string (requerido)",
     *   "description": "string (opcional)",
     *   "dueDate": "2025-12-01T10:00:00 (opcional)",
     *   "completed": false (opcional)
     * }
     * 
     * Response: 200 OK
     * {
     *   "id": 1,
     *   "title": "string",
     *   "description": "string",
     *   "completed": false,
     *   "dueDate": "2025-12-01T10:00:00",
     *   "createdAt": "2025-11-20T12:00:00",
     *   "updatedAt": "2025-11-20T12:10:00"
     * }
     * 
     * @param id ID de la tarea
     * @param taskRequest nuevos datos de la tarea validados
     * @param authentication usuario autenticado
     * @return tarea actualizada (200 OK)
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest taskRequest,
            Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.info("Update task request - Task ID: {}, User: {}", id, username);
        
        TaskResponse updatedTask = taskService.updateTask(id, username, taskRequest);
        return new ResponseEntity<>(updatedTask, HttpStatus.OK);
    }
    
    /**
     * Elimina una tarea del usuario autenticado.
     * 
     * Request: DELETE /api/tasks/{id}
     * Header: Authorization: Bearer <jwt-token>
     * 
     * Response: 204 NO CONTENT
     * 
     * @param id ID de la tarea
     * @param authentication usuario autenticado
     * @return sin contenido (204 NO CONTENT)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id,
            Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.info("Delete task request - Task ID: {}, User: {}", id, username);
        
        taskService.deleteTask(id, username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    /**
     * Obtiene todas las tareas completadas del usuario autenticado.
     * 
     * Request: GET /api/tasks/completed
     * Header: Authorization: Bearer <jwt-token>
     * 
     * Response: 200 OK
     * [
     *   {
     *     "id": 1,
     *     "title": "string",
     *     "description": "string",
     *     "completed": true,
     *     "dueDate": "2025-12-01T10:00:00",
     *     "createdAt": "2025-11-20T12:00:00",
     *     "updatedAt": "2025-11-20T12:00:00"
     *   }
     * ]
     * 
     * @param authentication usuario autenticado
     * @return lista de tareas completadas (200 OK)
     */
    @GetMapping("/completed")
    public ResponseEntity<List<TaskResponse>> getCompletedTasks(Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.debug("Get completed tasks request for user: {}", username);
        
        List<TaskResponse> tasks = taskService.getCompletedTasks(username);
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
    
    /**
     * Obtiene todas las tareas pendientes del usuario autenticado.
     * 
     * Request: GET /api/tasks/pending
     * Header: Authorization: Bearer <jwt-token>
     * 
     * Response: 200 OK
     * [
     *   {
     *     "id": 1,
     *     "title": "string",
     *     "description": "string",
     *     "completed": false,
     *     "dueDate": "2025-12-01T10:00:00",
     *     "createdAt": "2025-11-20T12:00:00",
     *     "updatedAt": "2025-11-20T12:00:00"
     *   }
     * ]
     * 
     * @param authentication usuario autenticado
     * @return lista de tareas pendientes (200 OK)
     */
    @GetMapping("/pending")
    public ResponseEntity<List<TaskResponse>> getPendingTasks(Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.debug("Get pending tasks request for user: {}", username);
        
        List<TaskResponse> tasks = taskService.getPendingTasks(username);
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
    
    /**
     * Marca una tarea como completada.
     * 
     * Request: PATCH /api/tasks/{id}/complete
     * Header: Authorization: Bearer <jwt-token>
     * 
     * Response: 200 OK
     * {
     *   "id": 1,
     *   "title": "string",
     *   "description": "string",
     *   "completed": true,
     *   "dueDate": "2025-12-01T10:00:00",
     *   "createdAt": "2025-11-20T12:00:00",
     *   "updatedAt": "2025-11-20T12:15:00"
     * }
     * 
     * @param id ID de la tarea
     * @param authentication usuario autenticado
     * @return tarea actualizada (200 OK)
     */
    @PutMapping("/{id}/complete")
    public ResponseEntity<TaskResponse> markTaskAsCompleted(
            @PathVariable Long id,
            Authentication authentication) {
        String username = getAuthenticatedUsername(authentication);
        log.info("Mark task as completed - Task ID: {}, User: {}", id, username);
        
        TaskResponse completedTask = taskService.markTaskAsCompleted(id, username);
        return new ResponseEntity<>(completedTask, HttpStatus.OK);
    }
}
