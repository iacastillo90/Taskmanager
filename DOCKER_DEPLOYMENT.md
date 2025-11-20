# 🐳 TaskManager Pro - Despliegue Completo con Docker

## Descripción General

Este documento describe cómo desplegar **TaskManager Pro** usando **Docker Compose** con todos los servicios containerizados:

- 🐳 **MySQL 8.0** - Base de datos
- ☕ **Spring Boot 3.4.1** - Backend REST API
- 🌐 **Nginx** - Frontend + Reverse Proxy

---

## 📋 Requisitos Previos

### Sistema Operativo
- **Windows:** Windows 10 Pro/Enterprise o Windows 11
- **Linux:** Cualquier distribución moderna
- **macOS:** Mac 2010 o posterior

### Software Requerido

1. **Docker Desktop** (recomendado)
   - Windows: https://www.docker.com/products/docker-desktop
   - Mac: https://www.docker.com/products/docker-desktop
   - Linux: https://docs.docker.com/engine/install/

2. **Verificar instalación:**
   ```powershell
   docker --version
   docker-compose --version
   ```

### Hardware Mínimo
- RAM: 4GB (recomendado 8GB)
- Espacio: 5GB disponibles
- CPU: 2 cores

---

## 🚀 Despliegue Rápido (3 Pasos)

### Paso 1: Windows
```powershell
cd c:\Users\milig\OneDrive\Desktop\Portafolio\taskmanager-pro\taskmanager-pro
.\docker-deploy.bat
```

### Paso 1: Linux/Mac
```bash
cd ~/Portafolio/taskmanager-pro/taskmanager-pro
chmod +x docker-deploy.sh
./docker-deploy.sh
```

### Paso 2: Seleccionar Opción
```
Selecciona una opción:
1. Deploy Completo (Database + Backend + Frontend)   ← ELEGIR ESTA
2. Deploy Backend Only (Solo Database + Backend)
3. Detener Contenedores
4. Ver Logs
5. Limpiar Todo
6. Salir
```

### Paso 3: Acceder a la Aplicación

```
Frontend:  http://localhost
Backend:   http://localhost:8080
MySQL:     localhost:3306
```

---

## 📁 Archivos de Despliegue

### Dockerfile
```dockerfile
# Multi-stage build
# Etapa 1: Compilación con Gradle
# Etapa 2: Runtime con Java Alpine
```

**Características:**
- ✅ Multi-stage para optimizar tamaño
- ✅ Base image: eclipse-temurin:21-jre-alpine (180MB)
- ✅ Usuario no-root (seguridad)
- ✅ Health checks configurados
- ✅ Spring Boot profiles para Docker

### docker-compose.yml
```yaml
services:
  mysql:       # Base de datos
  backend:     # Aplicación Spring Boot
  frontend:    # Nginx + Static files
```

**Características:**
- ✅ 3 servicios containerizados
- ✅ Red interna (taskmanager-network)
- ✅ Variables de entorno con defaults
- ✅ Health checks para cada servicio
- ✅ Volúmenes persistentes para MySQL
- ✅ Perfiles para deploy selectivo

### .env
```
DB_NAME=taskmanager_pro
DB_USER=taskuser
DB_PASSWORD=taskpass123
APP_PORT=8080
JWT_SECRET=...
```

### init.sql
Script SQL que crea automáticamente:
- Base de datos
- Tablas (user, account, task)
- Índices optimizados
- Relaciones FK

### nginx.conf
Configuración Nginx que incluye:
- Proxy inverso a Backend
- Servir estáticos (CSS/JS)
- Compresión gzip
- Cache headers
- Security headers

### docker-deploy.bat / docker-deploy.sh
Scripts interactivos con menú para:
- Deploy completo
- Deploy solo backend
- Ver logs
- Detener servicios
- Limpiar todo

---

## 🔧 Configuración Detallada

### Variables de Entorno (.env)

```bash
# Base de Datos
DB_NAME=taskmanager_pro              # Nombre BD
DB_USER=taskuser                      # Usuario MySQL
DB_PASSWORD=taskpass123               # Contraseña MySQL
DB_PORT=3306                          # Puerto MySQL

# Aplicación
APP_PORT=8080                         # Puerto Backend
JWT_SECRET=tu_secret_muy_largo...    # Secret JWT

# Spring Boot
SPRING_PROFILES_ACTIVE=docker         # Profile active
SPRING_JPA_HIBERNATE_DDL_AUTO=update # Auto create tables

# Logging
LOGGING_LEVEL_ROOT=WARN
LOGGING_LEVEL_COM_IVAN_TASKMANAGER=INFO
```

### Servicios Docker

#### 1. MySQL 8.0
```yaml
mysql:
  image: mysql:8.0.40
  environment:
    MYSQL_ROOT_PASSWORD: ${DB_PASSWORD:-root}
    MYSQL_DATABASE: ${DB_NAME:-taskmanager_pro}
    MYSQL_USER: ${DB_USER:-taskuser}
  ports:
    - "3306:3306"
  healthcheck:
    test: mysqladmin ping -h localhost
    interval: 10s
    retries: 5
```

**Puerto:** 3306  
**Username:** taskuser  
**Password:** taskpass123  
**Database:** taskmanager_pro

#### 2. Spring Boot Backend
```yaml
backend:
  build:
    context: .
    dockerfile: Dockerfile
  environment:
    SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/taskmanager_pro
    JWT_SECRET: tu_secret...
  ports:
    - "8080:8080"
  depends_on:
    mysql:
      condition: service_healthy
```

**Puerto:** 8080  
**Endpoints:** /auth/*, /api/tasks/*  
**Perfil:** docker

#### 3. Nginx Frontend
```yaml
frontend:
  image: nginx:alpine
  ports:
    - "80:80"
  volumes:
    - ./src/main/resources/static:/usr/share/nginx/html:ro
  depends_on:
    - backend
```

**Puerto:** 80  
**Sirve:** Archivos estáticos (HTML/CSS/JS)  
**Proxy:** /auth y /api → Backend

---

## 🎯 Flujo de Despliegue

```
1. Docker Compose lee docker-compose.yml
   ↓
2. Construye imagen del Backend (Dockerfile)
   ↓
3. Descarga imagen MySQL desde Docker Hub
   ↓
4. Descarga imagen Nginx desde Docker Hub
   ↓
5. Crea red interna (taskmanager-network)
   ↓
6. Inicia MySQL (crea BD y tablas con init.sql)
   ↓
7. Inicia Backend (espera a que MySQL esté listo)
   ↓
8. Inicia Nginx (sirve frontend y proxy requests)
   ↓
9. Sistema completamente funcional ✅
```

---

## 📊 Puertos Abiertos

| Servicio | Puerto | Acceso |
|----------|--------|--------|
| Frontend (Nginx) | 80 | http://localhost |
| Backend | 8080 | http://localhost:8080 |
| MySQL | 3306 | localhost:3306 |

---

## 📚 Comandos Útiles

### Ver estado de contenedores
```powershell
docker-compose ps
```

Salida:
```
NAME                    STATUS
taskmanager-mysql       Up 2 minutes (healthy)
taskmanager-backend     Up 1 minute (healthy)
taskmanager-frontend    Up 1 minute (healthy)
```

### Ver logs del Backend
```powershell
docker-compose logs -f backend
```

### Ver logs de MySQL
```powershell
docker-compose logs -f mysql
```

### Ver logs de Nginx
```powershell
docker-compose logs -f frontend
```

### Acceder a la BD MySQL
```powershell
docker-compose exec mysql mysql -u taskuser -p taskmanager_pro
```

### Acceder a consola del Backend
```powershell
docker-compose exec backend bash
```

### Detener servicios
```powershell
docker-compose down
```

### Detener y remover datos
```powershell
docker-compose down -v
```

### Reconstruir imágenes
```powershell
docker-compose up -d --build
```

### Limpiar recursos Docker
```powershell
docker system prune -a
```

---

## 🔍 Troubleshooting

### Error: "unable to get image 'mysql:8.0'"

**Causa:** Problema de conectividad con Docker Hub o Docker daemon

**Solución:**
```powershell
# 1. Reiniciar Docker Desktop
# 2. Ejecutar
docker-compose down -v
docker-compose up -d

# 3. Si sigue fallando
docker pull mysql:8.0
docker pull nginx:alpine
docker-compose up -d --build
```

### Error: "Port 3306 is already in use"

**Causa:** Otro servicio o contenedor usando el puerto

**Solución:**
```powershell
# Ver qué está usando el puerto
netstat -ano | findstr :3306

# Cambiar puerto en .env
DB_PORT=3307

# Reiniciar
docker-compose down -v
docker-compose up -d
```

### Error: "Backend can't connect to MySQL"

**Causa:** MySQL no está listo cuando Backend inicia

**Solución:**
```powershell
# Esperar a que MySQL esté saludable
docker-compose logs mysql

# Reiniciar Backend
docker-compose restart backend

# Ver logs del Backend
docker-compose logs backend
```

### Frontend no carga (conexión a localhost:80)

**Causa:** Nginx no está funcionando o puerto 80 bloqueado

**Solución:**
```powershell
# Verificar Nginx
docker-compose logs frontend

# Cambiar puerto en docker-compose.yml
ports:
  - "8081:80"  # Acceder a http://localhost:8081

# Reiniciar
docker-compose up -d
```

### Build del Backend falla

**Causa:** Gradle no puede descargar dependencias

**Solución:**
```powershell
# Limpiar cache
docker system prune -a

# Rebuildar
docker-compose up -d --build

# Ver logs detallados
docker-compose logs backend
```

---

## 🔐 Seguridad

### En Producción (IMPORTANTE)

1. **Cambiar contraseñas:**
   ```bash
   DB_PASSWORD=contraseña_fuerte_aquí
   JWT_SECRET=secret_muy_largo_y_aleatorio_aquí
   ```

2. **Cambiar usuario MySQL:**
   ```yaml
   MYSQL_USER: prod_user
   MYSQL_PASSWORD: prod_pass_fuerte
   ```

3. **Usar HTTPS:**
   ```nginx
   # Descomentar en nginx.conf y configurar certificados
   listen 443 ssl;
   ssl_certificate /path/to/cert.pem;
   ssl_certificate_key /path/to/key.pem;
   ```

4. **Restrict access:**
   ```yaml
   ports:
     - "127.0.0.1:3306:3306"  # Solo localhost
   ```

5. **Configurar firewall:**
   - Permitir solo puertos necesarios (80, 443)
   - Bloquear 3306 (MySQL)
   - Bloquear 8080 (Backend directo)

---

## 📈 Monitoreo y Logs

### Logs en tiempo real
```powershell
# Todos los servicios
docker-compose logs -f

# Específico
docker-compose logs -f backend
```

### Estadísticas de contenedores
```powershell
docker stats
```

### Inspeccionar contenedor
```powershell
docker inspect taskmanager-backend
```

---

## 🔄 Actualización de Código

Si cambias el código del Backend:

```powershell
# 1. Reconstruir imagen
docker-compose build backend

# 2. Reiniciar servicio
docker-compose up -d backend

# 3. Ver logs
docker-compose logs -f backend
```

---

## 🚀 Deploy en Producción

### En servidor con Docker

1. **Copiar archivos:**
   ```bash
   scp -r ./taskmanager-pro user@server:/opt/
   ```

2. **En el servidor:**
   ```bash
   cd /opt/taskmanager-pro
   
   # Editar .env con valores de producción
   nano .env
   
   # Deploy
   docker-compose -f docker-compose.yml up -d
   ```

3. **Con SSL (Let's Encrypt):**
   ```bash
   # Instalar Certbot
   sudo apt-get install certbot python3-certbot-nginx
   
   # Generar certificado
   sudo certbot certonly --standalone -d tu-dominio.com
   
   # Actualizar nginx.conf con ruta de certificados
   ```

---

## 📊 Estadísticas de Imágenes

| Imagen | Tamaño |
|--------|--------|
| eclipse-temurin:21-jre-alpine | ~180MB |
| mysql:8.0 | ~500MB |
| nginx:alpine | ~40MB |
| taskmanager-pro (compilado) | ~60MB |
| **Total** | ~780MB |

---

## ✅ Checklist de Despliegue

- [ ] Docker y Docker Compose instalados
- [ ] Archivo .env configurado
- [ ] Puerto 80, 3306, 8080 disponibles
- [ ] docker-compose.yml válido (`docker-compose config`)
- [ ] Dockerfile presente
- [ ] init.sql presente
- [ ] nginx.conf presente
- [ ] `docker-compose up -d` ejecutado
- [ ] Servicios saludables (`docker-compose ps`)
- [ ] Frontend accesible (http://localhost)
- [ ] Backend respondiendo (http://localhost:8080)
- [ ] MySQL conectando

---

## 📞 Soporte

### Verificaciones Rápidas
```powershell
# ¿Docker está corriendo?
docker ps

# ¿Están todos los servicios saludables?
docker-compose ps

# ¿Cuál es el estado del Backend?
docker-compose logs backend | tail -20

# ¿La red está creada?
docker network ls
```

### Recursos Útiles
- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Reference](https://docs.docker.com/compose/compose-file/)
- [Spring Boot on Docker](https://spring.io/blog/2021/06/21/docker-support-in-spring-boot-2-4-3)
- [Nginx Configuration](https://nginx.org/en/docs/)

---

**Versión:** 1.0.0  
**Última actualización:** 2025-11-20  
**Estado:** ✅ Production Ready
