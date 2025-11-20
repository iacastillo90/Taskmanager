# TaskManager Pro - Instrucciones de Ejecución

## 📋 Descripción General

**TaskManager Pro** es una aplicación web completa de gestión de tareas con:
- Backend: Spring Boot 3.4.1 (REST API)
- Frontend: Vue.js 3 (SPA)
- Base de datos: MySQL 8.0
- Autenticación: JWT

## 🛠️ Requisitos Previos

- **Java 21+** instalado y en PATH
- **Gradle 8.x** (incluido con el proyecto vía wrapper)
- **MySQL 8.0** (opcional si se usa BD en memoria)
- **Docker y Docker Compose** (opcional)

## 🚀 Opción 1: Ejecución con Docker (Recomendado)

### Paso 1: Construir la aplicación

```powershell
cd c:\Users\milig\OneDrive\Desktop\Portafolio\taskmanager-pro\taskmanager-pro
.\gradlew.bat build -x test
```

### Paso 2: Iniciar MySQL con Docker Compose

```powershell
docker-compose up -d
```

**Salida esperada:**
```
[+] Running 2/2
 ✔ Network taskmanager-pro_default  Created
 ✔ Container taskmanager-pro-mysql-1  Started
```

**Verificar estado de MySQL:**
```powershell
docker-compose logs mysql
```

Esperar hasta ver: `ready for connections`

### Paso 3: Ejecutar la aplicación

```powershell
java -jar build\libs\taskmanager-pro-1.0.0.jar
```

**Salida esperada:**
```
2025-11-20 14:30:25 - INFO  - TaskmanagerProApplication - Started TaskmanagerProApplication in X.XXX seconds
```

### Paso 4: Acceder a la aplicación

Abrir navegador: **http://localhost:8080**

## 🚀 Opción 2: Ejecución con Gradle

### Paso 1: Instalar/Iniciar MySQL

Si MySQL no está en Docker:

**Windows - Con MySQL instalado localmente:**
```powershell
# Iniciar servicio MySQL
net start MySQL80
```

**Verificar conexión:**
```powershell
mysql -u root -p
# Usar password configurado en application.properties
```

### Paso 2: Crear base de datos

```sql
CREATE DATABASE taskmanager_pro;
```

### Paso 3: Ejecutar con Gradle

```powershell
.\gradlew.bat bootRun
```

## 🔑 Credenciales de Prueba

### Base de Datos MySQL
- **Host:** localhost:3306
- **Database:** taskmanager_pro
- **User:** root
- **Password:** root (cambiar en production)

### JWT
- **Secret:** tu_secret_jwt_muy_seguro_con_mas_de_256_bits_aqui_puedes_poner_lo_que_quieras
- **Expiration:** 24 horas
- **Algorithm:** HS256

## 📱 Flujo de Uso

### 1. Registrarse
```
POST http://localhost:8080/auth/register
Content-Type: application/json

{
    "username": "usuario123",
    "email": "usuario@example.com",
    "fullName": "Usuario Ejemplo",
    "password": "password123"
}
```

### 2. Login
```
POST http://localhost:8080/auth/login
Content-Type: application/json

{
    "username": "usuario123",
    "password": "password123"
}

# Respuesta:
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "username": "usuario123",
    "email": "usuario@example.com",
    "fullName": "Usuario Ejemplo",
    "role": "ROLE_USER",
    "expiresAt": "2025-11-21T14:30:00Z"
}
```

### 3. Crear Tarea
```
POST http://localhost:8080/api/tasks
Authorization: Bearer <token>
Content-Type: application/json

{
    "title": "Mi primera tarea",
    "description": "Descripción opcional",
    "dueDate": "2025-11-25T18:00:00",
    "completed": false
}
```

### 4. Listar Tareas
```
GET http://localhost:8080/api/tasks
Authorization: Bearer <token>
```

### 5. Endpoints Disponibles

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | /auth/register | Registrar usuario |
| POST | /auth/login | Autenticarse |
| GET | /api/tasks | Obtener todas las tareas |
| GET | /api/tasks/{id} | Obtener tarea específica |
| POST | /api/tasks | Crear nueva tarea |
| PUT | /api/tasks/{id} | Actualizar tarea |
| DELETE | /api/tasks/{id} | Eliminar tarea |
| PUT | /api/tasks/{id}/complete | Marcar como completada |
| GET | /api/tasks/completed | Obtener tareas completadas |
| GET | /api/tasks/pending | Obtener tareas pendientes |

## 🛑 Detener la Aplicación

### Con Docker:
```powershell
# Detener contenedores
docker-compose down

# Eliminar volúmenes (limpiar BD)
docker-compose down -v
```

### Sin Docker:
```
Presionar Ctrl+C en la terminal
```

## 📊 Estructura del Proyecto

```
taskmanager-pro/
├── src/
│   ├── main/
│   │   ├── java/com/ivan/taskmanager/
│   │   │   ├── TaskmanagerProApplication.java
│   │   │   ├── config/          (Spring Security, CORS)
│   │   │   ├── controller/      (REST endpoints)
│   │   │   ├── dto/             (Request/Response objects)
│   │   │   ├── exception/       (Error handling)
│   │   │   ├── model/           (JPA entities)
│   │   │   ├── repository/      (Data access)
│   │   │   ├── security/        (JWT, auth)
│   │   │   └── service/         (Business logic)
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/          (Frontend)
│   │           ├── index.html
│   │           ├── js/          (api.js, app.js)
│   │           └── css/         (styles.css)
│   └── test/
├── build.gradle
├── docker-compose.yml
└── gradlew / gradlew.bat
```

## 🔍 Troubleshooting

### Error: "Unable to connect to MySQL"
- **Solución 1:** Verificar que MySQL está corriendo: `docker-compose ps`
- **Solución 2:** Revisar credenciales en `application.properties`
- **Solución 3:** Crear base de datos manualmente:
  ```sql
  CREATE DATABASE taskmanager_pro;
  ```

### Error: "Port 8080 is already in use"
```powershell
# Encontrar proceso usando puerto 8080
netstat -ano | findstr :8080

# Terminar proceso
taskkill /PID <PID> /F

# O cambiar puerto en application.properties
# server.port=8081
```

### Error: "Port 3306 is already in use"
```powershell
docker-compose down
# Esperar 30 segundos
docker-compose up -d
```

### Páginas estáticas no cargan (CSS/JS)
- Verificar que archivos existen en: `src/main/resources/static/`
- Limpiar caché del navegador: **Ctrl+Shift+Delete**
- Hard refresh: **Ctrl+Shift+R**

## 📝 Variables de Configuración

Editar `src/main/resources/application.properties`:

```properties
# Servidor
server.port=8080

# MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/taskmanager_pro
spring.datasource.username=root
spring.datasource.password=root

# JPA
spring.jpa.hibernate.ddl-auto=update

# JWT
jwt.secret=tu_secret_jwt_muy_seguro_con_mas_de_256_bits_aqui_puedes_poner_lo_que_quieras
jwt.expiration=86400000

# Logging
logging.level.com.ivan.taskmanager=DEBUG
```

## 🧪 Testing de la API

### Con Postman:

1. **Registrar usuario:**
   - Método: POST
   - URL: `http://localhost:8080/auth/register`
   - Headers: `Content-Type: application/json`
   - Body:
     ```json
     {
         "username": "testuser",
         "email": "test@example.com",
         "fullName": "Test User",
         "password": "test123456"
     }
     ```

2. **Copiar token de respuesta**

3. **Crear tarea:**
   - Método: POST
   - URL: `http://localhost:8080/api/tasks`
   - Headers:
     - `Content-Type: application/json`
     - `Authorization: Bearer <token_copiado>`
   - Body:
     ```json
     {
         "title": "Completar proyecto",
         "description": "Terminar todas las features",
         "dueDate": "2025-11-30T23:59:59"
     }
     ```

## 🎨 Tecnologías Utilizadas

| Componente | Tecnología | Versión |
|------------|-----------|---------|
| Backend | Spring Boot | 3.4.1 |
| Framework | Spring Security | 6.x |
| ORM | Hibernate/JPA | 6.x |
| Auth | JWT (jjwt) | 0.12.3 |
| Build | Gradle | 8.x |
| BD | MySQL | 8.0 |
| Frontend | Vue.js | 3.x (CDN) |
| HTTP | Axios | Latest |
| UI | Bootstrap | 5.3 |
| Java | OpenJDK | 21 |

## 📞 Soporte

Para reportar problemas o sugerencias:
1. Revisar logs en consola
2. Verificar `build/reports/problems/problems-report.html`
3. Consultar esta documentación

## ✅ Checklist de Implementación

- [x] Backend Spring Boot con REST API
- [x] Autenticación JWT
- [x] Seguridad Spring Security 6
- [x] Validación de datos
- [x] Manejo de excepciones global
- [x] Frontend Vue.js 3
- [x] Cliente HTTP con Axios
- [x] Interfaz responsiva Bootstrap 5
- [x] Docker Compose para MySQL
- [x] Documentación completa

---

**Versión:** 1.0.0  
**Autor:** Full Stack Developer  
**Fecha:** 2025-11-20
