# Foro Hub API

## 📖 Descripción

**Foro Hub** es una API RESTful desarrollada con **Spring Boot** que simula la funcionalidad de un foro de discusión. Permite a los usuarios:
* Crear, listar, actualizar y eliminar tópicos de discusión.
* Gestionar usuarios y cursos.
* Autenticarse de forma segura mediante **JWT (JSON Web Token)**.
* Validar datos de entrada y manejar errores de forma centralizada.

Este proyecto aplica las mejores prácticas de desarrollo backend, incluyendo migraciones de base de datos con Flyway y documentación automática con Swagger/OpenAPI.

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 17+)
* **Framework:** Spring Boot 3
* **Base de Datos:** MySQL
* **Persistencia:** Spring Data JPA / Hibernate
* **Seguridad:** Spring Security + JWT (Auth0)
* **Migraciones:** Flyway
* **Documentación:** SpringDoc (Swagger UI)
* **Herramientas:** Maven, Lombok, Insomnia/Postman

## 🔐 Autenticación y Pruebas

La API está protegida. Para acceder a los endpoints (excepto Login y Swagger), necesitas un **Token Bearer**.

### 1. Usuarios de Prueba (Pre-cargados)
Puedes usar estas credenciales para iniciar sesión:

| Email | Contraseña |
| :--- | :--- |
| `juan@email.com` | `123456` |
| `maria@email.com` | `123456` |
| `carlos@email.com` | `123456` |

### 2. Obtener Token
Haz una petición **POST** a `/login` con el siguiente cuerpo JSON:
```json
{
  "email": "juan@email.com",
  "contrasena": "123456"
}