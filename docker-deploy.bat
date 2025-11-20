@echo off
REM ============================================
REM TaskManager Pro - Docker Deployment
REM Windows Script
REM ============================================

setlocal enabledelayedexpansion

echo.
echo ╔═══════════════════════════════════════════════════════╗
echo ║   TaskManager Pro - Docker Full Stack Deployment      ║
echo ║   Windows PowerShell Edition                          ║
echo ╚═══════════════════════════════════════════════════════╝
echo.

REM Colores
set "GREEN=[92m"
set "RED=[91m"
set "YELLOW=[93m"
set "RESET=[0m"

REM Funciones
goto :startDeployment

:showMenu
echo.
echo ╔══════════════════════════════════════════════════════╗
echo ║ Selecciona una opción:                               ║
echo ╠══════════════════════════════════════════════════════╣
echo ║ 1. Deploy Completo (Database + Backend + Frontend)   ║
echo ║ 2. Deploy Backend Only (Solo Database + Backend)     ║
echo ║ 3. Detener Contenedores                              ║
echo ║ 4. Ver Logs                                          ║
echo ║ 5. Limpiar Todo (Remover volumes)                    ║
echo ║ 6. Salir                                             ║
echo ╚══════════════════════════════════════════════════════╝
echo.
set /p option="Opción: "
goto :option%option%

:startDeployment
cls
echo ╔════════════════════════════════════════════════════════╗
echo ║ 1. Verificando Docker...                              ║
echo ╚════════════════════════════════════════════════════════╝
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Docker no está instalado o no está en PATH
    echo Descarga Docker Desktop: https://www.docker.com/products/docker-desktop
    pause
    exit /b 1
)
echo [OK] Docker está disponible
echo.

docker-compose --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Docker Compose no está disponible
    pause
    exit /b 1
)
echo [OK] Docker Compose está disponible
echo.

echo ╔════════════════════════════════════════════════════════╗
echo ║ 2. Cargando variables de entorno (.env)               ║
echo ╚════════════════════════════════════════════════════════╝
if exist ".env" (
    echo [OK] Archivo .env encontrado
) else (
    echo [WARN] Archivo .env no encontrado, usando valores por defecto
)
echo.

echo ╔════════════════════════════════════════════════════════╗
echo ║ 3. Iniciando servicios Docker Compose...              ║
echo ╚════════════════════════════════════════════════════════╝
echo.

REM Detener contenedores previos
echo Deteniendo contenedores previos...
docker-compose down -v 2>nul

echo.
echo Iniciando servicios (Backend + Frontend)...
docker-compose up -d --build 2>&1

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Fallo en Docker Compose
    echo Intenta estos pasos:
    echo.
    echo 1. Verifica que Docker Desktop está corriendo
    echo 2. Ejecuta: docker system prune -a
    echo 3. Ejecuta: docker-compose config (para verificar YAML)
    echo.
    pause
    exit /b 1
)

echo.
echo ╔════════════════════════════════════════════════════════╗
echo ║ 4. Esperando que los servicios estén listos...        ║
echo ╚════════════════════════════════════════════════════════╝
echo.

REM Esperar a que MySQL esté listo
echo Esperando MySQL...
:waitMysql
docker-compose exec -T mysql mysqladmin ping -h localhost -utaskuser -ptaskpass123 >nul 2>&1
if %errorlevel% neq 0 (
    timeout /t 2 /nobreak
    goto :waitMysql
)
echo [OK] MySQL está listo
echo.

REM Esperar a que Backend esté listo
echo Esperando Backend...
:waitBackend
curl -s http://localhost:8080 >nul 2>&1
if %errorlevel% neq 0 (
    timeout /t 2 /nobreak
    goto :waitBackend
)
echo [OK] Backend está listo
echo.

echo ╔════════════════════════════════════════════════════════╗
echo ║ ✅ DESPLIEGUE COMPLETADO EXITOSAMENTE                 ║
echo ╚════════════════════════════════════════════════════════╝
echo.
echo Servicios disponibles:
echo.
echo Frontend:  http://localhost
echo Backend:   http://localhost:8080
echo MySQL:     localhost:3306
echo.
echo Credenciales:
echo DB User:   taskuser
echo DB Pass:   taskpass123
echo DB Name:   taskmanager_pro
echo.
echo Comandos útiles:
echo.
echo Ver estado:
echo   docker-compose ps
echo.
echo Ver logs del backend:
echo   docker-compose logs -f backend
echo.
echo Ver logs de MySQL:
echo   docker-compose logs -f mysql
echo.
echo Detener todo:
echo   docker-compose down
echo.
echo Remover datos (incluyendo BD):
echo   docker-compose down -v
echo.
pause
goto :showMenu

:option1
cls
goto :startDeployment

:option2
echo Solo Backend (sin Frontend Nginx)
docker-compose --profile backend up -d --build
pause
goto :showMenu

:option3
echo Deteniendo contenedores...
docker-compose down
echo [OK] Contenedores detenidos
pause
goto :showMenu

:option4
echo Mostrando logs... (Presiona Ctrl+C para salir)
docker-compose logs -f
goto :showMenu

:option5
echo Limpiando todo (incluyendo datos)...
docker-compose down -v
echo [OK] Todo limpiado
pause
goto :showMenu

:option6
exit /b 0

:optionInvalid
echo [ERROR] Opción inválida
pause
goto :showMenu
