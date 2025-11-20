# 🚀 TaskManager Pro - API REST + Frontend

> Sistema completo de gestión de tareas con autenticación JWT, Spring Boot y Vue.js

[![Java](https://img.shields.io/badge/Java-25-orange)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4-brightgreen)](https://spring.io/projects/spring-boot)
[![Vue.js](https://img.shields.io/badge/Vue.js-3-blue)](https://vuejs.org/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/license-MIT-green)](LICENSE)

## 📋 Descripción

**TaskManager Pro** es una aplicación Full Stack de gestión de tareas que implementa:

- ✅ **Backend robusto** con Spring Boot 3.4 y Spring Security 6
- ✅ **Autenticación JWT** stateless y segura
- ✅ **Frontend moderno** con Vue.js 3 y Bootstrap 5
- ✅ **Base de datos** MySQL containerizada con Docker
- ✅ **Arquitectura en capas** siguiendo principios SOLID y Clean Code
- ✅ **Documentación completa** con JavaDoc

### 🎯 Características Principales

- **Gestión de Tareas (CRUD completo)**
    - Crear, listar, actualizar y eliminar tareas
    - Marcar tareas como completadas
    - Filtrar por estado y fecha

- **Sistema de Usuarios**
    - Registro e inicio de sesión
    - Autenticación con JWT
    - Aislamiento de datos (cada usuario solo ve sus tareas)

- **Seguridad**
    - Contraseñas encriptadas con BCrypt
    - Tokens JWT con expiración
    - Validación de permisos en cada operación

## 🛠️ Stack Tecnológico

### Backend
- **Java 25** - Lenguaje de programación
- **Spring Boot 3.4.x** - Framework principal
- **Spring Security 6** - Autenticación y autorización
- **Spring Data JPA** - ORM (Hibernate)
- **MySQL 8.0** - Base de datos
- **Gradle** - Gestión de dependencias
- **JWT (jjwt)** - Tokens de autenticación
- **Lombok** - Reducción de boilerplate

### Frontend
- **Vue.js 3** (CDN) - Framework reactivo
- **Bootstrap 5** - Diseño responsivo
- **Axios** - Cliente HTTP
- **JavaScript ES6+** - Lógica del cliente

### DevOps
- **Docker & Docker Compose** - Containerización
- **MySQL Container** - Base de datos

## 📁 Estructura del Proyecto
```
taskmanager-pro/
├── src/
│   ├── main/
│   │   ├── java/com/ivan/taskmanager/
│   │   │   ├── config/              # Configuración (CORS, Beans)
│   │   │   ├── controller/          # Controladores REST
│   │   │   │   ├── AuthController.java
│   │   │   │   └── TaskController.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── request/
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   ├── RegisterRequest.java
│   │   │   │   │   └── TaskRequest.java
│   │   │   │   └── response/
│   │   │   │       ├── AuthResponse.java
│   │   │   │       └── TaskResponse.java
│   │   │   ├── model/               # Entidades JPA
│   │   │   │   ├── User.java
│   │   │   │   ├── Account.java
│   │   │   │   └── Task.java
│   │   │   ├── repository/          # Repositorios Spring Data
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── AccountRepository.java
│   │   │   │   └── TaskRepository.java
│   │   │   ├── security/            # Seguridad JWT
│   │   │   │   ├── JwtAuthenticationFilter.java
│   │   │   │   ├── JwtTokenProvider.java
│   │   │   │   ├── CustomUserDetailsService.java
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── service/             # Lógica de negocio
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── TaskService.java
│   │   │   │   └── impl/
│   │   │   └── exception/           # Manejo de excepciones
│   │   │       ├── ResourceNotFoundException.java
│   │   │       └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       ├── static/              # Frontend
│   │       │   ├── css/
│   │       │   │   └── styles.css
│   │       │   ├── js/
│   │       │   │   ├── app.js       # Lógica Vue.js
│   │       │   │   └── api.js       # Cliente API
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/                        # Tests unitarios
├── build.gradle                     # Configuración Gradle
├── docker-compose.yml               # Docker Compose para MySQL
├── CONTEXTO_AGENTE.md              # Instrucciones para IA
├── DIARIO_DESARROLLO.md            # Diario de desarrollo con IA
└── README.md                        # Este archivo
```

## 🚀 Instalación y Ejecución

### Prerrequisitos
```bash
- Java 25 (JDK)
- Docker y Docker Compose
- Gradle 8.x (o usar el wrapper incluido)
```

### Paso 1: Clonar el Repositorio
```bash
git clone https://github.com/tu-usuario/taskmanager-pro.git
cd taskmanager-pro
```

### Paso 2: Levantar la Base de Datos (MySQL con Docker)
```bash
docker-compose up -d
```

Esto iniciará MySQL en el puerto `3306` con las credenciales configuradas.

### Paso 3: Configurar Variables de Entorno (Opcional)

Puedes editar `src/main/resources/application.properties`:
```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager_db
spring.datasource.username=root
spring.datasource.password=root123

# JWT Secret (cambiar en producción)
jwt.secret=tu-secret-key-super-segura-de-al-menos-256-bits
jwt.expiration=86400000
```

### Paso 4: Compilar y Ejecutar
```bash
# Con Gradle Wrapper (recomendado)
./gradlew bootRun

# O si tienes Gradle instalado globalmente
gradle bootRun
```

La aplicación estará disponible en: **http://localhost:8080**

### Paso 5: Acceder al Frontend

Abre tu navegador en: **http://localhost:8080**

## 📡 Endpoints de la API

### Autenticación

#### Registro
```http
POST /auth/register
Content-Type: application/json

{
  "username": "usuario123",
  "password": "password123",
  "fullName": "Juan Pérez",
  "email": "juan@example.com"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "username": "usuario123",
  "fullName": "Juan Pérez"
}
```

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "username": "usuario123",
  "password": "password123"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIs...",
  "username": "usuario123",
  "fullName": "Juan Pérez"
}
```

### Tareas (Requieren Autenticación)

Todos los endpoints de tareas requieren el header:
```
Authorization: Bearer {tu-token-jwt}
```

#### Crear Tarea
```http
POST /api/tasks
Content-Type: application/json
Authorization: Bearer {token}

{
  "title": "Completar proyecto",
  "description": "Finalizar el backend de la API",
  "dueDate": "2024-12-31T23:59:59"
}
```

#### Listar Todas las Tareas del Usuario
```http
GET /api/tasks
Authorization: Bearer {token}
```

#### Obtener Tarea por ID
```http
GET /api/tasks/{id}
Authorization: Bearer {token}
```

#### Actualizar Tarea
```http
PUT /api/tasks/{id}
Content-Type: application/json
Authorization: Bearer {token}

{
  "title": "Tarea actualizada",
  "description": "Nueva descripción",
  "completed": true,
  "dueDate": "2024-12-31T23:59:59"
}
```

#### Eliminar Tarea
```http
DELETE /api/tasks/{id}
Authorization: Bearer {token}
```

## 🧪 Testing
```bash
# Ejecutar todos los tests
./gradlew test

# Ver reporte de cobertura
./gradlew jacocoTestReport
```

## 📚 Documentación Adicional

- **JavaDoc completo** en todas las clases
- **Diario de desarrollo con IA** en `DIARIO_DESARROLLO.md`
- **Contexto para agentes IA** en `CONTEXTO_AGENTE.md`

## 🤝 Contribución

Este proyecto fue desarrollado como parte del desafío práctico de la capacitación de IA y Prompt Engineering.

### Herramientas Utilizadas

- **IDE:** IntelliJ IDEA / VS Code
- **Asistente IA:** GitHub Copilot
- **Modelo:** GPT-4 / Claude Sonnet

## 📄 Licencia

MIT License - Ver [LICENSE](LICENSE) para más detalles.

## 👨‍💻 Autor

**Iván Andrés Castillo Iligaray**
- Email: iacastillo.ili2@gmail.com
- LinkedIn: https://www.linkedin.com/in/iv%C3%A1n-castillo-iligaray-03b25b243/
- GitHub: https://github.com/iacastillo90

---

⭐ Si este proyecto te fue útil, considera darle una estrella en GitHub!