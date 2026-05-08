# Backend Spring Boot

## Requisitos

- Java 17+
- Maven 3.9+ o usar Maven Wrapper si lo agregas desde Spring Initializr

## Ejecutar con H2

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

## Swagger

http://localhost:8080/docs

## Usuario inicial

```text
usuario: admin@correo.cl
contraseña: 12345678
```

## Endpoints

```text
POST /auth/login
POST /auth/recover-password

GET    /api/v1/tasks
POST   /api/v1/tasks
GET    /api/v1/tasks/{id}
PUT    /api/v1/tasks/{id}
DELETE /api/v1/tasks/{id}

GET    /api/v1/users
POST   /api/v1/users

GET    /api/v1/roles
POST   /api/v1/roles
```
