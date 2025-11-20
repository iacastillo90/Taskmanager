package com.ivan.taskmanager.service;

import com.ivan.taskmanager.dto.request.TaskRequest;
import com.ivan.taskmanager.dto.response.TaskResponse;
import com.ivan.taskmanager.exception.ResourceNotFoundException;
import com.ivan.taskmanager.exception.UnauthorizedException;
import com.ivan.taskmanager.model.Account;
import com.ivan.taskmanager.model.Task;
import com.ivan.taskmanager.model.User;
import com.ivan.taskmanager.repository.AccountRepository;
import com.ivan.taskmanager.repository.TaskRepository;
import com.ivan.taskmanager.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de tareas.
 * 
 * Responsabilidades:
 * - CRUD de tareas
 * - Validaciones de propiedad (task ownership)
 * - Operaciones filtradas por usuario autenticado
 * 
 * IMPORTANTE: Cada método valida que la tarea pertenezca al usuario autenticado.
 * Esto es CRÍTICO para la seguridad. Ver sección 15 de CONTEXTO_AGENTE.md
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Service
@Transactional
public class TaskService {
    
    private static final Logger log = LoggerFactory.getLogger(TaskService.class);
    
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    
    public TaskService(TaskRepository taskRepository,
                      UserRepository userRepository,
                      AccountRepository accountRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }
    
    /**
     * Obtiene la cuenta del usuario autenticado.
     * 
     * @param username username del usuario autenticado
     * @return Account del usuario
     * @throws ResourceNotFoundException si usuario o cuenta no existe
     */
    private Account getAccountByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
        
        return accountRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found for user: " + username));
    }
    
    /**
     * Valida que la tarea pertenezca al usuario autenticado.
     * 
     * VALIDACIÓN CRÍTICA DE SEGURIDAD: Sin esta validación, un usuario podría
     * acceder/modificar/eliminar tareas de otros usuarios.
     * 
     * @param task tarea a validar
     * @param userAccount cuenta del usuario autenticado
     * @throws UnauthorizedException si la tarea no pertenece al usuario
     */
    private void validateTaskOwnership(Task task, Account userAccount) {
        if (!task.getAccount().getId().equals(userAccount.getId())) {
            log.warn("Unauthorized task access attempt - Task ID: {}, Account ID: {}", 
                    task.getId(), userAccount.getId());
            throw new UnauthorizedException("You do not have permission to access this task");
        }
    }
    
    /**
     * Crea una nueva tarea para el usuario autenticado.
     * 
     * @param username usuario autenticado
     * @param taskRequest datos de la tarea
     * @return respuesta de tarea creada
     */
    public TaskResponse createTask(String username, TaskRequest taskRequest) {
        Account account = getAccountByUsername(username);
        
        Task task = new Task();
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setDueDate(taskRequest.getDueDate());
        task.setCompleted(taskRequest.getCompleted() != null ? taskRequest.getCompleted() : false);
        task.setAccount(account);
        
        Task savedTask = taskRepository.save(task);
        log.info("Task created for user: {} - Task ID: {}", username, savedTask.getId());
        
        return mapTaskToResponse(savedTask);
    }
    
    /**
     * Obtiene todas las tareas del usuario autenticado.
     * 
     * @param username usuario autenticado
     * @return lista de tareas del usuario
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllUserTasks(String username) {
        Account account = getAccountByUsername(username);
        
        List<Task> tasks = taskRepository.findByAccountOrderByCreatedAtDesc(account);
        log.debug("Retrieved {} tasks for user: {}", tasks.size(), username);
        
        return tasks.stream()
                .map(this::mapTaskToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene una tarea específica del usuario autenticado.
     * 
     * Valida que la tarea pertenezca al usuario antes de retornarla.
     * 
     * @param taskId ID de la tarea
     * @param username usuario autenticado
     * @return respuesta de tarea
     * @throws ResourceNotFoundException si tarea no existe
     * @throws UnauthorizedException si tarea no pertenece al usuario
     */
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long taskId, String username) {
        Account account = getAccountByUsername(username);
        
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        
        validateTaskOwnership(task, account);
        log.debug("Retrieved task: {} for user: {}", taskId, username);
        
        return mapTaskToResponse(task);
    }
    
    /**
     * Actualiza una tarea del usuario autenticado.
     * 
     * Valida propiedad antes de actualizar.
     * 
     * @param taskId ID de la tarea
     * @param username usuario autenticado
     * @param taskRequest nuevos datos
     * @return respuesta de tarea actualizada
     * @throws ResourceNotFoundException si tarea no existe
     * @throws UnauthorizedException si tarea no pertenece al usuario
     */
    public TaskResponse updateTask(Long taskId, String username, TaskRequest taskRequest) {
        Account account = getAccountByUsername(username);
        
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        
        validateTaskOwnership(task, account);
        
        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setDueDate(taskRequest.getDueDate());
        task.setCompleted(taskRequest.getCompleted() != null ? taskRequest.getCompleted() : false);
        
        Task updatedTask = taskRepository.save(task);
        log.info("Task updated: {} for user: {}", taskId, username);
        
        return mapTaskToResponse(updatedTask);
    }
    
    /**
     * Elimina una tarea del usuario autenticado.
     * 
     * Valida propiedad antes de eliminar.
     * 
     * @param taskId ID de la tarea
     * @param username usuario autenticado
     * @throws ResourceNotFoundException si tarea no existe
     * @throws UnauthorizedException si tarea no pertenece al usuario
     */
    public void deleteTask(Long taskId, String username) {
        Account account = getAccountByUsername(username);
        
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        
        validateTaskOwnership(task, account);
        
        taskRepository.delete(task);
        log.info("Task deleted: {} for user: {}", taskId, username);
    }
    
    /**
     * Obtiene todas las tareas completadas del usuario.
     * 
     * @param username usuario autenticado
     * @return lista de tareas completadas
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getCompletedTasks(String username) {
        Account account = getAccountByUsername(username);
        
        List<Task> tasks = taskRepository.findByAccountAndCompleted(account, true);
        log.debug("Retrieved {} completed tasks for user: {}", tasks.size(), username);
        
        return tasks.stream()
                .map(this::mapTaskToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene todas las tareas pendientes del usuario.
     * 
     * @param username usuario autenticado
     * @return lista de tareas pendientes
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getPendingTasks(String username) {
        Account account = getAccountByUsername(username);
        
        List<Task> tasks = taskRepository.findPendingTasksByAccount(account);
        log.debug("Retrieved {} pending tasks for user: {}", tasks.size(), username);
        
        return tasks.stream()
                .map(this::mapTaskToResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Marca una tarea como completada.
     * 
     * @param taskId ID de la tarea
     * @param username usuario autenticado
     * @return respuesta de tarea actualizada
     * @throws ResourceNotFoundException si tarea no existe
     * @throws UnauthorizedException si tarea no pertenece al usuario
     */
    public TaskResponse markTaskAsCompleted(Long taskId, String username) {
        Account account = getAccountByUsername(username);
        
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + taskId));
        
        validateTaskOwnership(task, account);
        
        task.setCompleted(true);
        Task updatedTask = taskRepository.save(task);
        log.info("Task marked as completed: {} for user: {}", taskId, username);
        
        return mapTaskToResponse(updatedTask);
    }
    
    /**
     * Convierte una entidad Task a DTO TaskResponse.
     * 
     * @param task entidad de tarea
     * @return DTO de respuesta
     */
    private TaskResponse mapTaskToResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted(),
                task.getDueDate(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}
