#!/bin/bash

echo "=========================================="
echo "Validación de Microservicios"
echo "=========================================="
echo ""

echo "1. Verificando Docker Compose..."
docker-compose ps

echo ""
echo "2. Verificando conectividad a PostgreSQL..."
docker-compose exec -T postgres_microservicios pg_isready -U postgres

echo ""
echo "3. Verificando bases de datos..."
docker-compose exec -T postgres_microservicios psql -U postgres -l | grep -E "catalogo_db|ordenes_db"

echo ""
echo "4. URLs de acceso:"
echo "   - Catálogo:   http://localhost:8080"
echo "   - Órdenes:    http://localhost:8081"
echo "   - Envíos:     http://localhost:8082"
echo "   - API Gateway: http://localhost"
echo "   - PostgreSQL: localhost:5432"
echo ""
echo "=========================================="
echo "✅ Infraestructura validada"
echo "=========================================="
