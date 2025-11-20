# 🚀 TaskManager Pro - Deploy con Docker

## ⚡ Quick Start (30 segundos)

```powershell
# Windows
cd c:\Users\milig\OneDrive\Desktop\Portafolio\taskmanager-pro\taskmanager-pro
.\docker-deploy.bat
# Selecciona opción 1 → Espera → http://localhost
```

```bash
# Linux/Mac
cd ~/Portafolio/taskmanager-pro/taskmanager-pro
chmod +x docker-deploy.sh && ./docker-deploy.sh
# Selecciona opción 1 → Espera → http://localhost
```

---

## 📦 Lo que se despliega

```
🐳 DOCKER CONTAINERS
├── MySQL 8.0 (Database)
│   ├── Port: 3306
│   ├── User: taskuser
│   ├── Pass: taskpass123
│   └── DB: taskmanager_pro
│
├── Spring Boot 3.4.1 (Backend)
│   ├── Port: 8080
│   ├── Build: Multi-stage Dockerfile
│   ├── Endpoints: /auth/*, /api/tasks/*
│   └── Health: http://localhost:8080
│
└── Nginx Alpine (Frontend)
    ├── Port: 80
    ├── Serves: HTML/CSS/JS
    ├── Proxy: /auth, /api → Backend
    └── URL: http://localhost
```

---

## ✅ Requisitos

- [x] Docker Desktop instalado
- [x] 4GB RAM mínimo (8GB recomendado)
- [x] 5GB espacio en disco
- [x] Internet para descargar imágenes

---

## 🎯 Opciones de Deploy

### Opción 1: Deploy Completo (Recomendado)
```
✓ MySQL Database
✓ Spring Boot Backend
✓ Nginx Frontend
→ Acceder a: http://localhost
```

### Opción 2: Backend Only
```
✓ MySQL Database
✓ Spring Boot Backend
✗ Nginx Frontend
→ Acceder a: http://localhost:8080
```

---

## 📊 Puertos

| Servicio | Puerto | URL |
|----------|--------|-----|
| Frontend | 80 | http://localhost |
| Backend | 8080 | http://localhost:8080 |
| MySQL | 3306 | localhost:3306 |

---

## 🔑 Credenciales

```
Database:
  Host: localhost (o mysql en red interna)
  Port: 3306
  User: taskuser
  Pass: taskpass123
  Name: taskmanager_pro

JWT:
  Expiration: 24 horas
  Algorithm: HS256
```

---

## 📚 Documentación

- **DOCKER_DEPLOYMENT.md** - Guía completa (lee esto para troubleshooting)
- **INICIO_RAPIDO.md** - Quick reference
- **INSTRUCCIONES_EJECUCION.md** - Ejecución sin Docker

---

## 🆘 Si algo falla

### Docker no inicia
```powershell
# 1. Reinicia Docker Desktop
# 2. Ejecuta:
docker system prune -a
docker-compose up -d --build
```

### Puerto en uso
```powershell
# Si 80 está en uso, edita docker-compose.yml:
# ports: - "8081:80"

# Acceder a: http://localhost:8081
```

### MySQL no conecta
```powershell
# Ver logs
docker-compose logs mysql

# Reiniciar
docker-compose restart mysql
```

### Backend no responde
```powershell
# Ver logs del backend
docker-compose logs -f backend

# Reiniciar
docker-compose restart backend
```

---

## 🔧 Comandos Útiles

```powershell
# Ver estado
docker-compose ps

# Ver logs (all)
docker-compose logs -f

# Ver logs (backend)
docker-compose logs -f backend

# Parar servicios
docker-compose down

# Parar y limpiar datos
docker-compose down -v

# Reconstruir imágenes
docker-compose up -d --build
```

---

## 🎉 Listo para producción

✅ **3 servicios containerizados**
✅ **Health checks en cada servicio**
✅ **Volúmenes persistentes para BD**
✅ **Red interna aislada**
✅ **Multi-stage build optimizado**
✅ **Usuario non-root (seguridad)**
✅ **Variables de entorno configurables**

---

**Versión:** 1.0.0  
**Stack:** MySQL 8.0 + Spring Boot 3.4.1 + Nginx  
**Estado:** ✅ Production Ready
