# Silvia · Backend

API REST de gestión de personas, empresas, proyectos, puestos de trabajo, accesos, conocimientos, necesidades, frameworks y asignaciones.

## Stack

- **Java 23**
- **Spring Boot 3.5.6** (Web, Data JPA, Validation)
- **PostgreSQL 16**
- **springdoc-openapi** (Swagger UI)
- **H2** para los tests

## Requisitos

- JDK 23 (`JAVA_HOME` apuntando a él).
- Maven 3.9+ o el Maven incluido en IntelliJ.
- PostgreSQL 16 con una base de datos `silvia`.
- Docker (opcional) para el test de esquema PostgreSQL con Testcontainers.

## Base de datos

El proyecto usa `spring.jpa.hibernate.ddl-auto=validate`: **Hibernate no crea ni modifica el esquema**. Hay que crearlo antes de arrancar.

```bash
psql -U postgres -c "CREATE DATABASE silvia;"
psql -U postgres -d silvia -f database/schema.sql
```

Configuración por variables de entorno (valores por defecto entre paréntesis):

| Variable | Por defecto |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/silvia` |
| `DB_USER` | `postgres` |
| `DB_PASSWORD` | `postgres` |

## Arranque

```bash
mvn spring-boot:run
```

O empaquetando:

```bash
mvn package
java -jar target/demo-1.0-SNAPSHOT.jar
```

La API queda en `http://localhost:8080`.

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI en ejecución: `http://localhost:8080/v3/api-docs`
- Contrato estático: `src/main/resources/openapi.yaml`

## Tests

```bash
mvn test
```

La suite actual usa H2 en memoria (`application-test.properties`) y cubre servicios, adaptadores JPA, controladores, relaciones, CORS y contrato OpenAPI. **79 tests: 78 ejecutados y 1 omitido si no hay Docker.**

- `OpenApiContractTest` compara `src/main/resources/openapi.yaml` con los endpoints realmente publicados por Springdoc.
- `PostgresSchemaIntegrationTest` levanta PostgreSQL 16 con Testcontainers, ejecuta `database/schema.sql` y valida las entidades con `ddl-auto=validate`. Se omite automáticamente cuando Docker no está disponible.

> La validación contra PostgreSQL real queda automatizada, pero en esta máquina no se ha ejecutado porque Docker no está instalado.

## Comprobación manual

El 7 de diciembre de 2026 se validó la aplicación con PostgreSQL real y el frontend local:

- CRUD de los 11 recursos mediante la API.
- Persistencia de relaciones en personas, proyectos, accesos, frameworks y asignaciones.
- Edición y borrado en orden inverso sin dejar registros de prueba.
- Rol cliente de solo lectura en la interfaz.
- Respuesta `404` para un ID inexistente.

Esta comprobación es manual; no sustituye a una suite E2E automatizada, que sigue pendiente.

## CORS

`WebConfig` permite por defecto `http://localhost:4200` y `http://127.0.0.1:4200`, con `GET`, `POST`, `PUT`, `DELETE` y `OPTIONS`, y expone la cabecera `Location`.

Se puede sobrescribir con:

```bash
CORS_ALLOWED_ORIGINS="http://localhost:4200,https://mi-frontend.example"
```

En producción se recomienda servir frontend y API bajo el mismo origen mediante un proxy inverso.

## Orden de arranque con el frontend

1. PostgreSQL levantado y `database/schema.sql` aplicado.
2. Backend: `mvn spring-boot:run`.
3. Frontend: `npm start` (usa proxy `/api → http://localhost:8080`) o sirve `dist/` con proxy inverso.

## Estructura

```text
src/main/java/es/jccm/sescam/silvia/
  domain/            Entidades y reglas de dominio
  application/       Servicios y puertos
  infraestructure/   Controladores, adaptadores JPA, configuración web
src/main/resources/
  application.properties
  openapi.yaml
database/schema.sql
documentacion-api.md
DESIGN.md
```

## Documentación

- [`documentacion-api.md`](documentacion-api.md): endpoints, ejemplos, errores y limitaciones.
- [`DESIGN.md`](DESIGN.md): sistema de diseño visual de Sanidad Castilla-La Mancha.
- [`src/main/resources/openapi.yaml`](src/main/resources/openapi.yaml): contrato OpenAPI.

## Limitaciones conocidas

Ver la sección 7 de [`documentacion-api.md`](documentacion-api.md). En resumen:

- No hay autenticación ni autorización por roles. El frontend incluye un selector admin/cliente, pero es solo de interfaz y no protege la API.
- No hay paginación, filtros ni ordenación.
- `DELETE` de un id inexistente devuelve `204`.
- El `PUT` de persona no actualiza sus colecciones anidadas de accesos y asignaciones.
- La validación es parcial en conocimientos y necesidades.
