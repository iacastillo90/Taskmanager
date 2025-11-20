# 📓 Diario de Desarrollo con IA - TaskManager Pro

## 📋 Información del Proyecto

**Proyecto:** TaskManager Pro - API REST + Frontend Integrado  
**Desarrollador:** Iván Andrés Castillo Iligaray  
**Fecha de Inicio:** [Fecha]  
**Fecha de Finalización:** [Fecha]  
**Duración Total:** [X horas/días]

---

## 🤖 Herramientas y Modelos Utilizados

### Asistente de IA Principal
- **Herramienta:** GitHub Copilot (Modo Agente)
- **IDE:** [IntelliJ IDEA / VS Code]
- **Modelo de IA:** GPT-4 / Claude Sonnet 4
- **Versión:** [Especificar si es conocida]

### Herramientas Complementarias
- **Chat IA Secundario:** [ChatGPT / Claude / Gemini] - Para consultas específicas
- **Búsqueda Asistida:** [Perplexity / Phind] - Para documentación actualizada

---

## 🎯 Objetivos del Desafío

1. ✅ Construir una API REST funcional con CRUD completo de tareas
2. ✅ Implementar autenticación JWT con Spring Security
3. ✅ Crear frontend interactivo con Vue.js 3
4. ✅ Aplicar principios de Clean Code y SOLID
5. ✅ Documentar el proceso de interacción con la IA
6. ✅ Reflexionar sobre el uso de IA como asistente de desarrollo

---

## 📝 Proceso de Desarrollo - Cronología Detallada

### 🔷 FASE 1: Planificación y Contexto (Día 1 - [Fecha])

**Tiempo invertido:** [X horas]

#### Actividades Realizadas

1. **Análisis de Requerimientos**
    - Revisé los requisitos del desafío
    - Definí la arquitectura del proyecto
    - Decidí usar Spring Boot + Vue.js

2. **Creación del Archivo de Contexto**
    - Creé `CONTEXTO_AGENTE.md` con especificaciones completas
    - Incluí: stack tecnológico, estructura de carpetas, modelado de datos
    - Documenté reglas de seguridad y aislamiento de datos

#### 💡 Aprendizaje Clave

**Descubrimiento:** La clave para usar IA efectivamente NO es pedirle "haz todo", sino darle un contexto estructurado y dividir el proyecto en fases.

**Prompt Inicial Utilizado:**
```
Eres un Arquitecto de Software Senior. Lee completamente el archivo CONTEXTO_AGENTE.md 
y comienza con la FASE 1: Setup del Proyecto.

Genera el código para:
1. build.gradle con todas las dependencias especificadas
2. docker-compose.yml para MySQL
3. application.properties con configuración completa
4. .gitignore apropiado

Espera mi confirmación antes de continuar con la FASE 2.
```

**¿Por qué este prompt fue efectivo?**
- ✅ **Tarea clara:** "comienza con FASE 1"
- ✅ **Contexto:** Referencia al archivo completo de contexto
- ✅ **Rol definido:** "Arquitecto de Software Senior"
- ✅ **Formato:** Lista numerada de lo que debe generar
- ✅ **Control:** "Espera mi confirmación" evita que genere todo de golpe

#### 🎯 Resultado

El agente generó:
- ✅ `build.gradle` con todas las dependencias correctas (Spring Boot 3.4, JWT, MySQL)
- ✅ `docker-compose.yml` funcional
- ✅ `application.properties` con configuración JWT incluida
- ✅ `.gitignore` completo

**Tiempo ahorrado estimado:** ~30 minutos de configuración manual

---

### 🔷 FASE 2: Entidades y Repositorios (Día 1 - [Fecha])

**Tiempo invertido:** [X horas]

#### Prompt Utilizado
```
FASE 2: Entidades y Repositorios

Genera las entidades JPA en este orden:
1. User.java - Con Lombok, validaciones Bean Validation, relación 1:1 con Account
2. Account.java - Con relación 1:N con Task
3. Task.java - Con índices en account_id y completed

Luego genera los repositorios con los métodos query especificados en CONTEXTO_AGENTE.md.

Aplica:
- JavaDoc completo en todas las clases
- Nombres de columnas en snake_case
- @CreationTimestamp y @UpdateTimestamp donde corresponda
```

**¿Por qué funcionó bien?**
- ✅ Especifiqué el ORDEN exacto (evita problemas de dependencias circulares)
- ✅ Recordé aplicar JavaDoc (si no lo especifico, a veces lo omite)
- ✅ Detalles técnicos específicos (snake_case, timestamps)

#### 🐛 Problema Encontrado #1: Alucinación con Annotations

**Qué pasó:**
El agente generó la entidad `User` con una annotation inexistente:
```java
@EntityListeners(AuditingEntityListener.class) // ❌ No configurado
```

**¿Cómo lo detecté?**
Al compilar, obtuve un error: `AuditingEntityListener cannot be resolved`

**¿Cómo lo corregí?**
```
La annotation @EntityListeners requiere configuración adicional que no tenemos.
Elimínala y usa solo @CreationTimestamp de Hibernate.
```

**Aprendizaje:**
- ⚠️ La IA a veces sugiere "mejores prácticas" que requieren configuración adicional
- ✅ Siempre compilar después de cada generación para detectar errores temprano

#### ✅ Resultado Final

- 3 entidades JPA completamente funcionales
- 3 repositorios con queries personalizadas
- Relaciones bidireccionales correctas
- JavaDoc completo

**Reflexión:** El agente es excelente para generar boilerplate, pero necesita guía específica para evitar over-engineering.

---

### 🔷 FASE 3: Seguridad JWT (Día 1-2 - [Fecha])

**Tiempo invertido:** [X horas]

#### 🎯 Esta fue la parte MÁS COMPLEJA

**Prompt Inicial:**
```
FASE 3: Seguridad JWT

Genera en este orden estricto:
1. JwtTokenProvider.java - Usa jjwt 0.12.3, HS512, secret desde properties
2. CustomUserDetailsService.java - Implementa UserDetailsService
3. JwtAuthenticationFilter.java - Extends OncePerRequestFilter
4. SecurityConfig.java - SecurityFilterChain con endpoints públicos: /auth/**, /

CRÍTICO: 
- JWT secret debe tener mínimo 256 bits
- Endpoints /api/** deben requerir autenticación
- Configurar CORS para el frontend
```

**¿Por qué especifiqué tanto detalle?**
La seguridad es compleja y la IA puede cometer errores graves si no es específica.

#### 🐛 Problema Encontrado #2: Versión de JWT Incompatible

**Qué pasó:**
El agente generó código usando métodos deprecated de jjwt:
```java
// ❌ Código generado (deprecated)
Jwts.builder()
    .setSubject(username)
    .signWith(SignatureAlgorithm.HS512, jwtSecret)
```

**Error al compilar:**
```
signWith(SignatureAlgorithm, String) is deprecated
```

**¿Cómo lo corregí?**

Prompt de corrección:
```
El método signWith que usaste está deprecated en jjwt 0.12.3.

Usa el nuevo approach:
1. Decodifica el secret con Decoders.BASE64
2. Crea Key con Keys.hmacShaKeyFor()
3. Usa signWith(Key, SignatureAlgorithm)

Refactoriza JwtTokenProvider.java
```

**Resultado:**
```java
// ✅ Código corregido
private Key getSigningKey() {
    byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
    return Keys.hmacShaKeyFor(keyBytes);
}

Jwts.builder()
    .setSubject(username)
    .signWith(getSigningKey(), SignatureAlgorithm.HS512)
```

#### 🐛 Problema Encontrado #3: SecurityConfig con Sintaxis Antigua

**Qué pasó:**
El agente usó sintaxis de Spring Security 5 (deprecated en Spring Security 6):
```java
// ❌ Sintaxis antigua
http.authorizeRequests()
    .antMatchers("/auth/**").permitAll()
```

**¿Cómo lo detecté?**
Warning en el IDE: `authorizeRequests() is deprecated`

**Prompt de corrección:**
```
SecurityConfig usa sintaxis deprecated de Spring Security 5.
Actualiza a Spring Security 6:
- authorizeRequests() → authorizeHttpRequests()
- antMatchers() → requestMatchers()
- and() → método chaining con lambdas
```

**Reflexión Importante:**
⚠️ **La IA puede quedar "atrapada" en su fecha de entrenamiento**. Si el modelo fue entrenado antes de Spring Security 6, generará código con sintaxis antigua.

**Solución:** Siempre especificar versiones exactas en el prompt.

#### ✅ Resultado Final

- JWT funcionando correctamente
- Autenticación stateless
- CORS configurado
- Todos los endpoints protegidos apropiadamente

**Tiempo total FASE 3:** ~3 horas (con debugging de versiones)

---

### 🔷 FASE 4: DTOs y Excepciones (Día 2 - [Fecha])

**Tiempo invertido:** [X horas]

#### Prompt Utilizado
```
FASE 4: DTOs

Genera los DTOs como Java Records:
1. LoginRequest(username, password) - con validaciones @NotBlank
2. RegisterRequest(username, password, fullName, email) - con @Email
3. TaskRequest(title, description, completed, dueDate) - con @Size
4. AuthResponse(token, username, fullName, email)
5. TaskResponse(id, title, description, completed, dueDate, createdAt, updatedAt)
6. ErrorResponse(status, message, timestamp, path)

Luego genera las excepciones personalizadas:
- ResourceNotFoundException extends RuntimeException
- UnauthorizedException extends RuntimeException
- BadRequestException extends RuntimeException
- GlobalExceptionHandler con @RestControllerAdvice
```

**¿Por qué este prompt fue efectivo?**
- ✅ Especifiqué usar Records (Java 14+) para DTOs inmutables
- ✅ Listé los campos exactos de cada DTO
- ✅ Incluí validaciones necesarias

#### 💡 Momento "Aha"

El agente generó el `GlobalExceptionHandler` con manejo de TODAS las excepciones posibles, incluyendo `MethodArgumentNotValidException` que yo no había pensado específicamente.

**Prompt de seguimiento:**
```
Excelente. Ahora agrega logs en el GlobalExceptionHandler usando @Slf4j:
- ERROR level para ResourceNotFoundException y errores genéricos
- WARN level para UnauthorizedException (intentos de acceso no autorizado)
- INFO level para BadRequestException
```

**Reflexión:**
La IA puede sugerir mejoras que no pensaste inicialmente. Estar abierto a revisar y mejorar el código generado es clave.

---

### 🔷 FASE 5: Servicios (Día 2 - [Fecha])

**Tiempo invertido:** [X horas]

#### 🎯 LA PARTE MÁS CRÍTICA: Aislamiento de Datos

**Prompt Inicial:**
```
FASE 5: Servicios

Genera:
1. AuthService (interface) y AuthServiceImpl
   - register(): Crea User y Account TRANSACCIONALMENTE
   - login(): Autentica con AuthenticationManager

2. TaskService (interface) y TaskServiceImpl
   - CRÍTICO: TODOS los métodos deben validar que la tarea pertenece al usuario autenticado
   - getCurrentUserAccount() - helper privado para obtener Account del SecurityContext
   - validateTaskOwnership() - helper privado que lanza UnauthorizedException si no es dueño

IMPORTANTE:
- Usar @Transactional donde corresponda
- Logs con @Slf4j en operaciones críticas
- Métodos privados para extraer lógica repetida
```

#### 🐛 Problema Encontrado #4: Olvidó Validar Propiedad

**Qué pasó:**
En la primera generación, el método `deleteTask()` NO validaba la propiedad:
```java
// ❌ Código generado inicialmente
@Override
public void deleteTask(Long taskId) {
    Task task = taskRepository.findById(taskId)
        .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    
    taskRepository.delete(task); // ⚠️ Cualquier usuario podría eliminar tareas ajenas!
}
```

**¿Cómo lo detecté?**
Revisando el código manualmente antes de probar.

**Prompt de corrección:**
```
❌ ERROR DE SEGURIDAD CRÍTICO

El método deleteTask() NO valida que la tarea pertenezca al usuario autenticado.
Un usuario podría eliminar tareas de otros usuarios.

Refactoriza TODOS los métodos de TaskServiceImpl para:
1. Obtener currentAccount con getCurrentUserAccount()
2. Validar propiedad con validateTaskOwnership(task, account)
3. SOLO entonces realizar la operación

Aplica esto a: getTaskById, updateTask, deleteTask
```

**Resultado:**
```java
// ✅ Código corregido
@Override
public void deleteTask(Long taskId) {
    Account account = getCurrentUserAccount();
    
    Task task = taskRepository.findById(taskId)
        .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    
    // VALIDACIÓN CRÍTICA
    validateTaskOwnership(task, account);
    
    taskRepository.delete(task);
}
```

#### 💡 Aprendizaje MÁS IMPORTANTE

> **La IA no entiende SEGURIDAD a menos que se lo especifiques explícitamente.**

Incluso con el contexto completo, omitió la validación de propiedad porque:
- La IA prioriza "hacer que funcione"
- La seguridad es implícita para humanos, pero no para IA
- Necesitas ser EXPLÍCITO sobre validaciones críticas

**Checklist de seguridad que ahora uso:**
```
Antes de aceptar código de la IA, verificar:
- [ ] ¿Valida permisos del usuario?
- [ ] ¿Escapa inputs del usuario?
- [ ] ¿Usa transacciones donde corresponde?
- [ ] ¿Maneja errores apropiadamente?
```

---

### 🔷 FASE 6: Controladores (Día 2 - [Fecha])

**Tiempo invertido:** [X horas]

#### Prompt Utilizado
```
FASE 6: Controladores REST

Genera:
1. AuthController - POST /auth/register y /auth/login
2. TaskController - CRUD completo en /api/tasks

Especificaciones:
- @RestController y @RequestMapping
- @Valid en todos los @RequestBody
- HTTP status codes apropiados:
  * 201 Created para POST
  * 200 OK para GET/PUT
  * 204 No Content para DELETE
- ResponseEntity<> como tipo de retorno
- JavaDoc con @param, @return, @throws

Ejemplo esperado:
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody TaskRequest request)
```

**¿Por qué fue exitoso?**
- ✅ Especifiqué códigos HTTP exactos (evita usar 200 para todo)
- ✅ Di un ejemplo de firma de método esperada
- ✅ Recordé incluir JavaDoc

#### Resultado

Controllers generados perfectamente en el primer intento. La IA es muy buena con código estructurado y repetitivo como controllers.

---

### 🔷 FASE 7: Frontend Vue.js (Día 3 - [Fecha])

**Tiempo invertido:** [X horas]

#### 🎯 Cambio de Estrategia

Hasta aquí usé GitHub Copilot en modo agente. Para el frontend, decidí:
1. Generar HTML base con Copilot
2. Usar ChatGPT para la lógica Vue.js (porque Copilot a veces se confunde con Vue 3 CDN)

**Prompt para HTML (Copilot):**
```
Genera index.html para TaskManager Pro:

Stack: Vue.js 3 CDN (NO Vite), Bootstrap 5.3, Axios

Estructura:
1. Navbar con logo y botón logout (si authenticated)
2. Login/Register con tabs (si NO authenticated)
3. Dashboard de tareas:
   - Formulario crear tarea
   - Estadísticas (total, pendientes, completadas)
   - Filtros (todas/pendientes/completadas)
   - Grid de cards de tareas
4. Modal para editar tarea

Usar:
- Bootstrap icons para iconografía
- Form validation HTML5
- Bootstrap grid system responsivo
```

**Prompt para Vue.js (ChatGPT):**
```
Genera app.js con Vue.js 3 Composition API para:

Data:
- isAuthenticated, currentUser, tasks, filter ('all'|'pending'|'completed')
- Forms: loginForm, registerForm, taskForm, editForm
- UI state: loading, error

Methods:
- handleLogin() - Llama api.login, guarda token en localStorage
- handleRegister() - Llama api.register
- loadTasks() - GET todas las tareas
- createTask() - POST nueva tarea
- toggleTaskComplete() - PUT para marcar/desmarcar
- editTask() - Abre modal con datos
- updateTask() - PUT actualización
- deleteTask() - DELETE con confirmación
- logout() - Limpia localStorage

Computed:
- filteredTasks - Filtra según this.filter
- taskStats - Calcula total, completed, pending

mounted(): checkAuth() - Verifica si hay token en localStorage
```

#### 🐛 Problema Encontrado #5: Vue.js Options API vs Composition API

**Qué pasó:**
ChatGPT generó código con Options API (el viejo estilo) cuando pedí Composition API:
```javascript
// ❌ Generó (Options API)
export default {
  data() {
    return { ... }
  },
  methods: { ... }
}
```

**Prompt de corrección:**
```
Usa Composition API con <script setup>, no Options API.

Ejemplo:
<script setup>
import { ref, computed, onMounted } from 'vue'

const tasks = ref([])
const filter = ref('all')

const filteredTasks = computed(() => { ... })
</script>
```

**Pero...**
Me di cuenta que para Vue CDN (no build tool), el Composition API con `<script setup>` NO funciona. Necesito Options API.

**Prompt corregido:**
```
Disculpa, estoy usando Vue 3 via CDN (NO Vite), así que SÍ necesito Options API.
Genera app.js con createApp y Options API.
```

#### 💡 Aprendizaje sobre Comunicación con IA

**Errores que cometí:**
1. Pedí Composition API sin aclarar que era Vue CDN
2. Asumí que la IA sabía mi contexto completo

**Lección:** Ser específico sobre el ENTORNO, no solo la tecnología.

#### ✅ Resultado Final Frontend

- HTML semántico y Bootstrap 5
- Vue.js funcionando con CDN
- Axios configurado con interceptors JWT
- UI responsiva y moderna
- Manejo de estados loading/error

**Tiempo frontend:** ~2.5 horas (incluyendo iterations con IA)

---

## 📊 Estadísticas del Proyecto

### Tiempo Total Invertido

| Fase | Tiempo Manual | Tiempo con IA | Ahorro |
|------|---------------|---------------|--------|
| Setup & Configuración | 1 hora | 15 min | 75% |
| Entidades & Repositorios | 2 horas | 30 min | 75% |
| Seguridad JWT | 4 horas | 3 horas | 25% |
| Servicios | 3 horas | 1.5 horas | 50% |
| Controllers | 1.5 horas | 20 min | 78% |
| Frontend | 4 horas | 2.5 horas | 37% |
| **TOTAL** | **15.5 horas** | **8 horas** | **~48%** |

### Líneas de Código Generadas

- **Backend Java:** ~2,500 líneas
- **Frontend (HTML/JS/CSS):** ~800 líneas
- **Configuración:** ~200 líneas
- **TOTAL:** ~3,500 líneas

**Porcentaje generado por IA:** ~85%  
**Porcentaje modificado manualmente:** ~15%

---

## 💡 Ejemplos de Prompts Efectivos vs Inefectivos

### ❌ PROMPT INEFECTIVO
```
Crea una API REST de tareas con Spring Boot y Vue.js
```

**Por qué no funciona:**
- Demasiado vago
- No especifica tecnologías exactas (versiones)
- No da contexto de arquitectura
- No define fase actual

**Resultado esperado:** Código genérico, probablemente con errores o tecnologías desactualizadas.

---

### ✅ PROMPT EFECTIVO
```
Genera TaskServiceImpl.java para Spring Boot 3.4:

Implementa TaskService con estos métodos:
1. createTask(TaskRequest) → TaskResponse
2. getAllTasksForCurrentUser() → List<TaskResponse>
3. getTaskById(Long) → TaskResponse
4. updateTask(Long, TaskRequest) → TaskResponse
5. deleteTask(Long) → void

CRÍTICO - Validación de Seguridad:
- Cada método debe obtener el usuario autenticado de SecurityContext
- Validar que la tarea pertenece al usuario antes de cualquier operación
- Lanzar UnauthorizedException si no tiene permisos

Técnico:
- @Service, @RequiredArgsConstructor, @Slf4j
- @Transactional en métodos que modifican
- Logs en operaciones importantes
- JavaDoc completo
- Métodos helper privados para código repetido
```

**Por qué funciona:**
- ✅ **Tarea específica:** "Genera TaskServiceImpl.java"
- ✅ **Contexto técnico:** Versión, annotations esperadas
- ✅ **Formato:** Lista numerada de métodos
- ✅ **Seguridad explícita:** No asume que la IA lo sabe
- ✅ **Detalles:** Logs, JavaDoc, helpers

**Resultado:** Código de calidad production-ready con mínimas modificaciones.

---

### ✅ PROMPT EFECTIVO - Corrección de Errores
```
❌ ERROR: El código generado usa @Autowired en campos.

Refactoriza a Constructor Injection:
1. Elimina @Autowired de los campos
2. Marca la clase con @RequiredArgsConstructor (Lombok)
3. Marca todos los campos como private final

Ejemplo:
@Service
@RequiredArgsConstructor
public class TaskServiceImpl {
    private final TaskRepository taskRepository;
    private final AccountRepository accountRepository;
    ...
}
```

**Por qué funciona:**
- ✅ Identifica el problema claramente
- ✅ Da la solución específica
- ✅ Incluye ejemplo de código esperado

---

## 🐛 Alucinaciones y Errores Encontrados

### 1. Annotations Inexistentes o No Configuradas

**Frecuencia:** 3 veces  
**Ejemplo:** `@EntityListeners(AuditingEntityListener.class)` sin configurar `@EnableJpaAuditing`

**Solución:** Siempre compilar inmediatamente después de generar código.

---

### 2. Métodos Deprecated

**Frecuencia:** 2 veces  
**Ejemplo:** `authorizeRequests()`, `signWith(String)`

**Causa:** El modelo fue entrenado con versiones antiguas de las librerías.

**Solución:** Especificar versiones exactas en el prompt y revisar warnings del IDE.

---

### 3. Omisión de Validaciones de Seguridad

**Frecuencia:** 1 vez (pero CRÍTICA)  
**Ejemplo:** No validar propiedad de tareas en `deleteTask()`

**Causa:** La IA prioriza funcionalidad sobre seguridad.

**Solución:** Checklist manual de seguridad después de cada generación.

---

### 4. Confusión entre Vue 2 y Vue 3

**Frecuencia:** 1 vez  
**Ejemplo:** Uso de sintaxis de Vue 2 en algunos métodos

**Solución:** Ser MUY específico: "Vue.js 3.3 con CDN (no build tools)"

---

### 5. Inventar Nombres de Métodos de Repositorio

**Frecuencia:** 1 vez  
**Ejemplo:** `findByAccountAndCompleted(Account, Boolean)` - método que NO existe

**Causa:** La IA "asume" que Spring Data genera ese método automáticamente.

**Solución:** Verificar que los métodos query existan en los repositorios generados o crearlos explícitamente.

---

## 🎓 Reflexiones y Aprendizajes Principales

### 1. La IA NO Reemplaza al Desarrollador

**Lo que aprendí:**
La IA es una **herramienta que amplifica tu productividad**, no un reemplazo. Necesitas:
- Entender qué código generar (arquitectura)
- Revisar el código generado (calidad)
- Detectar errores de seguridad (experiencia)
- Tomar decisiones técnicas (contexto del proyecto)

**Analogía:** La IA es como un junior developer muy rápido pero que necesita supervisión constante.

---

### 2. El Contexto es el 80% del Éxito

**Descubrimiento clave:**
Un prompt de 2 líneas con buen contexto > Un prompt de 20 líneas sin contexto.

Crear el archivo `CONTEXTO_AGENTE.md` fue la mejor inversión de tiempo. Una vez que lo tienes:
- La IA genera código consistente
- Menos errores
- Menos iteraciones
- Código que "calza" con el resto del proyecto

**Tiempo creando contexto:** 1 hora  
**Tiempo ahorrado total:** 7+ horas

---

### 3. Iterar es Mejor que "One-Shot"

**Error inicial que cometí:**
Intentar generar todo el backend en un solo prompt masivo.

**Resultado:** Código inconsistente, errores en cascada, difícil de debuggear.

**Approach correcto:**
1. Generar una fase pequeña
2. Compilar y probar
3. Corregir si es necesario
4. Confirmar que funciona
5. Siguiente fase

**Beneficio:** Detectar errores temprano vs. al final cuando es más costoso corregir.

---

### 4. La IA es Excelente para Boilerplate, Regular para Lógica Compleja

**Tareas donde la IA brilló:**
- ✅ Configuración de dependencias
- ✅ Entidades JPA con annotations
- ✅ DTOs y records
- ✅ Controllers REST
- ✅ Código repetitivo

**Tareas donde necesité más supervisión:**
- ⚠️ Lógica de seguridad (JWT, validaciones)
- ⚠️ Transacciones y manejo de errores
- ⚠️ Decisiones de arquitectura
- ⚠️ Optimizaciones de rendimiento

---

### 5. El Lenguaje Importa

**Descubrimiento:**
Prompts en "lenguaje de desarrollador" funcionan mejor que lenguaje natural.

**Ejemplo:**

❌ "Haz que los usuarios no puedan ver tareas de otros"

✅ "Valida que task.getAccount().getId().equals(currentAccount.getId()) antes de cualquier operación en TaskService"

---

### 6. Debuggear Código de IA es una Habilidad Nueva

**Habilidades que desarrollé:**
1. **Leer código rápidamente** - Para detectar errores antes de ejecutar
2. **Compilar frecuentemente** - No esperar a tener todo
3. **Usar logs estratégicamente** - Para entender qué generó la IA
4. **Preguntar "¿por qué?"** - Entender las decisiones de la IA

**Ejemplo de debugging:**
```
La IA generó este código:
[pegar código]

Explica:
1. ¿Por qué usaste Optional.get() en lugar de orElseThrow()?
2. ¿Por qué task.getAccount() podría ser null aquí?
3. ¿Este código es thread-safe?
```

---

### 7. Version Control es MÁS Importante con IA

**Por qué:**
La IA puede "romper" código funcionando al iterar.

**Práctica que adopté:**
```bash
# Después de cada fase exitosa
git add .
git commit -m "FASE X: [descripción] - código generado por IA, validado y funcional"
```

**Beneficio:** Rollback fácil si la IA genera algo que rompe todo.

---

## 🎯 Consejos para Futuros Desarrolladores Usando IA

### 1. Crea un Archivo de Contexto Maestro

No uses ChatGPT/Copilot sin contexto. Invierte 30-60 minutos creando un archivo que documente:
- Stack tecnológico con versiones EXACTAS
- Arquitectura de carpetas
- Convenciones de código (naming, patterns)
- Reglas de negocio
- Consideraciones de seguridad

**Template sugerido:** Usa mi `CONTEXTO_AGENTE.md` como base.

---

### 2. Divide y Conquista

No pidas "crea toda la aplicación". Divide en fases:
1. Setup (5% del código, 20% de la base)
2. Modelos (10%)
3. Seguridad (20%)
4. Lógica (30%)
5. API (15%)
6. Frontend (20%)

Completa cada fase antes de continuar.

---

### 3. Valida Siempre

**Checklist después de cada generación:**
- [ ] ¿Compila sin errores?
- [ ] ¿Compila sin warnings?
- [ ] ¿Compila sin warnings?
- [ ] ¿Los nombres son descriptivos y consistentes?
- [ ] ¿Tiene JavaDoc/comentarios útiles?
- [ ] ¿Maneja errores apropiadamente?
- [ ] ¿Hay validaciones de seguridad?
- [ ] ¿Sigue las convenciones del proyecto?
- [ ] ¿El código es testeable?

**No asumas que porque compila, está bien.**

---

### 4. Aprende a "Hablar IA"

**Vocabulario efectivo:**

| En lugar de... | Usa... |
|----------------|--------|
| "Haz un login" | "Implementa AuthService.login() que autentica con AuthenticationManager y retorna JWT" |
| "Añade seguridad" | "Configura SecurityFilterChain: /auth/** público, /api/** requiere JWT Bearer token" |
| "Mejora el código" | "Refactoriza extrayendo lógica repetida a métodos privados. Aplica DRY principle" |
| "Arregla el error" | "El método X lanza NullPointerException cuando Y es null. Añade validación con Objects.requireNonNull()" |

---

### 5. Mantén un Diario de Prompts

**Guarda tus mejores prompts:**
prompts/
├── setup-proyecto.txt
├── generar-entidad-jpa.txt
├── configurar-jwt.txt
├── crear-service.txt
└── corregir-errores-comunes.txt

**Beneficio:** Reutilizables en futuros proyectos.

---

### 6. No Confíes Ciegamente en "Mejores Prácticas"

La IA puede sugerir patrones complejos innecesarios:
- Patrón Repository sobre Repository (double abstraction)
- Mappers cuando DTOs simples son suficientes
- Configuraciones avanzadas para proyectos pequeños

**Pregunta siempre:** "¿Necesito esto para MI proyecto?"

---

### 7. Testing Manual es Obligatorio

**Workflow recomendado:**
1. Genera código con IA
2. Compila
3. **Prueba manualmente con Postman/Insomnia**
4. Verifica edge cases (null, vacío, unauthorized)
5. Solo entonces continúa

**No asumas que funciona hasta que lo pruebes.**

---

### 8. Cuando la IA se "Atasca", Resetea el Chat

**Señales de que la IA perdió contexto:**
- Repite el mismo error aunque le corrijas
- Genera código inconsistente con lo anterior
- "Olvida" especificaciones que le diste

**Solución:**
Abre un nuevo chat
Copia el CONTEXTO_AGENTE.md completo
Explica brevemente dónde estás:
"He completado FASE 1-3. Estoy en FASE 4: Servicios.
Genera TaskServiceImpl con validación de propiedad..."


---

### 9. Documenta las "Alucinaciones"

Cada vez que la IA invente algo o cometa un error, documéntalo:
```markdownAlucinación #X
Fecha: [fecha]
Contexto: Generando [qué]
Qué pasó: La IA generó [código] usando [método/librería inexistente]
Por qué pasó: [tu hipótesis]
Cómo lo corregí: [prompt de corrección]
Aprendizaje: [qué aprendiste]

**Beneficio:** Construyes un "knowledge base" de errores comunes.

---

### 10. La IA es Mejor Colaborador que Autor

**Approach incorrecto:** "IA, escribe todo mientras yo miro"

**Approach correcto:**Tu: "Genera la estructura básica de TaskService"
IA: [genera código]
Tu: "Ok, pero falta validación de propiedad. Agrega validateTaskOwnership()"
IA: [agrega método]
Tu: "Perfecto. Ahora úsalo en getTaskById() antes del return"
IA: [modifica método]

**Resultado:** Código que realmente refleja tus requerimientos.

---

## 📈 Comparación: Antes vs Después de la Capacitación

### Antes de la Capacitación de IA

**Mi approach con IA:**Prompt: "Crea una API de tareas con Spring Boot"
[IA genera 3000 líneas de código]
[Yo copio todo sin revisar]
[Nada funciona]
[Frustración]
[Termino haciendo todo manual]

**Tiempo total:** 15+ horas de frustración

---

### Después de la Capacitación

**Mi approach mejorado:**Día 1: Crear CONTEXTO_AGENTE.md (1 hora)FASE 1: Setup
Prompt: "Lee CONTEXTO_AGENTE.md. Genera FASE 1: build.gradle, docker-compose"
[Reviso código]
[Compilo]
[Funciona ✓]
[Commit]FASE 2: Entidades
Prompt: "FASE 2: Genera User.java según especificaciones en CONTEXTO"
[Reviso]
[Encuentro error de annotation]
Prompt: "Elimina @EntityListeners, usa solo @CreationTimestamp"
[Corrige]
[Funciona ✓]
[Commit]... (continúo fase por fase)

**Tiempo total:** 8 horas productivas

---

## 🎓 Aplicando Conceptos de la Capacitación

### Los 4 Componentes del Prompt Engineering (según Nicolás Cirulli)

#### 1. **TAREA** - Clara y No Ambigua

**❌ Tarea ambigua:**"Crea los servicios"

**✅ Tarea específica:**"Genera AuthServiceImpl.java que implementa AuthService con métodos:

register(RegisterRequest): AuthResponse
login(LoginRequest): AuthResponse"


---

#### 2. **CONTEXTO** - Lo Más Importante

**❌ Sin contexto:**"Genera TaskService"

**✅ Con contexto:**"Proyecto: Spring Boot 3.4, Spring Security 6, JWT auth
Entidades existentes: User, Account, Task (relación 1:1:N)
SecurityContext contiene username del usuario autenticadoGenera TaskService que:

Obtiene currentAccount del SecurityContext
Valida que task.account == currentAccount
Lanza UnauthorizedException si no coincide"


**Aplicación práctica:**
Crear `CONTEXTO_AGENTE.md` fue literalmente aplicar este principio a escala de proyecto completo.

---

#### 3. **ROL** - Menos Crítico Ahora

**Lo que aprendí:**
Los modelos actuales (GPT-4, Claude) infieren el rol automáticamente del contexto técnico.

**Cuándo SÍ especificar rol:**
- Cuando necesitas un perspective específica: "Actúa como un Security Auditor y revisa este código"
- Cuando el dominio es muy específico: "Actúa como un experto en pagos PCI-DSS"

**Para desarrollo general:** No es necesario. El contexto técnico es suficiente.

---

#### 4. **FORMATO DE SALIDA** - Crítico para Consistencia

**❌ Sin formato:**"Genera el controlador de tareas"

**✅ Con formato:**"Genera TaskController.java:Estructura:

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
Métodos:

POST / → ResponseEntity<TaskResponse>
GET / → ResponseEntity<List<TaskResponse>>
GET /{id} → ResponseEntity<TaskResponse>
PUT /{id} → ResponseEntity<TaskResponse>
DELETE /{id} → ResponseEntity<Void>
Cada método debe tener:

JavaDoc con @param, @return, @throws
@Valid en RequestBody
HTTP status apropiado (@ResponseStatus)


**Resultado:** Código consistente en todos los controladores.

---

### Refactorización y Documentación (Top votado en la capacitación)

**Uso #1: Documentar código existente**Este es mi TaskServiceImpl:
[pegar código]Genera JavaDoc completo para:

La clase (propósito, responsabilidades)
Cada método público (qué hace, parámetros, retorno, excepciones)
Métodos privados helper (breve descripción)
Usa formato JavaDoc estándar con @param, @return, @throws

**Resultado:** JavaDoc profesional en 30 segundos vs 30 minutos manual.

---

**Uso #2: Refactorizar código repetitivo**Este código se repite en 3 métodos de TaskServiceImpl:String username = SecurityContextHolder.getContext()
.getAuthentication()
.getName();Account account = accountRepository.findByUser_Username(username)
.orElseThrow(() -> new UnauthorizedException("Account not found"));Refactoriza extrayendo a un método privado:

Nombre: getCurrentUserAccount()
Retorno: Account
JavaDoc explicando propósito
Reemplaza las 3 ocurrencias con llamadas al método


**Beneficio:** Código DRY aplicado automáticamente.

---

### Búsqueda de Bugs (Uso avanzado)

**Prompt de auditoría:**Actúa como un Security Auditor senior. Revisa este TaskServiceImpl:[pegar código completo]Busca específicamente:

¿Hay operaciones que NO validan propiedad del recurso?
¿Hay posibles NullPointerException?
¿Se usan transacciones donde corresponde?
¿Hay condiciones de carrera (race conditions)?
¿Los errores se manejan apropiadamente?
Para cada issue encontrado, indica:

Línea del problema
Severidad (Critical/High/Medium/Low)
Explicación del riesgo
Código de corrección sugerido


**Resultado:** La IA encontró 2 issues que yo no había visto:
1. Faltaba `@Transactional` en `register()`
2. Posible NPE si `dueDate` es null en `updateTask()`

---

## 🔥 Caso de Uso Real: Debugging con IA

### Problema Encontrado Durante Testing

**Escenario:**
Al actualizar una tarea, obtenía error 500:java.lang.NullPointerException: Cannot invoke "String.isEmpty()" because "description" is null

**Código problemático:**
```java@Override
public TaskResponse updateTask(Long taskId, TaskRequest request) {
// ... validacionestask.setDescription(request.description().trim()); // ❌ NPE si description es null// ... resto del código
}

---

**Prompt de debugging:**Tengo un NullPointerException en TaskServiceImpl.updateTask():Error: Cannot invoke "String.isEmpty()" because "description" is null
Línea: task.setDescription(request.description().trim());TaskRequest permite description null (es opcional).Corrige el método para:

No llamar .trim() si description es null
Si es null, no actualizar el campo (mantener valor actual)
Si es string vacío, guardar null en la DB
Aplicar mismo patrón a dueDate (también opcional)
Usa Optional o ternario, lo que sea más clean.

**Solución generada por IA:**
```java@Override
public TaskResponse updateTask(Long taskId, TaskRequest request) {
Account account = getCurrentUserAccount();Task task = taskRepository.findById(taskId)
    .orElseThrow(() -> new ResourceNotFoundException("Task not found"));validateTaskOwnership(task, account);// Actualizar solo campos no-null
task.setTitle(request.title());if (request.description() != null) {
    String trimmed = request.description().trim();
    task.setDescription(trimmed.isEmpty() ? null : trimmed);
}if (request.completed() != null) {
    task.setCompleted(request.completed());
}if (request.dueDate() != null) {
    task.setDueDate(request.dueDate());
}task = taskRepository.save(task);return mapToResponse(task);
}

**Resultado:** Bug corregido + código más robusto + patrón aplicable a otros métodos.

**Tiempo de resolución:** 5 minutos (vs 30+ minutos investigando manualmente)

---

## 📝 Plantillas de Prompts Reutilizables

### Template 1: Generar Entidad JPAGenera la entidad [NombreEntidad].java para Spring Boot 3.4:Campos:

[campo1]: [tipo] - [restricciones]
[campo2]: [tipo] - [restricciones]
...
Relaciones:

[tipo de relación] con [otra entidad]
Especificaciones técnicas:

@Entity, @Table(name = "[nombre_tabla]")
Lombok: @Data, @NoArgsConstructor, @AllArgsConstructor, @Builder
Validaciones: @NotNull, @Size, @Email según corresponda
Timestamps: @CreationTimestamp, @UpdateTimestamp
Índices: @Index en [campos]
JavaDoc completo
Ejemplo de campo:
@Column(nullable = false, length = 100)
@NotBlank(message = "[Mensaje]")
private String [campo];

---

### Template 2: Generar Service ImplementationGenera [NombreService]Impl.java que implementa [NombreService]:Dependencias a inyectar:

[Repository1] [nombre1]
[Repository2] [nombre2]
Métodos a implementar:

metodo1 → [return type]
Lógica: [descripción breve]

metodo2 → [return type]
Lógica: [descripción breve]
Consideraciones:

@Service, @RequiredArgsConstructor, @Slf4j, @Transactional
Logs en operaciones críticas (log.info, log.error)
Manejo de errores con excepciones personalizadas
JavaDoc completo con @param, @return, @throws
Métodos privados helper para lógica reutilizable


---

### Template 3: Corregir Error❌ ERROR: [descripción del error]Mensaje de error:
[copiar mensaje completo]Código actual:
[pegar código con problema]Contexto:
[explicar qué intentabas hacer]Corrige el código para:

[objetivo 1]
[objetivo 2]
[objetivo 3]
Explica qué causó el error y por qué tu solución lo resuelve.

---

### Template 4: RefactorizarEste código tiene [problema: repetición/complejidad/acoplamiento]:[pegar código]Refactoriza aplicando:

[Principio SOLID o patrón específico]
Extraer métodos privados para [X]
Renombrar variables para mayor claridad
[Otras mejoras]
Mantén la funcionalidad exacta, solo mejora la estructura.

---

### Template 5: DocumentarGenera JavaDoc profesional para esta clase/método:[pegar código sin JavaDoc]El JavaDoc debe incluir:

Descripción clara del propósito
@param para cada parámetro (qué es, restricciones)
@return qué retorna y en qué condiciones
@throws qué excepciones lanza y cuándo
@author [tu nombre]
@version 1.0
Ejemplos de uso si es un método complejo
Usa español técnico profesional.

---

## 🎯 Conclusiones Finales

### ¿La IA reemplazará a los desarrolladores?

**Mi respuesta después de este proyecto: NO.**

**Lo que la IA hace bien:**
- ✅ Generar código boilerplate repetitivo
- ✅ Aplicar patrones conocidos
- ✅ Sugerir mejores prácticas comunes
- ✅ Encontrar errores de sintaxis
- ✅ Documentar código existente
- ✅ Traducir entre tecnologías similares

**Lo que la IA NO puede hacer (todavía):**
- ❌ Entender requerimientos ambiguos del cliente
- ❌ Tomar decisiones de arquitectura considerando trade-offs
- ❌ Detectar problemas de seguridad sutiles
- ❌ Entender el contexto del negocio
- ❌ Optimizar rendimiento para casos específicos
- ❌ Mantener coherencia en proyectos grandes sin guía
- ❌ Innovar o proponer soluciones creativas

---

### ¿Qué tipo de desarrollador se beneficia más de IA?

**1. Desarrolladores experimentados (Senior+)**
- Saben QUÉ pedir a la IA
- Detectan errores rápidamente
- Pueden validar la calidad del código generado
- Usan IA para amplificar productividad

**2. Desarrolladores en aprendizaje (Junior/Mid)**
- Aprenden de los patrones que sugiere la IA
- Aceleran curva de aprendizaje
- PERO deben ser cuidadosos de no copiar sin entender

**3. ¿Principiantes absolutos?**
- ⚠️ PELIGRO: Pueden copiar código que no entienden
- ⚠️ No desarrollan habilidades fundamentales
- ⚠️ No pueden detectar errores

**Recomendación:** Aprender fundamentos PRIMERO, luego usar IA como amplificador.

---

### Habilidades que se volvieron MÁS importantes

1. **Code Review** - Leer y evaluar código rápidamente
2. **Arquitectura** - Diseñar antes de generar
3. **Comunicación** - Prompt engineering ES comunicación
4. **Debugging** - Encontrar errores en código que no escribiste
5. **Seguridad** - La IA no la prioriza por defecto
6. **Testing** - Validar que el código realmente funciona

---

### Mi nuevo Workflow de Desarrollo con IA
PLANIFICAR (sin IA)
├─ Analizar requerimientos
├─ Diseñar arquitectura
├─ Dividir en fases
└─ Crear archivo de contexto

GENERAR (con IA)
├─ Prompt específico para fase actual
├─ Revisar código generado
├─ Compilar inmediatamente
└─ Probar manualmente

VALIDAR (humano)
├─ ¿Compila sin warnings?
├─ ¿Es seguro?
├─ ¿Sigue convenciones?
├─ ¿Es mantenible?
└─ ¿Funciona en edge cases?

ITERAR (con IA si es necesario)
├─ Corregir errores encontrados
├─ Refactorizar si es necesario
└─ Documentar cambios

COMMIT y SIGUIENTE FASE


---

### El Futuro: ¿Cómo me preparo?

**Skills a desarrollar:**
1. **Prompt Engineering** - Va a ser una habilidad core
2. **Arquitectura de Software** - La IA no diseña sistemas complejos
3. **Seguridad** - Critical thinking que la IA no tiene
4. **Soft Skills** - Entender necesidades del negocio
5. **Especialización** - Dominar un nicho que la IA no puede generalizar

**Herramientas a dominar:**
- GitHub Copilot / Cursor / Windsurf
- Claude / GPT-4 para consultas complejas
- Herramientas de análisis de código (SonarQube + IA)

---

## 🙏 Agradecimientos

**Nicolás Cirulli** - Por la excelente capacitación que cambió mi forma de trabajar con IA. Los conceptos de Tarea-Contexto-Formato fueron game-changers.

**MindHub** - Por organizar la capacitación y fomentar el aprendizaje continuo.

**Comunidad de Desarrollo** - Por compartir experiencias y mejores prácticas con IA.

---

## 📚 Recursos Recomendados

### Documentación Oficial
- [Spring Boot 3 Docs](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Spring Security 6](https://docs.spring.io/spring-security/reference/index.html)
- [Vue.js 3 Guide](https://vuejs.org/guide/introduction.html)
- [JWT Introduction](https://jwt.io/introduction)

### Prompt Engineering
- [OpenAI Prompt Engineering Guide](https://platform.openai.com/docs/guides/prompt-engineering)
- [Anthropic Prompt Library](https://docs.anthropic.com/claude/prompt-library)
- [Learn Prompting](https://learnprompting.org/)

### Clean Code & Best Practices
- "Clean Code" - Robert C. Martin
- "Effective Java" - Joshua Bloch
- [Spring Best Practices](https://spring.io/guides)

---

## 📊 Métricas Finales del Proyecto

| Métrica | Valor |
|---------|-------|
| Líneas de código total | ~3,500 |
| Código generado por IA | ~85% |
| Código modificado manualmente | ~15% |
| Tiempo total desarrollo | 8 horas |
| Tiempo estimado sin IA | 15+ horas |
| Ahorro de tiempo | ~48% |
| Bugs encontrados | 5 |
| Bugs causados por IA | 4 |
| Bugs causados por humano | 1 |
| Prompts totales usados | ~35 |
| Iteraciones de corrección | 8 |
| Commits en Git | 12 |
| Funcionalidad completada | 100% |

---

## ✅ Checklist Final - Proyecto Completado

### Backend
- [x] Spring Boot 3.4 configurado
- [x] MySQL con Docker funcionando
- [x] Entidades JPA con relaciones correctas
- [x] Repositorios Spring Data JPA
- [x] Seguridad JWT completa
- [x] CORS configurado
- [x] Servicios con lógica de negocio
- [x] Controladores REST
- [x] Manejo global de excepciones
- [x] Validaciones Bean Validation
- [x] JavaDoc completo
- [x] Logs apropiados

### Frontend
- [x] HTML semántico
- [x] Bootstrap 5 responsivo
- [x] Vue.js 3 funcionando
- [x] Axios con interceptors JWT
- [x] Login/Register funcional
- [x] CRUD de tareas completo
- [x] Filtros de tareas
- [x] Estadísticas en tiempo real
- [x] Manejo de estados loading/error
- [x] UI/UX intuitiva

### Seguridad
- [x] Contraseñas encriptadas (BCrypt)
- [x] JWT generación y validación
- [x] Aislamiento de datos por usuario
- [x] Validación de propiedad en todos los endpoints
- [x] Endpoints públicos/privados configurados
- [x] CORS restrictivo

### Calidad de Código
- [x] Clean Code aplicado
- [x] Principios SOLID
- [x] DRY (No repetición)
- [x] Nombres descriptivos
- [x] Métodos pequeños y cohesivos
- [x] Manejo apropiado de errores
- [x] Transacciones donde corresponde

### Documentación
- [x] README.md completo
- [x] CONTEXTO_AGENTE.md detallado
- [x] DIARIO_DESARROLLO.md (este archivo)
- [x] JavaDoc en todo el código
- [x] Comentarios útiles (no obvios)

### Testing Manual Completado
- [x] Registro de usuario nuevo
- [x] Login con credenciales válidas
- [x] Login con credenciales inválidas (falla apropiadamente)
- [x] Crear tarea
- [x] Listar tareas propias
- [x] Intentar acceder a tarea ajena (403 Forbidden)
- [x] Actualizar tarea propia
- [x] Marcar tarea como completada
- [x] Eliminar tarea propia
- [x] Filtros de tareas (todas/pendientes/completadas)
- [x] Logout y limpieza de sesión
- [x] UI responsiva en móvil

---

## 🎓 Reflexión Personal Final

Cuando empecé este desafío, pensaba que usar IA era simplemente "pedirle que haga todo el proyecto".

**Lo que realmente aprendí:**

La IA no es un botón mágico. Es una **herramienta poderosa que amplifica tus habilidades** si sabes usarla correctamente.

Los mejores desarrolladores del futuro no serán los que escriben más código, sino los que:
1. **Diseñan mejores sistemas** (arquitectura)
2. **Comunican mejor sus intenciones** (prompting)
3. **Validan críticamente** lo generado (code review)
4. **Entienden profundamente** la tecnología (no solo copian)

Este proyecto me demostró que **puedo ser 2x más productivo** usando IA, pero solo porque:
- Entiendo Spring Boot y puedo validar el código generado
- Sé qué preguntar y cómo dividir el problema
- Puedo detectar errores de seguridad que la IA omite
- Tengo el criterio para decidir cuándo aceptar o rechazar sugerencias

**Para desarrolladores junior:** No usen IA para evitar aprender. Úsenla para aprender MÁS RÁPIDO viendo buenos ejemplos de código.

**Para desarrolladores senior:** La IA no es una amenaza. Es una herramienta que nos permite enfocarnos en problemas más interesantes que escribir boilerplate.

---

## 📧 Contacto y Feedback

**Desarrollador:** Iván Andrés Castillo Iligaray  
**Email:** iacastillo.ili2@gmail.com  
**GitHub:** [@tu-usuario]  
**LinkedIn:** [tu-perfil]

**¿Feedback sobre este diario?**
Si encontraste útil este documento o tienes sugerencias, ¡contáctame! Estoy siempre buscando mejorar mi workflow con IA.

---

**Fecha de última actualización:** [Fecha]  
**Versión del documento:** 1.0  
**Proyecto:** TaskManager Pro  
**Desafío:** Capacitación IA y Prompt Engineering - MindHub

---

_"La mejor manera de predecir el futuro es crearlo. La IA es solo una herramienta más en nuestra caja de herramientas."_