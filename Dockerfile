# Dockerfile - TaskManager Pro Backend
# Multi-stage build para optimizar tamaño de imagen

# Stage 1: Build
FROM gradle:8.10-jdk21 AS builder

WORKDIR /build

# Copiar archivos de configuración
COPY build.gradle settings.gradle ./
COPY gradle ./gradle

# Descargar dependencias (capa separada para caché)
RUN gradle dependencies

# Copiar código fuente
COPY src ./src

# Compilar aplicación
RUN gradle build -x test --no-daemon

# Stage 2: Runtime
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Instalar herramientas útiles
RUN apk add --no-cache curl bash

# Copiar JAR compilado desde stage anterior
COPY --from=builder /build/build/libs/taskmanager-pro-1.0.0.jar ./app.jar

# Crear usuario non-root para seguridad
RUN addgroup -S appgroup && adduser -S appuser -G appgroup
USER appuser

# Expose puerto
EXPOSE 8080

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=40s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# Comando de inicio
ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar", "app.jar"]
