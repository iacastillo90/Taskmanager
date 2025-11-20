package com.ivan.taskmanager.repository;

import com.ivan.taskmanager.model.Account;
import com.ivan.taskmanager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para la entidad Account.
 * 
 * Proporciona operaciones CRUD y queries personalizadas para buscar
 * cuentas por su usuario asociado.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    
    /**
     * Busca una Account por su User asociado.
     * 
     * Utilizado para obtener los datos personales de un usuario autenticado.
     * 
     * @param user el usuario cuya account se desea buscar
     * @return un Optional que contiene la account si existe, o vacío si no existe
     */
    Optional<Account> findByUser(User user);
}
