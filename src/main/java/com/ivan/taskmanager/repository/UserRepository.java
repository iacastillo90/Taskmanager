package com.ivan.taskmanager.repository;

import com.ivan.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para la entidad User.
 * 
 * Proporciona operaciones CRUD y queries personalizadas para buscar usuarios
 * por username.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Busca un usuario por su username.
     * 
     * Utilizado principalmente en la autenticación JWT para obtener
     * los detalles del usuario.
     * 
     * @param username el nombre de usuario a buscar
     * @return un Optional que contiene el usuario si existe, o vacío si no existe
     */
    Optional<User> findByUsername(String username);
}
