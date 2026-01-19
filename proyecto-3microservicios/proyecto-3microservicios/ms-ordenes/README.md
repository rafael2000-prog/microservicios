# Microservicio de Órdenes con Jakarta EE

Microservicio REST desarrollado con Spring Boot 4.0.1, Java 21 y Jakarta EE 10.

## Características

- API RESTful completa para gestión de órdenes
- Soporte de Jakarta EE 10 (jakarta.persistence, jakarta.validation)
- Base de datos PostgreSQL
- Validación de datos con Jakarta Validation
- Serialización JSON con Jakarta JSON-B

## Requisitos

- Java 21
- Maven 3.9+
- Docker y Docker Compose
- PostgreSQL

## Construcción

```bash
mvn clean package
```

## Ejecución

```bash
java -jar target/ms-ordenes-0.0.1-SNAPSHOT.jar
```

## API Endpoints

- `GET /api/ordenes` - Obtener todas las órdenes
- `GET /api/ordenes/{id}` - Obtener orden por ID
- `GET /api/ordenes/numero/{numeroOrden}` - Obtener orden por número
- `GET /api/ordenes/cliente/{clienteId}` - Obtener órdenes de un cliente
- `POST /api/ordenes` - Crear nueva orden
- `PUT /api/ordenes/{id}` - Actualizar orden
- `DELETE /api/ordenes/{id}` - Eliminar orden

## Docker

```bash
docker build -t ms-ordenes:latest .
docker run -p 8081:8081 --name ms-ordenes ms-ordenes:latest
```
