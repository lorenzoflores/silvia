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
- **El ID no forma parte de las respuestas de `GET`**: los objetos de dominio no modelan el identificador. Solo el `POST` devuelve el ID generado.
- Los clientes deben conservar el ID devuelto por el `POST` para poder usar `GET /{id}`, `PUT` y `DELETE`.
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

### 3.6. Sin validación declarativa

No hay anotaciones `@Valid`, `@NotNull`, `@Size` ni similares en los controladores ni en los objetos de dominio. Esto implica:

- Un JSON con campos ausentes puede crear un recurso con valores `null`.
- Un JSON mal formado o sin cuerpo acaba en el manejador genérico y devuelve `500`.
- El código `400` del contrato OpenAPI solo se produce si el código lanza explícitamente `IllegalArgumentException`.

### 3.7. CORS

No hay configuración de CORS (`@CrossOrigin`, `WebMvcConfigurer` o similar). Un navegador en otro origen no podrá llamar a la API sin añadir configuración o un proxy.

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
  "sistemaOperativo": "Windows",
  "versionSO": "11 Pro",
  "frameworksInstalados": [],
  "ip": "10.0.0.15"
}
```

**Limitación importante:** `frameworksInstalados` se acepta en la petición, pero la entidad JPA lo marca como `@Transient`. **No se persiste ni se recupera**; el `GET` devuelve siempre `[]`. Los frameworks deben gestionarse con `/api/frameworks-instalados`, aunque actualmente no existe un endpoint para asociarlos a un puesto.

---

### 5.3. Frameworks instalados

**Prefijo:** `/api/frameworks-instalados`

| Método | Ruta | Acción | Éxito |
|---|---|---|---|
| `POST` | `/api/frameworks-instalados` | Crear framework | **No operativo**: responde `500` |
| `GET` | `/api/frameworks-instalados` | Listar frameworks | `200` + array |
| `GET` | `/api/frameworks-instalados/{id}` | Obtener framework | `200` + objeto / `404` |
| `GET` | `/api/frameworks-instalados/{id}/exists` | Comprobar existencia | `200` + booleano |
| `PUT` | `/api/frameworks-instalados/{id}` | Actualizar framework | `204` / `404` |
| `DELETE` | `/api/frameworks-instalados/{id}` | Eliminar framework | `204` |

**Campos:**

| Campo | Tipo | Notas |
|---|---|---|
| `nombre` | `string` | Nombre del framework |
| `version` | `string` | Versión |

**Crear:**

```json
{
  "nombre": "Spring Boot",
  "version": "3.5.6"
}
```

**Respuesta de `GET /api/frameworks-instalados/1`:**

```json
{
  "nombre": "Spring Boot",
  "version": "3.5.6"
}
```

**Limitación:** la tabla `framework_instalado` exige `puesto_trabajo_id NOT NULL`, pero el dominio y el JSON no permiten indicar el puesto. Por eso `POST /api/frameworks-instalados` responde `500 Internal Server Error`. Este recurso se puede consultar y borrar, pero no crear desde la API.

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
| `nombre` | `string` | Nombre de la persona |
| `empresa` | `Empresa` | Objeto anidado; ver limitación |
| `puestoTrabajo` | `PuestoTrabajo` | Objeto anidado; ver limitación |
| `accesos` | `AccesoSistema[]` | Lista; ver limitación |

**Crear:**

```json
{
  "nombre": "Ana Pérez",
  "empresa": {
    "nombre": "Acme S.L."
  },
  "puestoTrabajo": {
    "sistemaOperativo": "Windows",
    "versionSO": "11 Pro",
    "frameworksInstalados": [],
    "ip": "10.0.0.15"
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
  "nombre": "Ana Pérez",
  "empresa": null,
  "puestoTrabajo": null,
  "accesos": []
}
```

**Limitación importante:** el mapper de persistencia **solo guarda `nombre`**. Las relaciones `empresa` y `puestoTrabajo` se almacenan como FKs escalares, pero el mapper no las rellena; `accesos` y `asignaciones` son `@Transient`. Por tanto, los objetos anidados se aceptan en el JSON pero **no se persisten ni se devuelven**. El campo `asignaciones` se omite en las respuestas por `@JsonIgnore`.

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
| `sistema` | `string` | Sistema al que se accede (SMAX, LDAP, VPN, etc.) |
| `grupoFuncional` | `string` | Grupo funcional asociado |

**Crear:**

```json
{
  "sistema": "SMAX",
  "grupoFuncional": "Desarrollo"
}
```

**Respuesta de `GET /api/accesos-sistema/1`:**

```json
{
  "sistema": "SMAX",
  "grupoFuncional": "Desarrollo"
}
```

**Limitación:** la tabla tiene `persona_id`, pero el JSON no lo expone y el mapper lo deja a `null`. El acceso se guarda como registro independiente, sin vínculo con una persona.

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
| `persona` | `Persona` | Persona asignada |
| `proyecto` | `Proyecto` | Proyecto asignado |

**Crear:**

```json
{
  "persona": {
    "nombre": "Ana Pérez"
  },
  "proyecto": {
    "nombre": "Portal Silvia"
  }
}
```

**Respuesta de `GET /api/asignaciones-proyecto/1`:**

```json
{
  "persona": {
    "nombre": null,
    "empresa": null,
    "puestoTrabajo": null,
    "accesos": []
  },
  "proyecto": {
    "nombre": null,
    "conocimientoNegocio": null,
    "conocimientoTecnico": null,
    "necesidadesAcceso": null,
    "necesidadesHerramientas": null
  }
}
```

**Limitación importante:** la entidad solo persiste `persona_id` y `proyecto_id`, pero el dominio no modela esos IDs y el mapper los deja a `null`. El `POST` crea una fila vacía (solo con su propio `id`) y el `GET` devuelve objetos anidados vacíos. **La relación persona–proyecto no queda realmente almacenada.** Es una limitación conocida y documentada en el propio test de integración.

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
| `nombre` | `string` | Nombre del proyecto |
| `conocimientoNegocio` | `ConocimientoNegocio` | Objeto anidado; ver limitación |
| `conocimientoTecnico` | `ConocimientoTecnico` | Objeto anidado; ver limitación |
| `necesidadesAcceso` | `NecesidadesAcceso` | Objeto anidado; ver limitación |
| `necesidadesHerramientas` | `NecesidadesHerramientas` | Objeto anidado; ver limitación |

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
  "nombre": "Portal Silvia",
  "conocimientoNegocio": null,
  "conocimientoTecnico": null,
  "necesidadesAcceso": null,
  "necesidadesHerramientas": null
}
```

**Limitación importante:** el mapper **solo persiste `nombre`**. Las cuatro relaciones se guardan como FKs escalares (`conocimiento_negocio_id`, `conocimiento_tecnico_id`, `necesidades_acceso_id`, `necesidades_herramientas_id`), pero el mapper no las rellena. Los objetos anidados se aceptan pero no se guardan ni se recuperan. El campo `asignaciones` se omite en las respuestas.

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
| `400 Bad Request` | `IllegalArgumentException` lanzada por el código | `ApiError` |
| `404 Not Found` | `GET /{id}` o `PUT /{id}` sobre un ID inexistente | `ApiError` |
| `500 Internal Server Error` | Error no controlado, JSON mal formado, cuerpo ausente, ID no numérico… | `ApiError` |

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
  "error": "Error interno del servidor",
  "mensaje": "..."
}
```

**ID no numérico:**

```http
GET /api/empresas/abc
```

```json
{
  "error": "Error interno del servidor",
  "mensaje": "..."
}
```

> Para clientes robustos, trata cualquier `5xx` como error inesperado y no asumas que el cuerpo de error siempre tendrá un `mensaje` no nulo.

---

## 7. Limitaciones conocidas y comportamiento real

Estas limitaciones se derivan del código actual y son importantes antes de integrar un cliente:

1. **Los `GET` no devuelven el ID.** Solo el `POST` lo devuelve. Guarda el ID en el cliente.
2. **Las relaciones anidadas no se persisten.** `Persona.empresa`, `Persona.puestoTrabajo`, `Proyecto.conocimientoNegocio`, `Proyecto.conocimientoTecnico`, `Proyecto.necesidadesAcceso`, `Proyecto.necesidadesHerramientas` y `AsignacionProyecto.persona/proyecto` se aceptan en el JSON, pero el mapper las descarta o las guarda como FKs nulas.
3. **`PuestoTrabajo.frameworksInstalados` es `@Transient`.** Se acepta pero no se guarda; el `GET` devuelve `[]`.
4. **`AsignacionProyecto` crea registros sin relación real.** La fila solo tiene su propio `id`; `persona_id` y `proyecto_id` quedan a `null`.
5. **`AccesoSistema` no se asocia a una persona.** `persona_id` queda a `null`.
6. **`FrameworkInstalado` no se puede crear.** `puesto_trabajo_id` es `NOT NULL` y la API no puede indicarlo, así que el `POST` responde `500`.
7. **No hay validación declarativa.** Los campos pueden ser `null`; el `400` del contrato OpenAPI no cubre todos los casos.
8. **No hay autenticación, autorización ni CORS.**
9. **No hay paginación, filtros, búsqueda ni ordenación.** Los listados devuelven todo.
10. **`DELETE` de un ID inexistente devuelve `204`**, no `404`, aunque el contrato OpenAPI documente `404`.
11. **La cabecera `Location` es relativa** (`/{id}`), no una URL completa.
12. **`PUT` es reemplazo completo**, no actualización parcial.
13. **El esquema de base de datos no se crea automáticamente** (`ddl-auto=validate`). Debe existir antes de arrancar.
14. **El recurso se llama `/api/conocimientos-tecnico`** (singular), no `/api/conocimientos-tecnicos`.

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

> Las relaciones están definidas en el esquema, pero la API actual **no las rellena** en la mayoría de los casos (ver sección 7).

---

## Referencias

- Especificación OpenAPI del proyecto: [`src/main/resources/openapi.yaml`](src/main/resources/openapi.yaml)
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Código de controladores: `src/main/java/es/jccm/sescam/silvia/infraestructure/web/controller/`
- Manejo global de errores: `src/main/java/es/jccm/sescam/silvia/infraestructure/web/advice/GlobalExceptionHandler.java`
- Test de integración CRUD: `src/test/java/es/jccm/sescam/silvia/infraestructure/web/controller/ControllersSmokeIntegrationTest.java`
