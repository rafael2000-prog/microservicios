# Proyecto: Microservicios en Java y Python

Este proyecto implementa una arquitectura de microservicios con tres componentes principales:

## 📋 Descripción General

Un sistema de microservicios escalable que incluye:
- **ms-catalogo**: Servicio de catálogo en Java 21 con Spring Boot
- **ms-ordenes**: Servicio de órdenes en Java 21 con Jakarta EE
- **ms-envios**: Servicio de envíos en Python
- **API Gateway**: Nginx como puerta de entrada
- **Base de Datos**: PostgreSQL compartida

## 🏗️ Estructura del Proyecto

```
proyecto-3microservicios/
├── api-gateway/              # Configuración de Nginx
│   └── nginx.conf
├── ms-catalogo/              # Microservicio Catálogo
│   └── ms-catalogo/
│       ├── pom.xml
│       ├── Dockerfile        # Multi-stage build
│       ├── src/
│       └── target/
├── ms-ordenes/               # Microservicio Órdenes
│   ├── pom.xml               # Con dependencias Jakarta EE
│   ├── Dockerfile            # Multi-stage build
│   └── src/
├── ms-envios/                # Microservicio Envíos (Python)
│   ├── requirements.txt
│   ├── Dockerfile
│   └── app/
├── docker-compose.yml        # Orquestación de servicios
├── build.sh                  # Script de compilación (Linux/Mac)
├── build.bat                 # Script de compilación (Windows)
└── INSTRUCCIONES_BUILD.md    # Guía completa
```

## 🚀 Inicio Rápido

### Compilar todos los servicios

**Windows:**
```bash
.\build.bat
```

**Linux/Mac:**
```bash
bash build.sh
```

### Ejecutar con Docker Compose

```bash
# Construir imágenes
docker-compose build

# Iniciar servicios
docker-compose up -d

# Ver logs
docker-compose logs -f
```

## 🐳 Puertos y URLs

| Servicio | URL | Puerto |
|----------|-----|--------|
| Catálogo | http://localhost:8080 | 8080 |
| Órdenes | http://localhost:8081 | 8081 |
| Envíos | http://localhost:8082 | 8082 |
| API Gateway | http://localhost | 80 |
| PostgreSQL | localhost:5432 | 5432 |

## 📦 Dependencias Principales

### ms-catalogo
- **Runtime:** Java 21 (Eclipse Temurin)
- **Framework:** Spring Boot 4.0.1
- **ORM:** Hibernate/JPA
- **BD:** PostgreSQL 15

### ms-ordenes
- **Runtime:** Java 21 (Eclipse Temurin)
- **Framework:** Spring Boot 4.0.1
- **Specs:** Jakarta EE 10
- **ORM:** Hibernate/JPA
- **Serialización:** Jakarta JSON-B/JSON-P
- **BD:** PostgreSQL 15

### ms-envios
- **Runtime:** Python 3.11+
- **Framework:** FastAPI (si aplica)
- **BD:** PostgreSQL 15

## 🛠️ Stack Tecnológico

### Backend
- **Java 21** - LTS (Long Term Support)
- **Spring Boot 4.0.1** - Último microframework
- **Jakarta EE 10** - Estándar empresarial
- **Maven 3.9.6** - Build automation
- **Gradle** - Alternativa de build

### DevOps
- **Docker** - Containerización
- **Docker Compose** - Orquestación local
- **Nginx** - API Gateway/Reverse Proxy

### Base de Datos
- **PostgreSQL 15** - Base de datos relacional

## 📝 APIs Principales

### Catálogo (`/api/catalogo`)
- `GET /` - Obtener todos los productos
- `GET /{id}` - Obtener producto por ID
- `POST /` - Crear nuevo producto
- `PUT /{id}` - Actualizar producto
- `DELETE /{id}` - Eliminar producto

### Órdenes (`/api/ordenes`)
- `GET /` - Obtener todas las órdenes
- `GET /{id}` - Obtener orden por ID
- `GET /numero/{numeroOrden}` - Buscar por número
- `GET /cliente/{clienteId}` - Órdenes de cliente
- `POST /` - Crear nueva orden
- `PUT /{id}` - Actualizar orden
- `DELETE /{id}` - Eliminar orden

## 🔐 Seguridad y Configuración

### Variables de Entorno (docker-compose.yml)

**PostgreSQL:**
```yaml
POSTGRES_USER: postgres
POSTGRES_PASSWORD: postgres
POSTGRES_DB: postgres
```

**Microservicios:**
```yaml
SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/[db_name]
SPRING_DATASOURCE_USERNAME: postgres
SPRING_DATASOURCE_PASSWORD: postgres
SPRING_JPA_HIBERNATE_DDL_AUTO: update
```

## 📚 Documentación Adicional

Ver [INSTRUCCIONES_BUILD.md](INSTRUCCIONES_BUILD.md) para:
- Compilación detallada
- Construcción de imágenes Docker
- Comandos útiles
- Solución de problemas
- Acceso a base de datos

## 🎯 Próximos Pasos

- [ ] Implementar autenticación (OAuth2/JWT)
- [ ] Configurar logging centralizado (ELK)
- [ ] Añadir health checks
- [ ] Implementar circuit breakers
- [ ] Configurar monitoring (Prometheus/Grafana)
- [ ] Documentación OpenAPI/Swagger
- [ ] Tests de integración

## 📄 Licencia

Proyecto educativo - Libre de usar

## 👤 Autor

Desarrollado como sistema de microservicios multi-stack

---

**Última actualización:** Enero 2026
