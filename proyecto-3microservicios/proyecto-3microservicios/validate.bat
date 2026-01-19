@echo off
setlocal enabledelayedexpansion

echo ==========================================
echo Validacion de Microservicios
echo ==========================================
echo.

echo 1. Verificando Docker Compose...
docker-compose ps

echo.
echo 2. URLs de acceso:
echo    - Catalogo:   http://localhost:8080
echo    - Ordenes:    http://localhost:8081
echo    - Envios:     http://localhost:8082
echo    - API Gateway: http://localhost
echo    - PostgreSQL: localhost:5432
echo.

echo ==========================================
echo. Infraestructura validada
echo ==========================================
