# Guía de Compilación y Ejecución de Microservicios

## Requisitos Previos

- Java 21
- Maven 3.9+
- Docker y Docker Compose
- PostgreSQL (si deseas ejecutar localmente sin Docker)

## Compilación Local

### Opción 1: Compilar ambos servicios (Windows)

```bash
.\build.bat
```

### Opción 2: Compilar ambos servicios (Linux/Mac)

```bash
bash build.sh
```

### Opción 3: Compilar individualmente

**Catálogo:**
```bash
cd ms-catalogo/ms-catalogo
./mvnw clean package -DskipTests
```

**Órdenes:**
```bash
cd ms-ordenes
./mvnw clean package -DskipTests
```

## Construcción de Imágenes Docker

### Construir imagen de Catálogo

```bash
cd ms-catalogo/ms-catalogo
docker build -t ms-catalogo:latest .
```

### Construir imagen de Órdenes

```bash
cd ms-ordenes
docker build -t ms-ordenes:latest .
```

### Construir todas las imágenes con Docker Compose

```bash
docker-compose build
```

## Ejecución con Docker Compose

### Iniciar todos los servicios

```bash
docker-compose up -d
```

### Ver logs de todos los servicios

```bash
docker-compose logs -f
```

### Ver logs de un servicio específico

```bash
docker-compose logs -f ms-catalogo
docker-compose logs -f ms-ordenes
```

### Detener todos los servicios

```bash
docker-compose down
```

### Detener y limpiar volúmenes

```bash
docker-compose down -v
```

## Endpoints de los Servicios

### Catálogo (Java 21 + Spring Boot)
- URL: `http://localhost:8080`
- Contexto: `/`
- Puerto: 8080

### Órdenes (Java 21 + Jakarta EE)
- URL: `http://localhost:8081`
- Contexto: `/ms-ordenes`
- Puerto: 8081

### Envíos (Python)
- URL: `http://localhost:8082`
- Puerto: 8082

### API Gateway (Nginx)
- URL: `http://localhost`
- Puerto: 80

## Acceso a la Base de Datos

### PostgreSQL
- **Host:** localhost:5432
- **Usuario:** postgres
- **Contraseña:** postgres
- **Bases de datos:**
  - `catalogo_db` (Catálogo)
  - `ordenes_db` (Órdenes)

### Conectar con psql

```bash
psql -h localhost -U postgres -d catalogo_db
psql -h localhost -U postgres -d ordenes_db
```

## Comandos Útiles de Docker Compose

### Rebuild sin caché

```bash
docker-compose build --no-cache
```

### Ejecutar con verbose

```bash
docker-compose up --verbose
```

### Ejecutar servicio específico

```bash
docker-compose up ms-catalogo
docker-compose up ms-ordenes
```

### Inspeccionar imágenes

```bash
docker images | grep ms-
```

### Inspeccionar contenedores

```bash
docker-compose ps
```

## Solución de Problemas

### Error de conexión a base de datos

1. Verificar que PostgreSQL está corriendo:
```bash
docker-compose logs postgres
```

2. Revisar la salud del contenedor:
```bash
docker-compose ps
```

### Puertos ya ocupados

Cambiar los puertos en `docker-compose.yml`:
```yaml
ports:
  - "8090:8080"  # Cambiar 8090 por puerto disponible
```

### Limpiar todo y reiniciar

```bash
docker-compose down -v
docker-compose up -d --build
```

## Arquitectura

```
┌─────────────────────────────────────────┐
│         API Gateway (Nginx)             │
│         Puerto 80/443                   │
└─────────────────────────────────────────┘
          ↓             ↓              ↓
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│ ms-catalogo  │  │ ms-ordenes   │  │  ms-envios   │
│ Java 21      │  │ Java 21      │  │   Python     │
│ Port: 8080   │  │ Port: 8081   │  │ Port: 8082   │
└──────────────┘  └──────────────┘  └──────────────┘
        ↓                ↓
┌─────────────────────────────────┐
│     PostgreSQL (Port 5432)      │
│  - catalogo_db                  │
│  - ordenes_db                   │
└─────────────────────────────────┘
```
