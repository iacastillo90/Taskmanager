#!/bin/bash

# ============================================
# TaskManager Pro - Docker Deployment
# Linux & Mac Script
# ============================================

set -e

# Colores
GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Funciones
showMenu() {
    clear
    echo -e "${GREEN}╔════════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║ Selecciona una opción:                             ║${NC}"
    echo -e "${GREEN}╠════════════════════════════════════════════════════╣${NC}"
    echo -e "${GREEN}║ 1. Deploy Completo (Database + Backend + Frontend)║${NC}"
    echo -e "${GREEN}║ 2. Deploy Backend Only (Solo Database + Backend)  ║${NC}"
    echo -e "${GREEN}║ 3. Detener Contenedores                           ║${NC}"
    echo -e "${GREEN}║ 4. Ver Logs                                       ║${NC}"
    echo -e "${GREEN}║ 5. Limpiar Todo (Remover volumes)                 ║${NC}"
    echo -e "${GREEN}║ 6. Salir                                          ║${NC}"
    echo -e "${GREEN}╚════════════════════════════════════════════════════╝${NC}"
    echo ""
    read -p "Opción: " option
    case $option in
        1) startDeployment ;;
        2) deployBackendOnly ;;
        3) stopContainers ;;
        4) viewLogs ;;
        5) cleanAll ;;
        6) exit 0 ;;
        *) echo "Opción inválida"; sleep 2; showMenu ;;
    esac
}

startDeployment() {
    clear
    
    echo -e "${GREEN}╔════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║ 1. Verificando Docker...                      ║${NC}"
    echo -e "${GREEN}╚════════════════════════════════════════════════╝${NC}"
    
    if ! command -v docker &> /dev/null; then
        echo -e "${RED}[ERROR]${NC} Docker no está instalado"
        exit 1
    fi
    echo -e "${GREEN}[OK]${NC} Docker está disponible"
    
    if ! command -v docker-compose &> /dev/null; then
        echo -e "${RED}[ERROR]${NC} Docker Compose no está disponible"
        exit 1
    fi
    echo -e "${GREEN}[OK]${NC} Docker Compose está disponible"
    echo ""
    
    echo -e "${GREEN}╔════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║ 2. Cargando variables de entorno (.env)       ║${NC}"
    echo -e "${GREEN}╚════════════════════════════════════════════════╝${NC}"
    
    if [ -f ".env" ]; then
        echo -e "${GREEN}[OK]${NC} Archivo .env encontrado"
    else
        echo -e "${YELLOW}[WARN]${NC} Archivo .env no encontrado"
    fi
    echo ""
    
    echo -e "${GREEN}╔════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║ 3. Iniciando servicios Docker...             ║${NC}"
    echo -e "${GREEN}╚════════════════════════════════════════════════╝${NC}"
    echo ""
    
    echo "Deteniendo contenedores previos..."
    docker-compose down -v 2>/dev/null || true
    
    echo "Iniciando servicios..."
    docker-compose up -d --build
    
    if [ $? -ne 0 ]; then
        echo -e "${RED}[ERROR]${NC} Fallo en Docker Compose"
        exit 1
    fi
    
    echo ""
    echo -e "${GREEN}╔════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║ 4. Esperando que los servicios estén listos...║${NC}"
    echo -e "${GREEN}╚════════════════════════════════════════════════╝${NC}"
    echo ""
    
    echo "Esperando MySQL..."
    until docker-compose exec -T mysql mysqladmin ping -h localhost -utaskuser -ptaskpass123 &> /dev/null; do
        printf "."
        sleep 2
    done
    echo -e " ${GREEN}[OK]${NC} MySQL está listo"
    
    echo "Esperando Backend..."
    until curl -s http://localhost:8080 > /dev/null; do
        printf "."
        sleep 2
    done
    echo -e " ${GREEN}[OK]${NC} Backend está listo"
    echo ""
    
    showDeploymentSuccess
}

deployBackendOnly() {
    docker-compose --profile backend up -d --build
    showDeploymentSuccess
}

stopContainers() {
    echo "Deteniendo contenedores..."
    docker-compose down
    echo -e "${GREEN}[OK]${NC} Contenedores detenidos"
    sleep 2
    showMenu
}

viewLogs() {
    echo "Mostrando logs... (Presiona Ctrl+C para salir)"
    docker-compose logs -f
    showMenu
}

cleanAll() {
    echo "Limpiando todo (incluyendo datos)..."
    docker-compose down -v
    echo -e "${GREEN}[OK]${NC} Todo limpiado"
    sleep 2
    showMenu
}

showDeploymentSuccess() {
    clear
    echo -e "${GREEN}╔════════════════════════════════════════════════╗${NC}"
    echo -e "${GREEN}║ ✅ DESPLIEGUE COMPLETADO EXITOSAMENTE        ║${NC}"
    echo -e "${GREEN}╚════════════════════════════════════════════════╝${NC}"
    echo ""
    echo "Servicios disponibles:"
    echo ""
    echo -e "${YELLOW}Frontend:${NC}  http://localhost"
    echo -e "${YELLOW}Backend:${NC}   http://localhost:8080"
    echo -e "${YELLOW}MySQL:${NC}     localhost:3306"
    echo ""
    echo "Credenciales:"
    echo -e "${YELLOW}DB User:${NC}   taskuser"
    echo -e "${YELLOW}DB Pass:${NC}   taskpass123"
    echo -e "${YELLOW}DB Name:${NC}   taskmanager_pro"
    echo ""
    echo "Comandos útiles:"
    echo ""
    echo "Ver estado:"
    echo "  docker-compose ps"
    echo ""
    echo "Ver logs del backend:"
    echo "  docker-compose logs -f backend"
    echo ""
    echo "Ver logs de MySQL:"
    echo "  docker-compose logs -f mysql"
    echo ""
    echo "Detener todo:"
    echo "  docker-compose down"
    echo ""
    echo "Remover datos (incluyendo BD):"
    echo "  docker-compose down -v"
    echo ""
    sleep 2
    showMenu
}

# Main
clear
echo -e "${GREEN}╔════════════════════════════════════════════════╗${NC}"
echo -e "${GREEN}║ TaskManager Pro - Docker Full Stack Deployment║${NC}"
echo -e "${GREEN}║         Linux & Mac Edition                   ║${NC}"
echo -e "${GREEN}╚════════════════════════════════════════════════╝${NC}"
echo ""

showMenu
