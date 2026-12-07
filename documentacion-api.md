# Documentación de la API — Silvia

> **Versión:** 1.0.0
> **URL base local:** `http://localhost:8080`
> **Formato:** JSON (`application/json`, UTF-8)
> **Autenticación:** ninguna configurada actualmente
> **Documento generado a partir de:** controladores REST, entidades JPA, mapper de dominio, manejador global de errores y la especificación `src/main/resources/openapi.yaml`.

La API expone **11 recursos** con un patrón CRUD homogéneo: **66 operaciones HTTP** en total (6 por recurso).

---

## Índice

1. [Resumen de recursos](#1-resumen-de-recursos)
2. [Puesta en marcha y herramientas](#2-puesta-en-marcha-y-herramientas)
3. [Convenciones de la API](#3-convenciones-de-la-api)
4. [Patrón CRUD común](#4-patrón-crud-común)
5. [Endpoints por recurso](#5-endpoints-por-recurso)
   - [5.1. Empresas](#51-empresas)
   - [5.2. Puestos de trabajo](#52-puestos-de-trabajo)
   - [5.3. Frameworks instalados](#53-frameworks-instalados)
   - [5.4. Personas](#54-personas)
   - [5.5. Accesos al sistema](#55-accesos-al-sistema)
   - [5.6. Asignaciones a proyectos](#56-asignaciones-a-proyectos)
   - [5.7. Proyectos](#57-proyectos)
   - [5.8. Conocimientos de negocio](#58-conocimientos-de-negocio)
   - [5.9. Conocimientos técnicos](#59-conocimientos-técnicos)
   - [5.10. Necesidades de acceso](#510-necesidades-de-acceso)
   - [5.11. Necesidades de herramientas](#511-necesidades-de-herramientas)
6. [Errores y códigos HTTP](#6-errores-y-códigos-http)
7. [Limitaciones conocidas y comportamiento real](#7-limitaciones-conocidas-y-comportamiento-real)
8. [Ejemplos de cliente](#8-ejemplos-de-cliente)
9. [Apéndice: modelo de datos](#9-apéndice-modelo-de-datos)

---

## 1. Resumen de recursos

| Recurso | Prefijo | Descripción |
|---|---|---|
| Empresas | `/api/empresas` | Empresas asociadas a personas |
| Puestos de trabajo | `/api/puestos-trabajo` | Equipos y entornos de trabajo |
| Frameworks instalados | `/api/frameworks-instalados` | Frameworks y versiones |
| Personas | `/api/personas` | Personas del sistema |
| Accesos al sistema | `/api/accesos-sistema` | Accesos y grupos funcionales |
| Asignaciones a proyectos | `/api/asignaciones-proyecto` | Relación persona–proyecto |
| Proyectos | `/api/proyectos` | Proyectos gestionados |
| Conocimientos de negocio | `/api/conocimientos-negocio` | Enlaces y gestores documentales |
| Conocimientos técnicos | `/api/conocimientos-tecnico` | Lenguajes, frameworks y BD |
| Necesidades de acceso | `/api/necesidades-acceso` | Accesos necesarios por proyecto |
| Necesidades de herramientas | `/api/necesidades-herramientas` | IDE, gestor, Maven y visor de BD |

> **Atención al singular:** el recurso de conocimientos técnicos usa `/api/conocimientos-tecnico` (sin “s” final en “tecnico”), tal como está implementado en el controlador.

### Operaciones disponibles por recurso

Todos los recursos exponen exactamente estas seis operaciones, sustituyendo `{recurso}` por el prefijo correspondiente:

| Método | Ruta | Acción |
|---|---|---|
| `POST` | `/api/{recurso}` | Crear |
| `GET` | `/api/{recurso}` | Listar todos |
| `GET` | `/api/{recurso}/{id}` | Obtener por ID |
| `GET` | `/api/{recurso}/{id}/exists` | Comprobar existencia |
| `PUT` | `/api/{recurso}/{id}` | Actualizar |
| `DELETE` | `/api/{recurso}/{id}` | Eliminar |

---

## 2. Puesta en marcha y herramientas

### Requisitos

- Java 23
- Maven
- PostgreSQL accesible

### Configuración

La aplicación lee la conexión de variables de entorno (`src/main/resources/application.properties`):

| Variable | Valor por defecto |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/silvia` |
| `DB_USER` | `postgres` |
| `DB_PASSWORD` | `postgres` |

La configuración usa `spring.jpa.hibernate.ddl-auto=validate`, por lo que **el esquema de base de datos debe existir previamente**. Hibernate valida las tablas, pero no las crea.

### Arranque

```bash
mvn spring-boot:run
```

O compilando y ejecutando el JAR:

```bash
mvn clean package
java -jar target/demo-1.0-SNAPSHOT.jar
```

### Swagger UI y OpenAPI

Con la aplicación arrancada:

| Herramienta | URL |
|---|---|
| Swagger UI | `http://localhost:8080/swagger-ui.html` |
| OpenAPI JSON | `http://localhost:8080/v3/api-docs` |

> En el perfil de test (`application-test.properties`) Springdoc está deshabilitado y se usa H2 en memoria con `create-drop`.

### Tests

```bash
mvn test
```

El test de integración `ControllersSmokeIntegrationTest` recorre el ciclo CRUD completo de los 11 controladores.

---

## 3. Convenciones de la API

### 3.1. Formato

- Todas las peticiones y respuestas usan **JSON** con nombres de campo en **camelCase**.
- La cabecera recomendada es `Content-Type: application/json`.
- No hay versionado en la URL (`/v1/...`); la versión declarada es `1.0.0`.
- La API no usa autenticación, tokens ni sesiones. **No debe exponerse fuera de una red controlada sin añadir seguridad.**

### 3.2. Identificadores

- Los identificadores son enteros de 64 bits (`Long`), generados por la base de datos con `GenerationType.IDENTITY`.
- Los objetos devueltos por `GET` incluyen su campo `id`. El `POST` devuelve el identificador generado como número JSON.
- No existen endpoints de búsqueda por nombre, filtros, ordenación ni paginación. Los listados devuelven todos los registros.

### 3.3. Respuesta de creación

`POST` devuelve:

- Código `201 Created`.
- Cabecera `Location: /{id}` (ruta relativa, no incluye `/api/...`).
- Cuerpo con el ID como número JSON, no como objeto:

```http
HTTP/1.1 201 Created
Location: /42
Content-Type: application/json

42
```

### 3.4. Actualización

`PUT /{id}` **reemplaza el recurso completo**. No es una actualización parcial: los campos omitidos se guardan como `null` en los recursos que persisten todos sus campos. No existe `PATCH`.

### 3.5. Eliminación

`DELETE /{id}` devuelve `204 No Content` si el recurso existía. Si el ID no existe, la implementación actual de Spring Data JPA **ignora la operación y también devuelve `204`**, por lo que el borrado es idempotente en la práctica.

### 3.6. Validación declarativa

Los controladores validan el cuerpo con `@Valid` y los objetos de dominio usan `@NotBlank`, `@NotNull` y `@Size`. Esto implica:

- Los campos obligatorios ausentes o vacíos devuelven `400 Bad Request` con `error: "Validacion fallida"`.
- Un JSON mal formado o un cuerpo vacío devuelve `400 Bad Request` con `error: "Solicitud invalida"`.
- Las relaciones obligatorias deben indicarse con su `id` (por ejemplo, `"empresa": {"id": 1}`). Si el `id` no existe, el adaptador devuelve `400`.
- Los errores de integridad de la base de datos se traducen a `409 Conflict`.

### 3.7. CORS

La API configura CORS para que el frontend Angular pueda consumirla desde otro origen. Por defecto se permiten `http://localhost:4200` y `http://127.0.0.1:4200`, con los métodos `GET`, `POST`, `PUT`, `DELETE` y `OPTIONS`. La lista se puede sobrescribir con la variable de entorno `CORS_ALLOWED_ORIGINS` (orígenes separados por comas).

La configuración está en `WebConfig` y expone la cabecera `Location` para que el cliente pueda leer el identificador devuelto por el `POST`. En producción se recomienda servir frontend y API bajo el mismo origen mediante un proxy inverso; CORS solo es necesario cuando se usan orígenes distintos.

---

## 4. Patrón CRUD común

Todos los recursos siguen el mismo contrato. Los ejemplos usan `empresas`, pero el comportamiento es idéntico para los demás prefijos.

### 4.1. Crear

```http
POST /api/empresas
Content-Type: application/json

{
  "nombre": "Acme S.L."
}
```

Respuesta:

```http
201 Created
Location: /1
Content-Type: application/json

1
```

### 4.2. Listar

```http
GET /api/empresas
```

Respuesta:

```json
[
  {
    "id": 1,
    "nombre": "Acme S.L."
  }
]
```

### 4.3. Obtener por ID

```http
GET /api/empresas/1
```

Respuesta:

```json
{
  "id": 1,
  "nombre": "Acme S.L."
}
```

Si no existe:

```http
404 Not Found
Content-Type: application/json

{
  "error": "No encontrado",
  "mensaje": null
}
```

### 4.4. Comprobar existencia

```http
GET /api/empresas/1/exists
```

Respuesta:

```json
true
```

Si no existe:

```json
false
```

### 4.5. Actualizar

```http
PUT /api/empresas/1
Content-Type: application/json

{
  "nombre": "Acme Renombrada S.L."
}
```

Respuesta:

```http
204 No Content
```

Si el ID no existe:

```http
404 Not Found

{
  "error": "No encontrado",
  "mensaje": "No existe la entidad con id: 1"
}
```

### 4.6. Eliminar

```http
DELETE /api/empresas/1
```

Respuesta:

```http
204 No Content
```

---

## 5. Endpoints por recurso

### 5.1. Empresas

**Prefijo:** `/api/empresas`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/empresas` | Crear empresa | `201` + ID |
| `GET` | `/api/empresas` | Listar empresas | `200` + array |
| `GET` | `/api/empresas/{id}` | Obtener empresa | `200` + objeto / `404` |
| `GET` | `/api/empresas/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/empresas/{id}` | Actualizar empresa | `204` / `404` |
| `DELETE` | `/api/empresas/{id}` | Eliminar empresa | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `nombre` | `string` | Nombre de la empresa |

**Crear:**

```json
{
  "nombre": "Acme S.L."
}
```

**Respuesta de `GET /api/empresas/1`:**

```json
{
  "id": 1,
  "nombre": "Acme S.L."
}
```

**Persistencia:** completa. Es el recurso más simple y todos sus campos se guardan y recuperan.

---

### 5.2. Puestos de trabajo

**Prefijo:** `/api/puestos-trabajo`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/puestos-trabajo` | Crear puesto | `201` + ID |
| `GET` | `/api/puestos-trabajo` | Listar puestos | `200` + array |
| `GET` | `/api/puestos-trabajo/{id}` | Obtener puesto | `200` + objeto / `404` |
| `GET` | `/api/puestos-trabajo/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/puestos-trabajo/{id}` | Actualizar puesto | `204` / `404` |
| `DELETE` | `/api/puestos-trabajo/{id}` | Eliminar puesto | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `sistemaOperativo` | `string` | Sistema operativo |
| `versionSO` | `string` | Versión del sistema operativo |
| `frameworksInstalados` | `FrameworkInstalado[]` | Lista de frameworks |
| `ip` | `string` | Dirección IP del puesto |

**Crear:**

```json
{
  "sistemaOperativo": "Windows",
  "versionSO": "11 Pro",
  "frameworksInstalados": [
    {
      "nombre": "Spring Boot",
      "version": "3.5.6"
    }
  ],
  "ip": "10.0.0.15"
}
```

**Respuesta de `GET /api/puestos-trabajo/1`:**

```json
{
  "id": 1,
  "sistemaOperativo": "Windows",
  "versionSO": "11 Pro",
  "frameworksInstalados": [
    {
      "id": 1,
      "nombre": "Spring Boot",
      "version": "3.5.6",
      "puestoTrabajo": {
        "id": 1,
        "sistemaOperativo": "Windows",
        "versionSO": "11 Pro",
        "ip": "10.0.0.15"
      }
    }
  ],
  "ip": "10.0.0.15"
}
```

**Persistencia:** `frameworksInstalados` se guarda en la tabla `framework_instalado` con el `puesto_trabajo_id` del puesto. Los frameworks también se pueden gestionar con `/api/frameworks-instalados`, indicando siempre `puestoTrabajo.id`.

---

### 5.3. Frameworks instalados

**Prefijo:** `/api/frameworks-instalados`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/frameworks-instalados` | Crear framework | `201` + ID |
| `GET` | `/api/frameworks-instalados` | Listar frameworks | `200` + array |
| `GET` | `/api/frameworks-instalados/{id}` | Obtener framework | `200` + objeto / `404` |
| `GET` | `/api/frameworks-instalados/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/frameworks-instalados/{id}` | Actualizar framework | `204` / `404` |
| `DELETE` | `/api/frameworks-instalados/{id}` | Eliminar framework | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `puestoTrabajo` | `PuestoTrabajo` | Obligatorio; basta con `{"id": <id>}` |
| `nombre` | `string` | Nombre del framework |
| `version` | `string` | Versión |

**Crear:**

```json
{
  "nombre": "Spring Boot",
  "version": "3.5.6",
  "puestoTrabajo": {
    "id": 1
  }
}
```

**Respuesta de `GET /api/frameworks-instalados/1`:**

```json
{
  "id": 1,
  "nombre": "Spring Boot",
  "version": "3.5.6",
  "puestoTrabajo": {
    "id": 1,
    "sistemaOperativo": "Windows",
    "versionSO": "11 Pro",
    "ip": "10.0.0.15"
  }
}
```

**Validación:** `puestoTrabajo.id` es obligatorio y debe existir; en caso contrario la API devuelve `400`. Los frameworks creados desde `/api/puestos-trabajo` se asocian automáticamente al puesto.

---

### 5.4. Personas

**Prefijo:** `/api/personas`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/personas` | Crear persona | `201` + ID |
| `GET` | `/api/personas` | Listar personas | `200` + array |
| `GET` | `/api/personas/{id}` | Obtener persona | `200` + objeto / `404` |
| `GET` | `/api/personas/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/personas/{id}` | Actualizar persona | `204` / `404` |
| `DELETE` | `/api/personas/{id}` | Eliminar persona | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `nombre` | `string` | Obligatorio |
| `empresa` | `Empresa` | Obligatorio; basta con `{"id": <id>}` |
| `puestoTrabajo` | `PuestoTrabajo` | Obligatorio; basta con `{"id": <id>}` |
| `accesos` | `AccesoSistema[]` | Opcional; los accesos sin `id` se asocian automáticamente a la persona |

**Crear:**

```json
{
  "nombre": "Ana Pérez",
  "empresa": {
    "id": 1
  },
  "puestoTrabajo": {
    "id": 1
  },
  "accesos": [
    {
      "sistema": "SMAX",
      "grupoFuncional": "Desarrollo"
    }
  ]
}
```

**Respuesta de `GET /api/personas/1`:**

```json
{
  "id": 1,
  "nombre": "Ana Pérez",
  "empresa": {
    "id": 1,
    "nombre": "Acme S.L."
  },
  "puestoTrabajo": {
    "id": 1,
    "sistemaOperativo": "Windows",
    "versionSO": "11 Pro",
    "frameworksInstalados": [],
    "ip": "10.0.0.15"
  },
  "accesos": [
    {
      "id": 1,
      "sistema": "SMAX",
      "grupoFuncional": "Desarrollo",
      "persona": {
        "id": 1,
        "nombre": "Ana Pérez"
      }
    }
  ]
}
```

**Persistencia:** `empresa_id` y `puesto_trabajo_id` son obligatorios. Los accesos anidados se guardan en `acceso_sistema` y se devuelven en el `GET`. Las asignaciones se gestionan con `/api/asignaciones-proyecto` y se omiten en la respuesta de persona para evitar ciclos.

---

### 5.5. Accesos al sistema

**Prefijo:** `/api/accesos-sistema`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/accesos-sistema` | Crear acceso | `201` + ID |
| `GET` | `/api/accesos-sistema` | Listar accesos | `200` + array |
| `GET` | `/api/accesos-sistema/{id}` | Obtener acceso | `200` + objeto / `404` |
| `GET` | `/api/accesos-sistema/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/accesos-sistema/{id}` | Actualizar acceso | `204` / `404` |
| `DELETE` | `/api/accesos-sistema/{id}` | Eliminar acceso | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `persona` | `Persona` | Obligatorio; basta con `{"id": <id>}` |
| `sistema` | `string` | Sistema al que se accede (SMAX, LDAP, VPN, etc.) |
| `grupoFuncional` | `string` | Grupo funcional asociado |

**Crear:**

```json
{
  "sistema": "SMAX",
  "grupoFuncional": "Desarrollo",
  "persona": {
    "id": 1
  }
}
```

**Respuesta de `GET /api/accesos-sistema/1`:**

```json
{
  "id": 1,
  "sistema": "SMAX",
  "grupoFuncional": "Desarrollo",
  "persona": {
    "id": 1,
    "nombre": "Ana Pérez"
  }
}
```

**Validación:** `persona.id` es obligatorio y debe existir; en caso contrario la API devuelve `400`.

---

### 5.6. Asignaciones a proyectos

**Prefijo:** `/api/asignaciones-proyecto`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/asignaciones-proyecto` | Crear asignación | `201` + ID |
| `GET` | `/api/asignaciones-proyecto` | Listar asignaciones | `200` + array |
| `GET` | `/api/asignaciones-proyecto/{id}` | Obtener asignación | `200` + objeto / `404` |
| `GET` | `/api/asignaciones-proyecto/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/asignaciones-proyecto/{id}` | Actualizar asignación | `204` / `404` |
| `DELETE` | `/api/asignaciones-proyecto/{id}` | Eliminar asignación | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `persona` | `Persona` | Obligatorio; basta con `{"id": <id>}` |
| `proyecto` | `Proyecto` | Obligatorio; basta con `{"id": <id>}` |

**Crear:**

```json
{
  "persona": {
    "id": 1
  },
  "proyecto": {
    "id": 1
  }
}
```

**Respuesta de `GET /api/asignaciones-proyecto/1`:**

```json
{
  "id": 1,
  "persona": {
    "id": 1,
    "nombre": "Ana Pérez"
  },
  "proyecto": {
    "id": 1,
    "nombre": "Portal Silvia"
  }
}
```

**Validación:** `persona.id` y `proyecto.id` son obligatorios y deben existir; en caso contrario la API devuelve `400`.

---

### 5.7. Proyectos

**Prefijo:** `/api/proyectos`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/proyectos` | Crear proyecto | `201` + ID |
| `GET` | `/api/proyectos` | Listar proyectos | `200` + array |
| `GET` | `/api/proyectos/{id}` | Obtener proyecto | `200` + objeto / `404` |
| `GET` | `/api/proyectos/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/proyectos/{id}` | Actualizar proyecto | `204` / `404` |
| `DELETE` | `/api/proyectos/{id}` | Eliminar proyecto | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `nombre` | `string` | Obligatorio |
| `conocimientoNegocio` | `ConocimientoNegocio` | Obligatorio; `{"id": <id>}` o un objeto completo sin `id` |
| `conocimientoTecnico` | `ConocimientoTecnico` | Obligatorio; `{"id": <id>}` o un objeto completo sin `id` |
| `necesidadesAcceso` | `NecesidadesAcceso` | Obligatorio; `{"id": <id>}` o un objeto completo sin `id` |
| `necesidadesHerramientas` | `NecesidadesHerramientas` | Obligatorio; `{"id": <id>}` o un objeto completo sin `id` |

**Crear:**

```json
{
  "nombre": "Portal Silvia",
  "conocimientoNegocio": {
    "urlTaiga": "https://taiga.example.com/proyecto",
    "urlAtispedia": "https://atispedia.example.com/proyecto",
    "gestoresDocumentales": [
      "SharePoint"
    ]
  },
  "conocimientoTecnico": {
    "lenguajes": [
      "Java"
    ],
    "frameworks": [
      "Spring Boot"
    ],
    "baseDatos": "PostgreSQL"
  },
  "necesidadesAcceso": {
    "accesos": [
      "VPN",
      "GitLab"
    ],
    "gruposFuncionales": [
      "Desarrollo"
    ]
  },
  "necesidadesHerramientas": {
    "ide": "IntelliJ IDEA",
    "gestorProyecto": "Jira",
    "configuracionMaven": "Maven",
    "visorBaseDatos": "DBeaver"
  }
}
```

**Respuesta de `GET /api/proyectos/1`:**

```json
{
  "id": 1,
  "nombre": "Portal Silvia",
  "conocimientoNegocio": {
    "id": 1,
    "urlTaiga": "https://taiga.example.com/proyecto",
    "urlAtispedia": "https://atispedia.example.com/proyecto",
    "gestoresDocumentales": [
      "SharePoint"
    ]
  },
  "conocimientoTecnico": {
    "id": 1,
    "lenguajes": [
      "Java"
    ],
    "frameworks": [
      "Spring Boot"
    ],
    "baseDatos": "PostgreSQL"
  },
  "necesidadesAcceso": {
    "id": 1,
    "accesos": [
      "VPN",
      "GitLab"
    ],
    "gruposFuncionales": [
      "Desarrollo"
    ]
  },
  "necesidadesHerramientas": {
    "id": 1,
    "ide": "IntelliJ IDEA",
    "gestorProyecto": "Jira",
    "configuracionMaven": "Maven",
    "visorBaseDatos": "DBeaver"
  }
}
```

**Persistencia:** las cuatro relaciones se guardan como FKs (`conocimiento_negocio_id`, `conocimiento_tecnico_id`, `necesidades_acceso_id`, `necesidades_herramientas_id`) y se devuelven en el `GET`. Si se envía un objeto completo sin `id`, se crea el recurso relacionado; si se envía `{id}`, debe existir. Las asignaciones se gestionan con `/api/asignaciones-proyecto` y se omiten en la respuesta del proyecto.

---

### 5.8. Conocimientos de negocio

**Prefijo:** `/api/conocimientos-negocio`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/conocimientos-negocio` | Crear conocimiento | `201` + ID |
| `GET` | `/api/conocimientos-negocio` | Listar conocimientos | `200` + array |
| `GET` | `/api/conocimientos-negocio/{id}` | Obtener conocimiento | `200` + objeto / `404` |
| `GET` | `/api/conocimientos-negocio/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/conocimientos-negocio/{id}` | Actualizar conocimiento | `204` / `404` |
| `DELETE` | `/api/conocimientos-negocio/{id}` | Eliminar conocimiento | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `urlTaiga` | `string` | URL del proyecto en Taiga |
| `urlAtispedia` | `string` | URL en Atispedia |
| `gestoresDocumentales` | `string[]` | Nombres de gestores documentales |

**Crear:**

```json
{
  "urlTaiga": "https://taiga.example.com/proyecto",
  "urlAtispedia": "https://atispedia.example.com/proyecto",
  "gestoresDocumentales": [
    "SharePoint",
    "Alfresco"
  ]
}
```

**Respuesta de `GET /api/conocimientos-negocio/1`:**

```json
{
  "id": 1,
  "urlTaiga": "https://taiga.example.com/proyecto",
  "urlAtispedia": "https://atispedia.example.com/proyecto",
  "gestoresDocumentales": [
    "SharePoint",
    "Alfresco"
  ]
}
```

**Persistencia:** completa. La lista se guarda en la tabla hija `conocimiento_negocio_gestor_documental`.

---

### 5.9. Conocimientos técnicos

**Prefijo:** `/api/conocimientos-tecnico`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/conocimientos-tecnico` | Crear conocimiento técnico | `201` + ID |
| `GET` | `/api/conocimientos-tecnico` | Listar conocimientos técnicos | `200` + array |
| `GET` | `/api/conocimientos-tecnico/{id}` | Obtener conocimiento técnico | `200` + objeto / `404` |
| `GET` | `/api/conocimientos-tecnico/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/conocimientos-tecnico/{id}` | Actualizar conocimiento técnico | `204` / `404` |
| `DELETE` | `/api/conocimientos-tecnico/{id}` | Eliminar conocimiento técnico | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `lenguajes` | `string[]` | Lenguajes de programación |
| `frameworks` | `string[]` | Frameworks utilizados |
| `baseDatos` | `string` | Base de datos principal |

**Crear:**

```json
{
  "lenguajes": [
    "Java",
    "TypeScript"
  ],
  "frameworks": [
    "Spring Boot",
    "Angular"
  ],
  "baseDatos": "PostgreSQL"
}
```

**Respuesta de `GET /api/conocimientos-tecnico/1`:**

```json
{
  "id": 1,
  "lenguajes": [
    "Java",
    "TypeScript"
  ],
  "frameworks": [
    "Spring Boot",
    "Angular"
  ],
  "baseDatos": "PostgreSQL"
}
```

**Persistencia:** completa. `lenguajes` y `frameworks` se guardan en tablas hijas.

---

### 5.10. Necesidades de acceso

**Prefijo:** `/api/necesidades-acceso`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/necesidades-acceso` | Crear necesidad | `201` + ID |
| `GET` | `/api/necesidades-acceso` | Listar necesidades | `200` + array |
| `GET` | `/api/necesidades-acceso/{id}` | Obtener necesidad | `200` + objeto / `404` |
| `GET` | `/api/necesidades-acceso/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/necesidades-acceso/{id}` | Actualizar necesidad | `204` / `404` |
| `DELETE` | `/api/necesidades-acceso/{id}` | Eliminar necesidad | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `accesos` | `string[]` | Accesos necesarios (VPN, LDAP, OpenShift, GitLab…) |
| `gruposFuncionales` | `string[]` | Grupos que proporcionan esos accesos (SMAX…) |

**Crear:**

```json
{
  "accesos": [
    "VPN",
    "GitLab",
    "OpenShift"
  ],
  "gruposFuncionales": [
    "Desarrollo",
    "Operaciones"
  ]
}
```

**Respuesta de `GET /api/necesidades-acceso/1`:**

```json
{
  "id": 1,
  "accesos": [
    "VPN",
    "GitLab",
    "OpenShift"
  ],
  "gruposFuncionales": [
    "Desarrollo",
    "Operaciones"
  ]
}
```

**Persistencia:** completa. Ambas listas se guardan en tablas hijas.

---

### 5.11. Necesidades de herramientas

**Prefijo:** `/api/necesidades-herramientas`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/necesidades-herramientas` | Crear necesidad | `201` + ID |
| `GET` | `/api/necesidades-herramientas` | Listar necesidades | `200` + array |
| `GET` | `/api/necesidades-herramientas/{id}` | Obtener necesidad | `200` + objeto / `404` |
| `GET` | `/api/necesidades-herramientas/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/necesidades-herramientas/{id}` | Actualizar necesidad | `204` / `404` |
| `DELETE` | `/api/necesidades-herramientas/{id}` | Eliminar necesidad | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `ide` | `string` | Entorno de desarrollo |
| `gestorProyecto` | `string` | Gestor de proyectos |
| `configuracionMaven` | `string` | Configuración de Maven |
| `visorBaseDatos` | `string` | Visor de base de datos |

**Crear:**

```json
{
  "ide": "IntelliJ IDEA",
  "gestorProyecto": "Jira",
  "configuracionMaven": "Maven",
  "visorBaseDatos": "DBeaver"
}
```

**Respuesta de `GET /api/necesidades-herramientas/1`:**

```json
{
  "id": 1,
  "ide": "IntelliJ IDEA",
  "gestorProyecto": "Jira",
  "configuracionMaven": "Maven",
  "visorBaseDatos": "DBeaver"
}
```

**Persistencia:** completa.

---

## 6. Errores y códigos HTTP


### 6.1. Formato de error

Todos los errores controlados usan el mismo objeto:

```json
{
  "error": "No encontrado",
  "mensaje": "No existe la entidad con id: 99"
}
```

| Campo | Tipo | Descripción |
|---|---|---|
| `error` | `string` | Categoría del error |
| `mensaje` | `string` o `null` | Detalle |

### 6.2. Códigos

| Código | Cuándo se produce | Cuerpo |
|---|---|---|
| `200 OK` | `GET` correcto | Recurso, array o booleano |
| `201 Created` | `POST` correcto | ID numérico |
| `204 No Content` | `PUT` o `DELETE` correctos | Vacío |
| `400 Bad Request` | Validación, JSON mal formado, cuerpo ausente, `id` de ruta no numérico o relación inexistente | `ApiError` |
| `404 Not Found` | `GET /{id}` o `PUT /{id}` sobre un ID inexistente | `ApiError` |
| `409 Conflict` | Violación de integridad de la base de datos | `ApiError` |
| `500 Internal Server Error` | Error no controlado | `ApiError` |

### 6.3. Ejemplos de error

**GET de un ID inexistente:**

```http
GET /api/empresas/999
```

```json
{
  "error": "No encontrado",
  "mensaje": null
}
```

**PUT de un ID inexistente:**

```http
PUT /api/empresas/999
```

```json
{
  "error": "No encontrado",
  "mensaje": "No existe la entidad con id: 999"
}
```

**JSON mal formado o cuerpo ausente:**

```http
POST /api/empresas
Content-Type: application/json

{ nombre: }
```

```json
{
  "error": "Solicitud invalida",
  "mensaje": "El cuerpo JSON no es valido o esta vacio"
}
```

**Relación inexistente:**

```http
POST /api/frameworks-instalados
Content-Type: application/json

{
  "nombre": "Spring Boot",
  "version": "3.5.6",
  "puestoTrabajo": { "id": 999 }
}
```

```json
{
  "error": "Solicitud invalida",
  "mensaje": "No existe el puesto de trabajo con id: 999"
}
```

**ID no numérico:**

```http
GET /api/empresas/abc
```

```json
{
  "error": "Solicitud invalida",
  "mensaje": "El identificador de la ruta no es valido"
}
```

> Los errores `5xx` quedan reservados para fallos no controlados. No se usan para validaciones ni para cuerpos JSON inválidos.

---

## 7. Limitaciones conocidas y comportamiento real

Estas limitaciones se derivan del código actual y son importantes antes de integrar un cliente:

1. **No hay autenticación ni autorización.** CORS sí está configurado para el frontend local (ver sección 3.7). El frontend incluye un selector de rol admin/cliente, pero es solo de interfaz y no protege la API.
2. **No hay paginación, filtros, búsqueda ni ordenación.** Los listados devuelven todo.
3. **`DELETE` de un ID inexistente devuelve `204`**, no `404` (comportamiento idempotente de Spring Data JPA).
4. **La cabecera `Location` es relativa** (`/{id}`), no una URL completa.
5. **`PUT` reemplaza los campos escalares y las relaciones directas**, pero no gestiona colecciones anidadas: en `personas`, los `accesos` y `asignaciones` no se actualizan desde el `PUT` de la persona.
6. **El esquema de base de datos no se crea automáticamente** (`ddl-auto=validate`). Debe existir antes de arrancar.
7. **El recurso se llama `/api/conocimientos-tecnico`** (singular), no `/api/conocimientos-tecnicos`.
8. **Las asignaciones se omiten en las respuestas de persona y proyecto** para evitar ciclos; se consultan en `/api/asignaciones-proyecto`.
9. **Las relaciones de persona, acceso, framework y asignación se indican con `id`.** No se crean automáticamente desde esos cuerpos; solo el proyecto puede crear sus cuatro objetos relacionados si se envían completos sin `id`.

---

## 8. Ejemplos de cliente

### 8.1. cURL (bash / Linux / macOS)

```bash
# Crear
curl -i -X POST http://localhost:8080/api/empresas \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Acme S.L."}'

# Listar
curl http://localhost:8080/api/empresas

# Obtener por ID
curl http://localhost:8080/api/empresas/1

# Comprobar existencia
curl http://localhost:8080/api/empresas/1/exists

# Actualizar
curl -i -X PUT http://localhost:8080/api/empresas/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre":"Acme Renombrada S.L."}'

# Eliminar
curl -i -X DELETE http://localhost:8080/api/empresas/1
```

> En Windows/PowerShell usa `curl.exe` y comillas dobles, o guarda el JSON en un fichero y pásalo con `--data "@cuerpo.json"`.

### 8.2. JavaScript (fetch)

```javascript
const BASE_URL = "http://localhost:8080";

async function crearEmpresa(nombre) {
  const response = await fetch(`${BASE_URL}/api/empresas`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ nombre }),
  });

  if (!response.ok) {
    throw new Error(`Error ${response.status}: ${await response.text()}`);
  }

  const id = await response.json();
  return id;
}

async function listarEmpresas() {
  const response = await fetch(`${BASE_URL}/api/empresas`);
  return response.json();
}

async function obtenerEmpresa(id) {
  const response = await fetch(`${BASE_URL}/api/empresas/${id}`);
  if (response.status === 404) return null;
  if (!response.ok) throw new Error(`Error ${response.status}`);
  return response.json();
}

async function actualizarEmpresa(id, nombre) {
  const response = await fetch(`${BASE_URL}/api/empresas/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ nombre }),
  });
  return response.status === 204;
}

async function eliminarEmpresa(id) {
  const response = await fetch(`${BASE_URL}/api/empresas/${id}`, {
    method: "DELETE",
  });
  return response.status === 204;
}
```

### 8.3. Java (HttpClient)

```java
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SilviaApiClient {

    private static final String BASE_URL = "http://localhost:8080";
    private final HttpClient client = HttpClient.newHttpClient();

    public long crearEmpresa(String nombre) throws Exception {
        String json = """
                {"nombre":"%s"}
                """.formatted(nombre);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/empresas"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 201) {
            throw new IllegalStateException("Error " + response.statusCode() + ": " + response.body());
        }
        return Long.parseLong(response.body());
    }
}
```

---

## 9. Apéndice: modelo de datos

### 9.1. Tablas principales

| Tabla | Columnas |
|---|---|
| `empresa` | `id`, `nombre` |
| `puesto_trabajo` | `id`, `sistema_operativo`, `version_so`, `ip` |
| `framework_instalado` | `id`, `puesto_trabajo_id`, `nombre`, `version` |
| `persona` | `id`, `nombre`, `empresa_id`, `puesto_trabajo_id` |
| `acceso_sistema` | `id`, `persona_id`, `sistema`, `grupo_funcional` |
| `asignacion_proyecto` | `id`, `persona_id`, `proyecto_id` |
| `proyecto` | `id`, `nombre`, `conocimiento_negocio_id`, `conocimiento_tecnico_id`, `necesidades_acceso_id`, `necesidades_herramientas_id` |
| `conocimiento_negocio` | `id`, `url_taiga`, `url_atispedia` |
| `conocimiento_negocio_gestor_documental` | `conocimiento_negocio_id`, `nombre` |
| `conocimiento_tecnico` | `id`, `base_datos` |
| `conocimiento_tecnico_lenguaje` | `conocimiento_tecnico_id`, `nombre` |
| `conocimiento_tecnico_framework` | `conocimiento_tecnico_id`, `nombre` |
| `necesidades_acceso` | `id` |
| `necesidades_acceso_acceso` | `necesidades_acceso_id`, `nombre` |
| `necesidades_acceso_grupo_funcional` | `necesidades_acceso_id`, `nombre` |
| `necesidades_herramientas` | `id`, `ide`, `gestor_proyecto`, `configuracion_maven`, `visor_base_datos` |

### 9.2. Relaciones previstas

```
empresa 1 ─── * persona
puesto_trabajo 1 ─── * persona
puesto_trabajo 1 ─── * framework_instalado
persona 1 ─── * acceso_sistema
persona 1 ─── * asignacion_proyecto * ─── 1 proyecto
proyecto 1 ─── 1 conocimiento_negocio
proyecto 1 ─── 1 conocimiento_tecnico
proyecto 1 ─── 1 necesidades_acceso
proyecto 1 ─── 1 necesidades_herramientas
```

> Estas relaciones se persisten mediante las claves foráneas del esquema. Las relaciones obligatorias se validan en los adaptadores y devuelven `400` si el `id` referenciado no existe.

---

## Referencias

- Especificación OpenAPI del proyecto: [`src/main/resources/openapi.yaml`](src/main/resources/openapi.yaml)
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Código de controladores: `src/main/java/es/jccm/sescam/silvia/infraestructure/web/controller/`
- Manejo global de errores: `src/main/java/es/jccm/sescam/silvia/infraestructure/web/advice/GlobalExceptionHandler.java`
- Test de integración CRUD: `src/test/java/es/jccm/sescam/silvia/infraestructure/web/controller/ControllersSmokeIntegrationTest.java`
