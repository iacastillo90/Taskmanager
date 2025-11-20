@echo off
REM ============================================
REM TaskManager Pro - Script de Inicio
REM ============================================

echo.
echo ╔═══════════════════════════════════════╗
echo ║     TaskManager Pro - Inicializador   ║
echo ╚═══════════════════════════════════════╝
echo.

REM Verificar si estamos en la carpeta correcta
if not exist "build.gradle" (
    echo ❌ Error: build.gradle no encontrado
    echo Ejecutar desde: c:\Users\milig\OneDrive\Desktop\Portafolio\taskmanager-pro\taskmanager-pro
    pause
    exit /b 1
)

echo [1/4] Verificando Java...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java no encontrado en PATH
    pause
    exit /b 1
)
echo ✅ Java encontrado

echo.
echo [2/4] Compilando aplicación...
call .\gradlew.bat clean build -x test
if %errorlevel% neq 0 (
    echo ❌ Error en compilación
    pause
    exit /b 1
)
echo ✅ Compilación exitosa

echo.
echo [3/4] Iniciando MySQL con Docker...
docker-compose up -d
if %errorlevel% neq 0 (
    echo ⚠️  Advertencia: No se pudo iniciar Docker
    echo.
    echo Opciones:
    echo 1. Instalar Docker Desktop
    echo 2. Usar MySQL instalado localmente
    echo.
    set /p DOCKER_SKIP="¿Continuar sin Docker? (s/n): "
    if /i not "%DOCKER_SKIP%"=="s" (
        pause
        exit /b 1
    )
)
echo ✅ MySQL iniciado

echo.
echo [4/4] Iniciando aplicación Spring Boot...
echo.
echo ╔═══════════════════════════════════════╗
echo ║  Acceder en: http://localhost:8080   ║
echo ║  Presione Ctrl+C para detener        ║
echo ╚═══════════════════════════════════════╝
echo.

java -jar build\libs\taskmanager-pro-1.0.0.jar

REM Detener containers al cerrar
echo.
echo Deteniendo contenedores Docker...
docker-compose down
echo ✅ Aplicación cerrada

pause
