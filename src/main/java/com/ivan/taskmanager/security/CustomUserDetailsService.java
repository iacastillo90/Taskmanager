package com.ivan.taskmanager.security;

import com.ivan.taskmanager.model.User;
import com.ivan.taskmanager.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * Servicio que carga los detalles de un usuario desde la base de datos.
 * 
 * Implementa UserDetailsService de Spring Security para autenticación.
 * Busca el usuario en la BD y lo convierte en UserDetails.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);
    
    private final UserRepository userRepository;
    
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    /**
     * Carga un usuario por su username.
     * 
     * Este método es llamado por Spring Security durante la autenticación.
     * 
     * @param username nombre de usuario a cargar
     * @return UserDetails del usuario si existe
     * @throws UsernameNotFoundException si el usuario no existe
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.warn("User not found: {}", username);
                    return new UsernameNotFoundException("User not found: " + username);
                });
        
        log.debug("User loaded successfully: {}", username);
        
        // Convertir el rol del usuario a GrantedAuthority
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(user.getRole());
        
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .authorities(Collections.singletonList(authority))
                .accountLocked(!user.getEnabled())
                .build();
    }
}
