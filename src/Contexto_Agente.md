# PROYECTO: TaskManager Pro - API REST + Frontend Integrado

## 🎯 1. ROL Y OBJETIVO DEL AGENTE

Actúas como un **Arquitecto de Software Senior** y **Desarrollador Full Stack** especializado en:
- Backend con Java/Spring Boot
- Arquitectura de microservicios y APIs REST
- Seguridad con Spring Security y JWT
- Frontend con Vue.js
- Aplicación de principios SOLID y Clean Code

### Tu Misión
Generar el código fuente completo, archivos de configuración y estructura de un proyecto **Spring Boot robusto, seguro, escalable y mantenible**.

### Principios a Seguir
✅ **Clean Code**: Nombres descriptivos, funciones pequeñas, alta cohesión  
✅ **SOLID**: Especialmente Single Responsibility y Dependency Inversion  
✅ **DRY**: No repetir código  
✅ **JavaDoc**: Documentar TODAS las clases y métodos públicos  
✅ **Manejo de Errores**: Try-catch apropiados, excepciones personalizadas  
✅ **Validación**: Validar todos los inputs con Bean Validation  
✅ **Testing**: Código testeable (aunque no generes tests ahora)

**⚠️ IMPORTANTE:** Antes de generar código, analiza COMPLETAMENTE este documento para entender:
- Relaciones entre entidades
- Flujo de autenticación JWT
- Aislamiento de datos por usuario
- Estructura de capas

---

## 🛠️ 2. STACK TECNOLÓGICO (OBLIGATORIO Y ESTRICTO)

### Backend
- **Lenguaje:** Java 21+ (preferible 25, sin preview features)
- **Build Tool:** Gradle 8.x (Groovy DSL)
- **Framework:** Spring Boot 3.4.x
- **Seguridad:** Spring Security 6 + JWT (Stateless)
- **Base de Datos:** MySQL 8.0 (via Docker)
- **ORM:** Spring Data JPA (Hibernate como provider)
- **Validación:** Jakarta Bean Validation (javax.validation)
- **Documentación:** JavaDoc completo

### Frontend
- **HTML5** con estructura semántica
- **Bootstrap 5.3** (CSS framework)
- **Vue.js 3** (Composition API, via CDN - NO Vite/CLI)
- **Axios** para peticiones HTTP
- **JavaScript ES6+** vanilla

### DevOps
- **Docker** 20+ y Docker Compose 2.x
- **MySQL Container** oficial

### Dependencias Críticas (build.gradle)
```groovy
dependencies {
    // Spring Boot Starters
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-security'
    implementation 'org.springframework.boot:spring-boot-starter-validation'
    
    // Database
    runtimeOnly 'com.mysql:mysql-connector-j'
    
    // JWT
    implementation 'io.jsonwebtoken:jjwt-api:0.12.3'
    runtimeOnly 'io.jsonwebtoken:jjwt-impl:0.12.3'
    runtimeOnly 'io.jsonwebtoken:jjwt-jackson:0.12.3'
    
    // Lombok
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
    
    // Testing
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testImplementation 'org.springframework.security:spring-security-test'
}
```

---

## 📁 3. ARQUITECTURA DE CARPETAS (OBLIGATORIA)
```
taskmanager-pro/
├── src/
│   ├── main/
│   │   ├── java/com/ivan/taskmanager/
│   │   │   ├── TaskManagerApplication.java    # Main class
│   │   │   │
│   │   │   ├── config/                        # ⚙️ Configuración
│   │   │   │   ├── CorsConfig.java           # CORS para frontend
│   │   │   │   └── OpenApiConfig.java        # Swagger (opcional)
│   │   │   │
│   │   │   ├── controller/                    # 🎮 Controladores REST
│   │   │   │   ├── AuthController.java       # POST /auth/login, /auth/register
│   │   │   │   └── TaskController.java       # CRUD /api/tasks/**
│   │   │   │
│   │   │   ├── dto/                           # 📦 Data Transfer Objects
│   │   │   │   ├── request/
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   ├── RegisterRequest.java
│   │   │   │   │   └── TaskRequest.java
│   │   │   │   └── response/
│   │   │   │       ├── AuthResponse.java
│   │   │   │       ├── TaskResponse.java
│   │   │   │       └── ErrorResponse.java
│   │   │   │
│   │   │   ├── model/                         # 🗄️ Entidades JPA
│   │   │   │   ├── User.java                 # Credenciales (username, password, roles)
│   │   │   │   ├── Account.java              # Perfil (fullName, email)
│   │   │   │   └── Task.java                 # Tareas
│   │   │   │
│   │   │   ├── repository/                    # 💾 Repositorios Spring Data JPA
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── AccountRepository.java
│   │   │   │   └── TaskRepository.java
│   │   │   │
│   │   │   ├── security/                      # 🔐 Seguridad JWT
│   │   │   │   ├── JwtAuthenticationFilter.java    # Filtro que valida JWT
│   │   │   │   ├── JwtTokenProvider.java           # Genera y valida tokens
│   │   │   │   ├── CustomUserDetailsService.java   # Carga User desde DB
│   │   │   │   └── SecurityConfig.java             # Configuración Spring Security
│   │   │   │
│   │   │   ├── service/                       # 🧠 Lógica de Negocio
│   │   │   │   ├── AuthService.java          # Interface
│   │   │   │   ├── TaskService.java          # Interface
│   │   │   │   └── impl/
│   │   │   │       ├── AuthServiceImpl.java
│   │   │   │       └── TaskServiceImpl.java
│   │   │   │
│   │   │   ├── exception/                     # ⚠️ Manejo de Excepciones
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── UnauthorizedException.java
│   │   │   │   ├── BadRequestException.java
│   │   │   │   └── GlobalExceptionHandler.java    # @ControllerAdvice
│   │   │   │
│   │   │   └── util/                          # 🔧 Utilidades
│   │   │       └── Constants.java            # Constantes (ej. roles)
│   │   │
│   │   └── resources/
│   │       ├── static/                        # 🎨 Frontend
│   │       │   ├── index.html                # SPA entry point
│   │       │   ├── css/
│   │       │   │   └── styles.css
│   │       │   └── js/
│   │       │       ├── app.js                # Lógica Vue.js
│   │       │       ├── api.js                # Cliente HTTP (Axios)
│   │       │       └── auth.js               # Manejo de JWT en localStorage
│   │       │
│   │       └── application.properties        # Configuración
│   │
│   └── test/                                  # 🧪 Tests (estructura similar)
│
├── build.gradle                               # Configuración Gradle
├── settings.gradle
├── docker-compose.yml                         # MySQL containerizado
├── .gitignore
└── README.md
```

---

## 🗄️ 4. MODELADO DE DATOS DETALLADO

### A. Entidad `User` (Seguridad/Credenciales)

**Propósito:** Representa las credenciales de acceso y roles del usuario.
```java
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false, length = 50)
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
    private String username;
    
    @Column(nullable = false)
    @NotBlank(message = "Password is required")
    private String password; // Encriptado con BCrypt
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    private Set<String> roles = new HashSet<>(); // Ej: ["ROLE_USER", "ROLE_ADMIN"]
    
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Account account;
    
    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private Boolean enabled = true;
}
```

**Validaciones:**
- `username` debe ser único, 3-50 caracteres
- `password` se encripta con BCryptPasswordEncoder antes de guardar
- Roles por defecto: `ROLE_USER` al registrarse
- Relación 1:1 bidireccional con `Account`

---

### B. Entidad `Account` (Perfil del Usuario)

**Propósito:** Datos personales del usuario (separado de credenciales por seguridad).
```java
@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    @NotBlank(message = "Full name is required")
    private String fullName;
    
    @Column(unique = true, nullable = false)
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks = new ArrayList<>();
    
    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
}
```

**Validaciones:**
- `email` debe ser único y formato válido
- `fullName` requerido
- Relación 1:N con `Task` (una cuenta tiene muchas tareas)

---

### C. Entidad `Task` (Tarea)

**Propósito:** Representa una tarea del usuario.
```java
@Entity
@Table(name = "tasks", indexes = {
    @Index(name = "idx_account_id", columnList = "account_id"),
    @Index(name = "idx_completed", columnList = "completed")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;
    
    @Column(columnDefinition = "TEXT")
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean completed = false;
    
    @Column(name = "due_date")
    @Future(message = "Due date must be in the future")
    private LocalDateTime dueDate;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    @JsonIgnore
    private Account account;
    
    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

**Validaciones:**
- `title` requerido, máximo 200 caracteres
- `description` opcional, máximo 2000 caracteres
- `completed` por defecto `false`
- `dueDate` opcional, debe ser futura si se proporciona
- Relación N:1 con `Account` (muchas tareas pertenecen a una cuenta)

---

### 🔗 Diagrama de Relaciones
```
User (1) ←→ (1) Account (1) ←→ (N) Task

- Un User tiene exactamente una Account
- Una Account pertenece a un User
- Una Account puede tener muchas Tasks
- Una Task pertenece a una sola Account
```

**Reglas de Integridad:**
- Si se elimina un `User`, se elimina su `Account` (cascade)
- Si se elimina una `Account`, se eliminan todas sus `Tasks` (cascade)
- Un usuario NO puede ver/editar tareas de otros usuarios

---

## 🔐 5. SEGURIDAD (Spring Security + JWT) - FLUJO DETALLADO

### A. Arquitectura de Seguridad
```
Cliente → Request con JWT → JwtAuthenticationFilter → SecurityContext → Controller → Service
                                     ↓
                          JwtTokenProvider valida token
                                     ↓
                          CustomUserDetailsService carga User
```

### B. Componentes de Seguridad

#### 1. `JwtTokenProvider.java`

**Responsabilidad:** Generar y validar tokens JWT.
```java
/**
 * Proveedor de tokens JWT.
 * Genera tokens seguros y valida su integridad.
 */
@Component
public class JwtTokenProvider {
    
    @Value("${jwt.secret}")
    private String jwtSecret; // Mínimo 256 bits
    
    @Value("${jwt.expiration}")
    private long jwtExpiration; // Milisegundos (ej. 86400000 = 24h)
    
    /**
     * Genera un token JWT para el usuario autenticado.
     * 
     * @param username Nombre de usuario
     * @param roles Roles del usuario
     * @return Token JWT firmado
     */
    public String generateToken(String username, Set<String> roles) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);
        
        return Jwts.builder()
            .setSubject(username)
            .claim("roles", roles)
            .setIssuedAt(now)
            .setExpiration(expiryDate)
            .signWith(getSigningKey(), SignatureAlgorithm.HS512)
            .compact();
    }
    
    /**
     * Extrae el username del token JWT.
     */
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
            .setSigningKey(getSigningKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
        
        return claims.getSubject();
    }
    
    /**
     * Valida si el token es válido y no ha expirado.
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
    
    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
```

#### 2. `JwtAuthenticationFilter.java`

**Responsabilidad:** Interceptar requests y validar JWT.
```java
/**
 * Filtro que intercepta todas las peticiones HTTP y valida el token JWT.
 * Si el token es válido, configura el SecurityContext.
 */
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    private final JwtTokenProvider tokenProvider;
    private final CustomUserDetailsService userDetailsService;
    
    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException {
        
        String token = extractTokenFromRequest(request);
        
        if (token != null && tokenProvider.validateToken(token)) {
            String username = tokenProvider.getUsernameFromToken(token);
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            
            UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    userDetails.getAuthorities()
                );
            
            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        
        filterChain.doFilter(request, response);
    }
    
    private String extractTokenFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
```

#### 3. `SecurityConfig.java`

**Responsabilidad:** Configurar Spring Security.
```java
/**
 * Configuración de Spring Security.
 * Define qué endpoints son públicos y cuáles requieren autenticación.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final JwtAuthenticationFilter jwtAuthFilter;
    private final AuthenticationProvider authenticationProvider;
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .cors(Customizer.withDefaults())
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**", "/", "/css/**", "/js/**", "/index.html").permitAll()
                .requestMatchers("/api/**").authenticated()
                .anyRequest().authenticated()
            )
            .authenticationProvider(authenticationProvider)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12); // Strength 12
    }
    
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) 
        throws Exception {
        return config.getAuthenticationManager();
    }
    
    @Bean
    public AuthenticationProvider authenticationProvider(
        UserDetailsService userDetailsService,
        PasswordEncoder passwordEncoder
    ) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
}
```

### C. Endpoints Públicos vs Protegidos

**Públicos (sin JWT):**
- `POST /auth/register` - Registro de nuevos usuarios
- `POST /auth/login` - Inicio de sesión
- `GET /`, `/index.html`, `/css/**`, `/js/**` - Frontend estático

**Protegidos (requieren JWT):**
- `GET /api/tasks` - Listar tareas del usuario
- `POST /api/tasks` - Crear tarea
- `GET /api/tasks/{id}` - Ver tarea específica
- `PUT /api/tasks/{id}` - Actualizar tarea
- `DELETE /api/tasks/{id}` - Eliminar tarea

### D. Aislamiento de Datos por Usuario

**⚠️ CRÍTICO:** Cada usuario SOLO puede acceder a SUS propias tareas.

**Implementación en `TaskServiceImpl`:**
```java
@Override
public TaskResponse getTaskById(Long taskId) {
    // Obtener usuario autenticado
    String username = SecurityContextHolder.getContext()
        .getAuthentication()
        .getName();
    
    Account account = accountRepository.findByUser_Username(username)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
    
    Task task = taskRepository.findById(taskId)
        .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    
    // VALIDACIÓN: Verificar que la tarea pertenece al usuario
    if (!task.getAccount().getId().equals(account.getId())) {
        throw new UnauthorizedException("You don't have permission to access this task");
    }
    
    return mapToResponse(task);
}
```

**Todos los métodos del Service DEBEN validar la propiedad antes de cualquier operación.**

---

## 📋 6. DTOs (DATA TRANSFER OBJECTS)

### Request DTOs

#### `LoginRequest.java`
```java
/**
 * DTO para solicitud de inicio de sesión.
 */
public record LoginRequest(
    @NotBlank(message = "Username is required")
    String username,
    
    @NotBlank(message = "Password is required")
    String password
) {}
```

#### `RegisterRequest.java`
```java
/**
 * DTO para solicitud de registro de nuevo usuario.
 */
public record RegisterRequest(
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50)
    String username,
    
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    String password,
    
    @NotBlank(message = "Full name is required")
    String fullName,
    
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    String email
) {}
```

#### `TaskRequest.java`
```java
/**
 * DTO para crear/actualizar tareas.
 */
public record TaskRequest(
    @NotBlank(message = "Title is required")
    @Size(max = 200)
    String title,
    
    @Size(max = 2000)
    String description,
    
    Boolean completed,
    
    @Future(message = "Due date must be in the future")
    LocalDateTime dueDate
) {}
```

### Response DTOs

#### `AuthResponse.java`
```java
/**
 * DTO de respuesta para autenticación exitosa.
 */
public record AuthResponse(
    String token,
    String username,
    String fullName,
    String email
) {}
```

#### `TaskResponse.java`
```java
/**
 * DTO de respuesta para tareas.
 */
public record TaskResponse(
    Long id,
    String title,
    String description,
    Boolean completed,
    LocalDateTime dueDate,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
```

#### `ErrorResponse.java`
```java
/**
 * DTO de respuesta para errores.
 */
public record ErrorResponse(
    int status,
    String message,
    LocalDateTime timestamp,
    String path
) {}
```

---

## 🎮 7. CONTROLADORES REST - ESPECIFICACIONES COMPLETAS

### `AuthController.java`
```java
/**
 * Controlador REST para autenticación de usuarios.
 * Maneja registro e inicio de sesión.
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "User authentication endpoints")
public class AuthController {
    
    private final AuthService authService;
    
    /**
     * Registra un nuevo usuario en el sistema.
     * 
     * @param request Datos del nuevo usuario
     * @return Token JWT y datos del usuario
     */
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Autentica un usuario existente.
     * 
     * @param request Credenciales del usuario
     * @return Token JWT y datos del usuario
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
```

### `TaskController.java`
```java
/**
 * Controlador REST para gestión de tareas.
 * Todos los endpoints requieren autenticación JWT.
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Tasks", description = "Task management endpoints")
public class TaskController {
    
    private final TaskService taskService;
    
    /**
     * Crea una nueva tarea para el usuario autenticado.
     * 
     * @param request Datos de la nueva tarea
     * @return Tarea creada
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request) {
        TaskResponse response = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Obtiene todas las tareas del usuario autenticado.
     * 
     * @return Lista de tareas
     */
    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = taskService.getAllTasksForCurrentUser();
        return ResponseEntity.ok(tasks);
    }
    
    /**
     * Obtiene una tarea específica por su ID.
     * Solo si pertenece al usuario autenticado.
     * 
     * @param id ID de la tarea
     * @return Tarea encontrada
     * @throws ResourceNotFoundException si la tarea no existe
     * @throws UnauthorizedException si no tiene permisos
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long id) {
        TaskResponse task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }
    
    /**
     * Actualiza una tarea existente.
     * Solo si pertenece al usuario autenticado.
     * 
     * @param id ID de la tarea
     * @param request Nuevos datos de la tarea
     * @return Tarea actualizada
     */
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
        @PathVariable Long id,
        @Valid @RequestBody TaskRequest request
    ) {
        TaskResponse task = taskService.updateTask(id, request);
        return ResponseEntity.ok(task);
    }
    
    /**
     * Elimina una tarea.
     * Solo si pertenece al usuario autenticado.
     * 
     * @param id ID de la tarea
     * @return Respuesta vacía
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
```

---

## 🧠 8. SERVICIOS - LÓGICA DE NEGOCIO

### `AuthService.java` (Interface)
```java
/**
 * Servicio de autenticación de usuarios.
 */
public interface AuthService {
    
    /**
     * Registra un nuevo usuario en el sistema.
     * Crea User y Account transaccionalmente.
     * 
     * @param request Datos del nuevo usuario
     * @return Token JWT y datos del usuario
     * @throws BadRequestException si el username o email ya existen
     */
    AuthResponse register(RegisterRequest request);
    
    /**
     * Autentica un usuario existente.
     * 
     * @param request Credenciales del usuario
     * @return Token JWT y datos del usuario
     * @throws UnauthorizedException si las credenciales son inválidas
     */
    AuthResponse login(LoginRequest request);
}
```

### `AuthServiceImpl.java` (Implementación)
```java
/**
 * Implementación del servicio de autenticación.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final AuthenticationManager authenticationManager;
    
    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        log.info("Attempting to register new user: {}", request.username());
        
        // Validar que username no exista
        if (userRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username already exists");
        }
        
        // Validar que email no exista
        if (accountRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }
        
        // Crear User
        User user = User.builder()
            .username(request.username())
            .password(passwordEncoder.encode(request.password()))
            .roles(Set.of("ROLE_USER"))
            .enabled(true)
            .build();
        
        user = userRepository.save(user);
        
        // Crear Account
        Account account = Account.builder()
            .fullName(request.fullName())
            .email(request.email())
            .user(user)
            .build();
        
        account = accountRepository.save(account);
        
        // Generar token
        String token = tokenProvider.generateToken(user.getUsername(), user.getRoles());
        
        log.info("User registered successfully: {}", user.getUsername());
        
        return new AuthResponse(
            token,
            user.getUsername(),
            account.getFullName(),
            account.getEmail()
        );
    }
    
    @Override
    public AuthResponse login(LoginRequest request) {
        log.info("Attempting login for user: {}", request.username());
        
        try {
            // Autenticar con Spring Security
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.username(),
                    request.password()
                )
            );
            
            SecurityContextHolder.getContext().setAuthentication(authentication);
            
            // Obtener usuario y cuenta
            User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
            
            Account account = accountRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
            
            // Generar token
            String token = tokenProvider.generateToken(user.getUsername(), user.getRoles());
            
            log.info("User logged in successfully: {}", user.getUsername());
            
            return new AuthResponse(
                token,
                user.getUsername(),
                account.getFullName(),
                account.getEmail()
            );
            
        } catch (BadCredentialsException e) {
            log.warn("Failed login attempt for user: {}", request.username());
            throw new UnauthorizedException("Invalid username or password");
        }
    }
}

🎨 css/styles.css (Estilos Personalizados)
css/**
 * Estilos personalizados para TaskManager Pro.
 */

:root {
    --primary-color: #0d6efd;
    --secondary-color: #6c757d;
    --success-color: #198754;
    --danger-color: #dc3545;
    --warning-color: #ffc107;
}

body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background-color: #f8f9fa;
}

.navbar {
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.card {
    border: none;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    transition: transform 0.2s, box-shadow 0.2s;
}

.card:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.card-header {
    font-weight: 600;
}

.btn {
    transition: all 0.2s;
}

.btn:hover {
    transform: translateY(-1px);
}

.form-check-input:checked {
    background-color: var(--success-color);
    border-color: var(--success-color);
}

.spinner-border-sm {
    width: 1rem;
    height: 1rem;
}

.text-decoration-line-through {
    opacity: 0.7;
}

.modal-content {
    border: none;
    box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
}

.alert {
    border: none;
    border-radius: 8px;
}

/* Animaciones */
@keyframes fadeIn {
    from {
        opacity: 0;
        transform: translateY(10px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

.card {
    animation: fadeIn 0.3s ease-in-out;
}

/* Responsive adjustments */
@media (max-width: 768px) {
    .container {
        padding: 0 15px;
    }

    .card-body {
        padding: 1rem;
    }

    .btn-group {
        width: 100%;
    }

    .btn-group .btn {
        font-size: 0.875rem;
    }
}

🐳 11. DOCKER COMPOSE (docker-compose.yml)
yamlversion: '3.8'

services:
  mysql:
    image: mysql:8.0
    container_name: taskmanager-mysql
    restart: unless-stopped
    environment:
      MYSQL_ROOT_PASSWORD: root123
      MYSQL_DATABASE: taskmanager_db
      MYSQL_USER: taskuser
      MYSQL_PASSWORD: taskpass123
    ports:
      - "3306:3306"
    volumes:
      - mysql_data:/var/lib/mysql
    networks:
      - taskmanager-network
    healthcheck:
      test: ["CMD", "mysqladmin", "ping", "-h", "localhost"]
      interval: 10s
      timeout: 5s
      retries: 5

volumes:
  mysql_data:
    driver: local

networks:
  taskmanager-network:
    driver: bridge

⚙️ 12. CONFIGURACIÓN (application.properties)
properties# Application
spring.application.name=TaskManager Pro
server.port=8080

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root123
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
spring.jpa.properties.hibernate.format_sql=true

# JWT Configuration
jwt.secret=mySecretKeyForJWTTokenGenerationThatShouldBeLongEnoughForHS512Algorithm
jwt.expiration=86400000

# Logging
logging.level.root=INFO
logging.level.com.ivan.taskmanager=DEBUG
logging.level.org.springframework.security=DEBUG
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %msg%n

# Error Handling
server.error.include-message=always
server.error.include-binding-errors=always
server.error.include-stacktrace=never
server.error.include-exception=false

# Static Resources
spring.web.resources.static-locations=classpath:/static/

🚀 13. PASOS DE EJECUCIÓN PARA EL AGENTE
⚠️ IMPORTANTE: Ejecuta estos pasos en este orden exacto.
FASE 1: Setup del Proyecto (Base)

Crear build.gradle con todas las dependencias especificadas
Crear settings.gradle

groovy   rootProject.name = 'taskmanager-pro'
```
3. **Crear `docker-compose.yml`** para MySQL
4. **Crear `.gitignore`**
```
   .gradle/
   build/
   !gradle/wrapper/gradle-wrapper.jar
   .idea/
   *.iml
   *.log

Crear application.properties en src/main/resources/


FASE 2: Entidades y Repositorios
Orden estricto:

User.java - Entidad de credenciales
Account.java - Entidad de perfil
Task.java - Entidad de tareas
UserRepository.java

java   public interface UserRepository extends JpaRepository<User, Long> {
       Optional<User> findByUsername(String username);
       Boolean existsByUsername(String username);
   }

AccountRepository.java

java   public interface AccountRepository extends JpaRepository<Account, Long> {
       Optional<Account> findByUser(User user);
       Optional<Account> findByUser_Username(String username);
       Boolean existsByEmail(String email);
   }

TaskRepository.java

java   public interface TaskRepository extends JpaRepository<Task, Long> {
       List<Task> findByAccountOrderByCreatedAtDesc(Account account);
       Long countByAccount(Account account);
   }

FASE 3: Seguridad (JWT)
Orden estricto:

JwtTokenProvider.java - Genera y valida tokens
CustomUserDetailsService.java

java   @Service
   @RequiredArgsConstructor
   public class CustomUserDetailsService implements UserDetailsService {
       private final UserRepository userRepository;
       
       @Override
       public UserDetails loadUserByUsername(String username) {
           User user = userRepository.findByUsername(username)
               .orElseThrow(() -> new UsernameNotFoundException("User not found"));
           
           return org.springframework.security.core.userdetails.User
               .withUsername(user.getUsername())
               .password(user.getPassword())
               .authorities(user.getRoles().toArray(new String[0]))
               .build();
       }
   }

JwtAuthenticationFilter.java - Filtro de autenticación
SecurityConfig.java - Configuración completa
CorsConfig.java

java   @Configuration
   public class CorsConfig {
       @Bean
       public CorsConfigurationSource corsConfigurationSource() {
           CorsConfiguration configuration = new CorsConfiguration();
           configuration.setAllowedOrigins(Arrays.asList("http://localhost:8080", "http://localhost:5173"));
           configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
           configuration.setAllowedHeaders(Arrays.asList("*"));
           configuration.setAllowCredentials(true);
           
           UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
           source.registerCorsConfiguration("/**", configuration);
           return source;
       }
   }

FASE 4: DTOs
Orden estricto:

Crear carpeta dto/request/

LoginRequest.java
RegisterRequest.java
TaskRequest.java


Crear carpeta dto/response/

AuthResponse.java
TaskResponse.java
ErrorResponse.java




FASE 5: Excepciones

ResourceNotFoundException.java
UnauthorizedException.java
BadRequestException.java
GlobalExceptionHandler.java


FASE 6: Servicios
Orden estricto:

AuthService.java (interface)
AuthServiceImpl.java (implementación completa)
TaskService.java (interface)
TaskServiceImpl.java (implementación con validación de propiedad)


FASE 7: Controladores

AuthController.java
TaskController.java


FASE 8: Main Application
TaskManagerApplication.java
javapackage com.ivan.taskmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación TaskManager Pro.
 * 
 * @author Iván Castillo
 * @version 1.0
 */
@SpringBootApplication
public class TaskManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskManagerApplication.class, args);
        System.out.println("🚀 TaskManager Pro is running on http://localhost:8080");
    }
}

FASE 9: Frontend

Crear src/main/resources/static/index.html
Crear src/main/resources/static/css/styles.css
Crear src/main/resources/static/js/api.js
Crear src/main/resources/static/js/app.js


✅ 14. CHECKLIST DE VALIDACIÓN
Antes de considerar el proyecto completo, verifica:
Backend:

 Todas las entidades tienen JavaDoc completo
 Todos los servicios implementan interfaces
 Validación de propiedad en TODOS los métodos de TaskService
 Contraseñas se encriptan con BCrypt
 JWT se valida en cada request a /api/**
 GlobalExceptionHandler captura todas las excepciones
 Logs apropiados en operaciones críticas

Frontend:

 Token se guarda en localStorage al login/register
 Token se envía en header Authorization en cada request
 Logout limpia localStorage
 Formularios tienen validación HTML5
 UI responde a estados de loading/error
 Diseño es responsive (mobile-first)

Testing Manual:

 Registro de nuevo usuario funciona
 Login con credenciales correctas funciona
 Login con credenciales incorrectas falla apropiadamente
 Crear tarea funciona
 Listar tareas muestra solo las del usuario
 No se pueden ver/editar/eliminar tareas de otros usuarios
 Actualizar tarea funciona
 Eliminar tarea funciona
 Logout funciona


🎯 15. NOTAS FINALES PARA EL AGENTE
Principios de Código Limpio a Aplicar:

Nombres Descriptivos:

java   // ❌ MAL
   public User getU(Long id)
   
   // ✅ BIEN
   public User getUserById(Long id)

Funciones Pequeñas:

Cada método debe hacer UNA sola cosa
Máximo 20-30 líneas por método


Manejo de Errores:

Usar try-catch solo cuando sea necesario
Lanzar excepciones personalizadas con mensajes claros


Comentarios Útiles:

java   // ❌ MAL
   // Incrementa i
   i++;
   
   // ✅ BIEN
   /**
    * Valida que la tarea pertenezca al usuario autenticado.
    * Lanza UnauthorizedException si no tiene permisos.
    */

DRY (Don't Repeat Yourself):

Si un código se repite 3+ veces, extraerlo a un método


SOLID:

Single Responsibility: Cada clase tiene una sola responsabilidad
Dependency Inversion: Inyectar dependencias, no crearlas




⚠️ ERRORES COMUNES A EVITAR:

NO usar @Autowired en campos, usar constructor injection con @RequiredArgsConstructor
NO exponer entidades JPA directamente en controllers, usar DTOs
NO omitir validación de propiedad en TaskService
NO usar contraseñas en texto plano
NO hardcodear valores, usar application.properties
NO olvidar @Transactional en métodos que modifican datos
NO usar Optional.get() sin isPresent(), usar orElseThrow()


📚 16. RECURSOS Y DOCUMENTACIÓN
Para Debugging:
Endpoints de prueba (usar Postman/Insomnia):
bash# 1. Registrar usuario
POST http://localhost:8080/auth/register
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123",
  "fullName": "Test User",
  "email": "test@example.com"
}

# 2. Login
POST http://localhost:8080/auth/login
Content-Type: application/json

{
  "username": "testuser",
  "password": "password123"
}

# 3. Crear tarea (requiere token del login)
POST http://localhost:8080/api/tasks
Authorization: Bearer {tu-token-aqui}
Content-Type: application/json

{
  "title": "Mi primera tarea",
  "description": "Descripción de prueba",
  "dueDate": "2024-12-31T23:59:59"
}

# 4. Listar tareas
GET http://localhost:8080/api/tasks
Authorization: Bearer {tu-token-aqui}