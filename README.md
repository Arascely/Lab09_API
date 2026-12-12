# GUÍA DE LABORATORIO N.° 09
## Implementación de Patrones de Diseño
- Asignatura: IS488 – Arquitectura de Software | Semestre: 2026-II
- Laboratorio: N.° 09
- Tema: Construcción y pruebas de API REST con Java y Spring Boot
- Estudiante: Rodriguez Quispe Grissel Arascely

## I. TÍTULO DE LA PRÁCTICA
Construcción y pruebas de una API REST con Java, Spring Boot, Spring Data JPA y H2 Database, organizada en arquitectura por capas (Controller, Service y Repository).

## II. CASO PRÁCTICO: SISTEMA DE GESTIÓN DE ESTUDIANTES

La API REST administra la información de los estudiantes de una institución universitaria con los siguientes atributos:

| Atributo | Tipo | Descripción |
| --- | --- | --- |
| id | `Long` | Identificador único generado automáticamente |
| nombres | `String` | Nombres del estudiante |
| apellidos | `String` | Apellidos del estudiante |
| correo | `String` | Correo electrónico (único) |
| carrera | `String` | Carrera profesional |

### Estado actual de las operaciones

| Operación | Estado | Observación |
| --- | --- | --- |
| Registrar estudiante | Cumple | Responde `201 Created`. Los datos inválidos devuelven `400` con el detalle de cada campo y los duplicados de correo o código devuelven `409 Conflict`. |
| Listar estudiantes | Cumple | Responde `200 OK` con la lista de estudiantes. |
| Buscar por identificador | Cumple | Responde `200 OK`; si no existe devuelve `404 Not Found` y si el ID no es numérico devuelve `400`. |
| Buscar por carrera | Cumple | Responde `200 OK` con los estudiantes de la carrera indicada, sin distinguir mayúsculas. |
| Actualizar estudiante | Cumple | Responde `200 OK` y aplica las mismas validaciones del registro. |
| Eliminar estudiante | Cumple | Responde `204 No Content`; si no existe devuelve `404`. |

## III. TECNOLOGÍAS UTILIZADAS

| Herramienta | Versión | Finalidad |
| --- | --- | --- |
| Java JDK | 25 | Ejecutar la aplicación |
| Spring Boot | 4.2.0 | Construir la API REST |
| Spring Data JPA / Hibernate | 7.4 | Persistencia de datos |
| H2 Database | 2.5 | Base de datos en memoria |
| springdoc-openapi | 3.2.1 | Documentación con Swagger UI |
| Apache Maven | — | Gestión de dependencias |
| Postman | — | Pruebas de endpoints |
| IntelliJ IDEA | 2026.2 | Entorno de desarrollo |

## IV. ARQUITECTURA POR CAPAS

```
pe.edu.unsch.apiestudiantes
├── ApiEstudiantesApplication.java   → Clase principal
├── controller
│   └── EstudianteController.java    → Recibe solicitudes HTTP y devuelve respuestas
├── service
│   └── EstudianteService.java       → Contiene la lógica de negocio
├── repository
│   └── EstudianteRepository.java    → Acceso a datos mediante JpaRepository
├── model
│   ├── Estudiante.java              → Entidad JPA con validaciones
│   └── EstadoEstudiante.java        → Enum ACTIVO / INACTIVO
└── exception
    ├── GlobalExceptionHandler.java  → Manejo global de errores (@RestControllerAdvice)
    ├── RecursoNoEncontradoException.java
    └── ErrorResponse.java           → Formato estándar de respuesta de error
```

Flujo de una solicitud: `Cliente → Controller → Service → Repository → H2`

## V. EJECUCIÓN DEL PROYECTO

1. Abrir el proyecto en IntelliJ IDEA y recargar las dependencias Maven.
2. Ejecutar la clase `ApiEstudiantesApplication`.
3. Verificar en consola el mensaje `Tomcat started on port 8080`.

| Recurso | URL |
| --- | --- |
| API REST | http://localhost:8080/api/v1/estudiantes |
| Swagger UI | http://localhost:8080/swagger-ui/index.html |
| Especificación OpenAPI | http://localhost:8080/v3/api-docs |
| Consola H2 | http://localhost:8080/h2-console |

Credenciales de la consola H2: JDBC URL `jdbc:h2:mem:estudiantesdb`, usuario `sa`, sin contraseña.

> La base H2 está en memoria: los datos se eliminan al detener la aplicación.

## VI. ENDPOINTS IMPLEMENTADOS

| Operación | Estado | Observación |
| --- | --- | --- |
| Registrar estudiante | Cumple | Responde `201 Created`. Los datos inválidos devuelven `400` con el detalle de cada campo y los duplicados de correo o código devuelven `409 Conflict`. |
| Listar estudiantes | Cumple | Responde `200 OK` con la lista de estudiantes. |
| Buscar por identificador | Cumple | Responde `200 OK`; si no existe devuelve `404 Not Found` y si el ID no es numérico devuelve `400`. |
| Buscar por carrera | Cumple | Responde `200 OK` con los estudiantes de la carrera indicada, sin distinguir mayúsculas. |
| Actualizar estudiante | Cumple | Responde `200 OK` y aplica las mismas validaciones del registro. |
| Eliminar estudiante | Cumple | Responde `204 No Content`; si no existe devuelve `404`. |

### Ejemplo de cuerpo JSON (POST / PUT)

```json
{
  "nombres": "Juan Carlos",
  "apellidos": "Perez Gomez",
  "correo": "juan.perez@unsch.edu.pe",
  "carrera": "Ingenieria de Sistemas",
  "codigoUniversitario": "27200123",
  "ciclo": 8,
  "estado": "ACTIVO"
}
```
Este usuario creado fue paso por todas las pruebas, además de que en src/postman/API REST - Gestión de Estudiantes.postman_collection se esta guardando todos los JSON como prueba de que se ejecuto el trabajo.

## VII. OBSERVACIONES TÉCNICAS

- En Spring Boot 4 la consola H2 es un módulo independiente, por lo que se agregó la dependencia `spring-boot-h2console`.
- El starter `spring-boot-starter-web` aparece como obsoleto porque en Spring Boot 4 se renombró a `spring-boot-starter-webmvc`. Se mantiene por indicación de la guía y funciona igual.
- La documentación detallada de decisiones y pruebas se encuentra en la carpeta `docs/`.
- Se implementó un manejo global de excepciones con `@RestControllerAdvice`, que reemplaza las respuestas `500` no controladas por códigos adecuados (`400`, `404`, `409`) con mensajes comprensibles.
