package com.ivan.taskmanager.repository;

import com.ivan.taskmanager.model.Account;
import com.ivan.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio Spring Data JPA para la entidad Task.
 * 
 * Proporciona operaciones CRUD y queries personalizadas para:
 * - Buscar tareas por cuenta (usuario)
 * - Filtrar por estado de completitud
 * - Ordenar por fecha de creación
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    /**
     * Obtiene todas las tareas de una Account, ordenadas por fecha de creación descendente.
     * 
     * Utilizado para listar todas las tareas del usuario autenticado.
     * 
     * @param account la account (usuario) cuyas tareas se desean obtener
     * @return lista de tareas ordenadas por createdAt descendente (más recientes primero)
     */
    List<Task> findByAccountOrderByCreatedAtDesc(Account account);
    
    /**
     * Obtiene todas las tareas completadas de una Account.
     * 
     * Utilizado para filtrar tareas completadas de un usuario.
     * 
     * @param account la account (usuario) cuyas tareas se desean filtrar
     * @param completed true para tareas completadas
     * @return lista de tareas completadas
     */
    @Query("SELECT t FROM Task t WHERE t.account = :account AND t.completed = :completed ORDER BY t.createdAt DESC")
    List<Task> findByAccountAndCompleted(@Param("account") Account account, @Param("completed") Boolean completed);
    
    /**
     * Obtiene todas las tareas pendientes de una Account.
     * 
     * Utilizado para mostrar solo las tareas que aún no se han completado.
     * 
     * @param account la account (usuario) cuyas tareas se desean filtrar
     * @return lista de tareas pendientes ordenadas por fecha de creación descendente
     */
    @Query("SELECT t FROM Task t WHERE t.account = :account AND t.completed = false ORDER BY t.createdAt DESC")
    List<Task> findPendingTasksByAccount(@Param("account") Account account);
}
