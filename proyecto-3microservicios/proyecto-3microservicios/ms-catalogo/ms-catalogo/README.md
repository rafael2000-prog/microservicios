# Microservicio de Catálogo

Microservicio REST desarrollado con Spring Boot 4.0.1 y Java 21.

## Características

- API RESTful completa para gestión de catálogo
- Base de datos PostgreSQL
- Validación de datos
- Serialización JSON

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
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

## Docker

```bash
docker build -t ms-catalogo:latest .
docker run -p 8080:8080 --name ms-catalogo ms-catalogo:latest
```
