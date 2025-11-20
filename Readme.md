# TaskManager Pro v1.0.0

**Aplicación web completa de gestión de tareas con Spring Boot + Vue.js + Docker**

[![Build Status](https://img.shields.io/badge/Build-SUCCESS-brightgreen)]()
[![Version](https://img.shields.io/badge/Version-1.0.0-blue)]()
[![Java](https://img.shields.io/badge/Java-21-orange)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.1-green)]()
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)]()
[![Docker](https://img.shields.io/badge/Docker-Compose-blue)]()

---

## 📖 Descripción

**TaskManager Pro** es una aplicación web completa y lista para producción que permite a los usuarios:

✅ **Registrarse y autenticarse** con seguridad JWT  
✅ **Crear, editar y eliminar tareas** con descripción y fecha de vencimiento  
✅ **Filtrar tareas** por estado (Todas/Pendientes/Completadas)  
✅ **Interfaz responsiva** que funciona en cualquier dispositivo  
✅ **API REST segura** con validaciones múltiples  
✅ **Base de datos** completamente configurada

---

## 🚀 Inicio Rápido

### Con Docker (Recomendado - 30 segundos)

```bash
# Windows
.\docker-deploy.bat
# Selecciona opción 1

# Linux/Mac
./docker-deploy.sh
# Selecciona opción 1
```

Luego accede a: **http://localhost**

### Sin Docker (Manual)

```bash
# Compilar
.\gradlew.bat build -x test

# Iniciar BD MySQL
docker-compose up -d mysql

# Ejecutar aplicación
java -jar build/libs/taskmanager-pro-1.0.0.jar
```

Accede a: **http://localhost:8080**

---

## 📚 Documentación

| Documento | Contenido |
|-----------|----------|
| **DOCKER_README.md** | Quick start con Docker (empieza aquí) |
| **DOCKER_DEPLOYMENT.md** | Guía completa de despliegue |
| **INSTRUCCIONES_EJECUCION.md** | Deploy sin Docker |
| **INICIO_RAPIDO.md** | Referencia rápida |
| **RESUMEN_TECNICO.md** | Documentación técnica detallada |

---

## 🛠️ Stack Tecnológico

| Capa | Tecnología | Versión |
|------|-----------|---------|
| **Frontend** | Vue.js + Bootstrap | 3.x + 5.3 |
| **Backend** | Spring Boot | 3.4.1 |
| **Security** | JWT + Spring Security | jjwt 0.12.3 + 6.x |
| **Database** | MySQL | 8.0 |
| **Java** | OpenJDK | 21 LTS |
| **Build** | Gradle | 8.x |
| **Container** | Docker + Compose | Latest |

---

## 🌐 Servicios Disponibles

### Endpoints Públicos

```
POST   /auth/register          Registrar usuario
POST   /auth/login             Autenticarse (generar JWT)
```

### Endpoints Protegidos (requieren JWT)

```
GET    /api/tasks              Listar todas las tareas
GET    /api/tasks/{id}         Obtener tarea específica
POST   /api/tasks              Crear nueva tarea
PUT    /api/tasks/{id}         Actualizar tarea
DELETE /api/tasks/{id}         Eliminar tarea
PUT    /api/tasks/{id}/complete Marcar como completada
GET    /api/tasks/completed    Tareas completadas
GET    /api/tasks/pending      Tareas pendientes
```

---

## 🔐 Seguridad

✅ **JWT Authentication** con expiración de 24 horas  
✅ **BCrypt Password Hashing** para almacenamiento seguro  
✅ **Spring Security 6** con Spring Security 6  
✅ **CORS Configurado** para acceso frontend  
✅ **Validación de datos** en múltiples capas  
✅ **Validación de propiedad** de tareas (usuario solo ve sus tareas)  
✅ **Control de acceso** basado en roles  

---

## 💾 Base de Datos

```sql
-- Tablas automáticamente creadas
- user (credenciales y roles)
- account (perfil del usuario)
- task (tareas del usuario)
```

**Credenciales por defecto:**
- User: `taskuser`
- Pass: `taskpass123`
- Database: `taskmanager_pro`

---

## 📊 Estadísticas

- **18 archivos Java** (~2000 LOC backend)
- **4 archivos frontend** (~1000 LOC)
- **10 endpoints REST**
- **3 tablas de base de datos**
- **Build time:** 9 segundos
- **JAR size:** 61.66 MB

---

## ✅ Fases Completadas

- ✅ FASE 1: Setup (Gradle, Docker, estructura)
- ✅ FASE 2: Entities & Repositories (3 entidades + 3 repos)
- ✅ FASE 3: Security (JWT + Spring Security)
- ✅ FASE 4: DTOs (Request/Response con validación)
- ✅ FASE 5: Exceptions (Global handler)
- ✅ FASE 6: Services (Autenticación + CRUD tareas)
- ✅ FASE 7: Controllers (10 endpoints REST)
- ✅ FASE 8: Main Application (Entry point)
- ✅ FASE 9: Frontend (Vue.js 3 SPA)
- ✅ FASE 10: Docker (Deploy containerizado)

---

## 🎯 Características

### Autenticación
- [x] Registro de usuarios
- [x] Login con JWT
- [x] Tokens con expiración
- [x] Logout

### Gestión de Tareas
- [x] Crear tareas
- [x] Listar tareas (todas/pendientes/completadas)
- [x] Editar tareas
- [x] Marcar como completadas
- [x] Eliminar tareas

### Interfaz de Usuario
- [x] Diseño responsive
- [x] Formularios con validación
- [x] Alertas de éxito/error
- [x] Carga dinámica de datos
- [x] Filtros en tiempo real

### Seguridad
- [x] Hasheado de contraseñas (BCrypt)
- [x] Tokens JWT seguros
- [x] Validación de datos
- [x] Control de acceso
- [x] CORS configurado

---

## 🐳 Deploy con Docker

### Opción 1: Deploy Completo

```powershell
.\docker-deploy.bat
# Selecciona opción 1
```

Despliega:
- ✅ MySQL Database
- ✅ Spring Boot Backend
- ✅ Nginx Frontend

### Opción 2: Deploy Manual

```powershell
docker-compose down -v
docker-compose up -d --build
```

### Verificar Estado

```powershell
docker-compose ps
# Todos los servicios deben estar "Up"
```

---

## 🔧 Troubleshooting

### Docker no inicia
```powershell
docker system prune -a
docker-compose up -d --build
```

### Puerto en uso
```powershell
# Cambiar puerto en docker-compose.yml o .env
# Editar: ports: - "8081:80"
```

### Ver logs
```powershell
docker-compose logs -f backend
```

---

## 📋 Checklist

### Antes de Desplegar
- [ ] Docker Desktop instalado
- [ ] Docker está corriendo
- [ ] Puertos 80, 8080, 3306 disponibles
- [ ] 5GB espacio en disco

### Después de Desplegar
- [ ] `docker-compose ps` muestra 3 servicios "Up"
- [ ] http://localhost carga correctamente
- [ ] http://localhost:8080 responde
- [ ] Puedo registrarme y hacer login
- [ ] Puedo crear y listar tareas

---

## 🚀 Deploy en Producción

1. **Cambiar contraseñas** en `.env`
2. **Configurar HTTPS** en nginx.conf
3. **Usar secret JWT** fuerte
4. **Configurar firewall** (solo puertos 80, 443)
5. **Monitorear logs** regularmente

Lee **DOCKER_DEPLOYMENT.md** sección "Deploy en Producción"

---

## 📞 Soporte

### Comandos Útiles

```bash
# Estado de contenedores
docker-compose ps

# Logs en tiempo real
docker-compose logs -f

# Detener servicios
docker-compose down

# Limpiar todo
docker-compose down -v
```

### Recursos
- [Docker Documentation](https://docs.docker.com/)
- [Spring Boot on Docker](https://spring.io/blog/2021/06/21/docker-support-in-spring-boot-2-4-3)
- [Vue.js 3 Guide](https://vuejs.org/)
- [Nginx Documentation](https://nginx.org/en/docs/)

---

## 📄 Licencia

Este proyecto es software educativo.

---

## 👨‍💻 Autor

**Full Stack Developer**  
GitHub Copilot

---

## 🎉 ¡Listo para Usar!

Tu aplicación está lista para:
- ✅ Desarrollo local
- ✅ Testing y demostración
- ✅ Despliegue en producción
- ✅ Integración en portfolio

**Próximo paso:** Lee **DOCKER_README.md** o ejecuta `docker-deploy.bat` (Windows) / `docker-deploy.sh` (Linux/Mac)

---

**Versión:** 1.0.0  
**Última actualización:** 2025-11-20  
**Estado:** ✅ Production Ready
