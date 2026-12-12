# Clínica – Sistema de gestión de atenciones médicas

Backend REST desarrollado como Examen Final (Laboratorio N.° 14) del curso **IS-388 Construcción y Evolución de Software** (UNSCH).

## Tecnologías
- Java 25 y Spring Boot 4.2
- Spring Web, Spring Data JPA, Jakarta Validation
- Spring Security con JWT (OAuth2 Resource Server, HS256)
- Base de datos H2 en memoria
- Maven

## Arquitectura
Arquitectura por capas, organizada por dominio:

| Paquete | Contenido |
|---|---|
| `persona` | Entidades Persona, Usuario, Paciente, Empleado, Especialidad y sus repositorios |
| `atencion` | Entidad, repositorio (`@Query`), servicio, controlador y DTO (`record`) |
| `auth` | Login, generación de JWT y configuración de seguridad |
| `shared` | Excepciones, manejador global con `ProblemDetail` y datos iniciales |

## Requisitos
- JDK 25
- No requiere instalar base de datos (H2 en memoria)

## Cómo ejecutar
```bash
./mvnw spring-boot:run        # Linux / macOS
.\mvnw.cmd spring-boot:run    # Windows
```
La API queda en `http://localhost:8080`. Al arrancar, `DataInitializer` crea los datos de prueba (no hay scripts SQL: las tablas las genera Hibernate con `ddl-auto=create-drop`).

## Usuarios de prueba
| Usuario | Contraseña | Rol |
|---|---|---|
| admin | admin123 | ADMIN |
| medico | medico123 | MEDICO |
| paciente | paciente123 | PACIENTE |

## Endpoints
| Método | Ruta | Rol |
|---|---|---|
| POST | `/api/auth/login` | Público |
| GET | `/api/atenciones` (paginado) | ADMIN |
| GET | `/api/atenciones/mias` | PACIENTE |
| POST | `/api/atenciones` | ADMIN, MEDICO |
| PUT | `/api/atenciones/{id}` | ADMIN, MEDICO |
| DELETE | `/api/atenciones/{id}` | ADMIN |
| GET | `/api/atenciones/por-fecha?fecha=YYYY-MM-DD` | ADMIN, MEDICO |
| GET | `/api/atenciones/por-medico/{id}` | ADMIN, MEDICO |

Las dos últimas usan consultas personalizadas con `@Query`.

## Pruebas con Postman
Importar `Clinica.postman_collection.json`. Ejecutar primero las peticiones 01, 02 y 03 (login), que guardan los tokens automáticamente.

## Errores
Las respuestas de error siguen el formato `ProblemDetail` (RFC 9457): 400 (validación), 401, 403, 404 y 409 (regla de negocio).

## Autor
Royer Asto Curo – Escuela Profesional de Ingeniería de Sistemas, UNSCH.
