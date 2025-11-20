#!/bin/bash

# ============================================
# TaskManager Pro - Script de Inicio (Linux/Mac)
# ============================================

set -e  # Exit on error

echo ""
echo "╔═══════════════════════════════════════╗"
echo "║     TaskManager Pro - Inicializador   ║"
echo "╚═══════════════════════════════════════╝"
echo ""

# Verificar si estamos en la carpeta correcta
if [ ! -f "build.gradle" ]; then
    echo "❌ Error: build.gradle no encontrado"
    echo "Ejecutar desde el directorio raíz del proyecto"
    exit 1
fi

echo "[1/4] Verificando Java..."
if ! command -v java &> /dev/null; then
    echo "❌ Java no encontrado en PATH"
    exit 1
fi
java -version
echo "✅ Java encontrado"

echo ""
echo "[2/4] Compilando aplicación..."
./gradlew clean build -x test
echo "✅ Compilación exitosa"

echo ""
echo "[3/4] Iniciando MySQL con Docker..."
if docker-compose up -d; then
    echo "✅ MySQL iniciado"
else
    echo "⚠️  Advertencia: No se pudo iniciar Docker"
    read -p "¿Continuar sin Docker? (s/n): " DOCKER_SKIP
    if [ "$DOCKER_SKIP" != "s" ]; then
        exit 1
    fi
fi

echo ""
echo "[4/4] Iniciando aplicación Spring Boot..."
echo ""
echo "╔═══════════════════════════════════════╗"
echo "║  Acceder en: http://localhost:8080   ║"
echo "║  Presione Ctrl+C para detener        ║"
echo "╚═══════════════════════════════════════╝"
echo ""

java -jar build/libs/taskmanager-pro-1.0.0.jar

# Detener containers al cerrar
echo ""
echo "Deteniendo contenedores Docker..."
docker-compose down
echo "✅ Aplicación cerrada"
