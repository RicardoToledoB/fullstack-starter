# Fullstack Starter Spring Boot + Angular Material

Plantilla base para iniciar proyectos con:

- Backend Spring Boot
- JWT
- JPA / Hibernate
- H2 / MariaDB / PostgreSQL
- API versionada `/api/v1`
- Frontend Angular Material
- Interceptor JWT
- Postman Collection

## Estructura

```text
backend/
frontend/
postman/
docs/
```

## Levantar backend

```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Swagger:

```text
http://localhost:8080/docs
```

Usuario inicial:

```text
admin@correo.cl
12345678
```

## Levantar frontend

```bash
cd frontend
npm install
npm start
```

Frontend:

```text
http://localhost:4200
```

## Endpoints estándar

```text
POST /auth/login
POST /auth/recover-password

/api/v1/tasks
/api/v1/users
/api/v1/roles
```
