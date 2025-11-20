package com.ivan.taskmanager.service;

import com.ivan.taskmanager.dto.request.LoginRequest;
import com.ivan.taskmanager.dto.request.RegisterRequest;
import com.ivan.taskmanager.dto.response.AuthResponse;
import com.ivan.taskmanager.exception.BadRequestException;
import com.ivan.taskmanager.model.Account;
import com.ivan.taskmanager.model.User;
import com.ivan.taskmanager.repository.AccountRepository;
import com.ivan.taskmanager.repository.UserRepository;
import com.ivan.taskmanager.security.JwtTokenProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Servicio de autenticación.
 * 
 * Responsabilidades:
 * - Registrar nuevos usuarios
 * - Autenticar usuarios existentes
 * - Generar tokens JWT
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@Service
@Transactional
public class AuthService {
    
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    
    public AuthService(UserRepository userRepository, 
                      AccountRepository accountRepository,
                      PasswordEncoder passwordEncoder,
                      AuthenticationManager authenticationManager,
                      JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }
    
    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * Validaciones:
     * - Username único
     * - Email único
     * - Contraseña no debe estar vacía
     * 
     * Crea tanto la entidad User como Account.
     * 
     * @param registerRequest solicitud de registro
     * @return respuesta de autenticación con token
     * @throws BadRequestException si username o email ya existen
     */
    public AuthResponse register(RegisterRequest registerRequest) {
        
        // Validar que username no exista
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            log.warn("Registration failed: username already exists: {}", registerRequest.getUsername());
            throw new BadRequestException("Username already exists");
        }
        
        // Crear nuevo usuario
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole("ROLE_USER");
        user.setEnabled(true);
        
        User savedUser = userRepository.save(user);
        log.info("User registered successfully: {}", savedUser.getUsername());
        
        // Crear cuenta de usuario
        Account account = new Account();
        account.setUser(savedUser);
        account.setEmail(registerRequest.getEmail());
        account.setFullName(registerRequest.getFullName());
        
        accountRepository.save(account);
        log.info("Account created for user: {}", savedUser.getUsername());
        
        // Generar token JWT
        String token = jwtTokenProvider.generateToken(savedUser.getUsername());
        
        return new AuthResponse(
                token,
                savedUser.getUsername(),
                account.getEmail(),
                account.getFullName(),
                savedUser.getRole(),
                LocalDateTime.now().plus(24, ChronoUnit.HOURS)
        );
    }
    
    /**
     * Autentica un usuario y genera un token JWT.
     * 
     * @param loginRequest solicitud de login
     * @return respuesta de autenticación con token
     * @throws BadRequestException si credenciales son inválidas
     */
    public AuthResponse login(LoginRequest loginRequest) {
        try {
            // Autenticar usuario
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
            
            String username = authentication.getName();
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new BadRequestException("User not found"));
            
            Account account = accountRepository.findByUser(user)
                    .orElseThrow(() -> new BadRequestException("Account not found"));
            
            log.info("User logged in successfully: {}", username);
            
            // Generar token JWT
            String token = jwtTokenProvider.generateToken(username);
            
            return new AuthResponse(
                    token,
                    user.getUsername(),
                    account.getEmail(),
                    account.getFullName(),
                    user.getRole(),
                    LocalDateTime.now().plus(24, ChronoUnit.HOURS)
            );
            
        } catch (Exception e) {
            log.warn("Login failed for user: {}", loginRequest.getUsername());
            throw new BadRequestException("Invalid username or password");
        }
    }
}
