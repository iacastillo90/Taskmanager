package com.ivan.taskmanager.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro que intercepta cada solicitud HTTP y valida el token JWT.
 * 
 * Se ejecuta una sola vez por request (OncePerRequestFilter).
 * Si el token es válido, establece la autenticación en el contexto de seguridad.
 * Si no hay token o es inválido, continúa sin autenticación (para endpoints públicos).
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private static final Logger log = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    
    private final JwtTokenProvider jwtTokenProvider;
    
    public JwtAuthenticationFilter(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }
    
    /**
     * Filtra la solicitud y valida el token JWT si está presente.
     * 
     * @param request solicitud HTTP
     * @param response respuesta HTTP
     * @param filterChain cadena de filtros
     * @throws ServletException si hay un error en el servlet
     * @throws IOException si hay un error de entrada/salida
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        try {
            // Obtener el token del header Authorization
            String token = getTokenFromRequest(request);
            
            // Si hay token y es válido, establecer la autenticación
            if (token != null && jwtTokenProvider.validateToken(token)) {
                String username = jwtTokenProvider.getUsernameFromToken(token);
                
                // Crear autenticación y establecerla en el contexto
                UsernamePasswordAuthenticationToken authentication = 
                        new UsernamePasswordAuthenticationToken(username, null, null);
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
                
                log.debug("JWT Token validated for user: {}", username);
            }
        } catch (Exception ex) {
            log.error("Cannot set user authentication in security context", ex);
        }
        
        // Continuar con el siguiente filtro
        filterChain.doFilter(request, response);
    }
    
    /**
     * Extrae el token JWT del header Authorization.
     * 
     * Espera el formato: "Authorization: Bearer <token>"
     * 
     * @param request solicitud HTTP
     * @return token JWT o null si no está presente
     */
    private String getTokenFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        
        if (authHeader != null && authHeader.startsWith(BEARER_PREFIX)) {
            return authHeader.substring(BEARER_PREFIX.length());
        }
        
        return null;
    }
}
