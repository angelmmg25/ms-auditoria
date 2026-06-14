ms_auditoria3

Microservicio de auditoría desarrollado con Spring Boot 4, JWT, Spring Security, Flyway, MySQL y Swagger/OpenAPI.

Tecnologías utilizadas

- Java 21
- Spring Boot 4.0.6
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- Flyway
- MySQL
- Swagger / OpenAPI
- Lombok
- Docker

Características

- Autenticación mediante JWT.
- Control de acceso basado en roles.
- Gestión de usuarios.
- Registro y consulta de auditorías.
- Validación de datos con Bean Validation.
- Manejo centralizado de excepciones.
- Migraciones de base de datos con Flyway.
- Documentación interactiva mediante Swagger.

Ejecución local

Requisitos

- Java 21
- Maven
- MySQL

Configuración

Crear la base de datos:

CREATE DATABASE ms_auditoria3_db;

Configurar las credenciales en "application.properties".

Ejecutar la aplicación

mvn spring-boot:run

o desde IntelliJ IDEA ejecutando:

MsAuditoria3Application

Swagger

Documentación disponible en:

http://localhost:8080/doc/swagger-ui.html

Autenticación

Registrar usuario

POST /auth/register

Ejemplo:

{
"username": "admin",
"password": "1234",
"rol": "ADMIN"
}

Login

POST /auth/login

Ejemplo:

{
"username": "admin",
"password": "1234"
}

Respuesta:

{
"token": "jwt-token",
"tipo": "Bearer"
}

Uso del token

Agregar en las peticiones protegidas:

Authorization: Bearer <token>

Docker

El proyecto incluye:

- Dockerfile
- compose.yaml
- .dockerignore

Para construir y ejecutar:

docker compose up --build

Estructura del proyecto

controller
DTO
model
repository
service
security
config
exception

Autor

Proyecto académico desarrollado como microservicio de auditoría utilizando arquitectura por capas y buenas prácticas de Spring Boot.