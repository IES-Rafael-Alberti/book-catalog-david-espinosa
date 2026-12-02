# Registro de Aprendizaje

## Aprendizajes por entrega

- **Entrega 1 (Echo text):** Comprensión del enrutado básico en Spring MVC (`@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, `@PathVariable`).
- **Entrega 2 (JSON):** Uso de DTOs inmutables (`record`) para separar el contrato de entrada/salida (`BookRequestDTO`, `BookResponseDTO`) del modelo interno `Book`.
- **Entrega 3 (ResponseEntity):** Control explícito de códigos de estado HTTP (`201 Created` con cabecera `Location`, `204 No Content`, `200 OK`).
- **Entrega 4 (Servicio):** Extracción del almacenamiento en memoria y reglas de negocio a `BookService` (`@Service`), dejando el controlador delgado y testeable con `@MockitoBean`.
- **Entrega 5 (Excepciones):** Introducción de excepciones de dominio (`BookNotFoundException`, `InvalidBookException`) desacopladas de HTTP, mapeadas inicialmente con handlers locales.
- **Entrega 6 (Advice global y validación):**
  - **Qué test falló:** Al activar la semilla `BookCheckpoint06Test`, fallaron los tests que comprobaban el cuerpo JSON uniforme de error (`error`, `message`, `timestamp`), el código `VALIDATION_ERROR` sin invocar al servicio, el rechazo `400` ante JSON malformado y el `500 INTERNAL_ERROR` con `"Unexpected error"`.
  - **Por qué falló:** `BookRequestDTO` no tenía anotaciones de Bean Validation, `BookController` no validaba con `@Valid` y seguía usando handlers locales sin cuerpo JSON estructurado, y no existía un `@RestControllerAdvice` para interceptar errores de validación, deserialización o fallos inesperados.
  - **Qué cambio lo hizo pasar:** Añadir `@NotBlank` y `@Min(0)` en `BookRequestDTO`, activar `@Valid` en `create` y `update` de `BookController` eliminando los handlers locales, definir `ErrorResponseDTO(error, message, timestamp)` e implementar `GlobalExceptionHandler` con `@RestControllerAdvice`.
  - **Diferencia entre handlers locales y advice global:** Un `@ExceptionHandler` dentro de un controlador solo captura excepciones lanzadas por ese controlador y mezcla lógica transversal de errores con el enrutado. `@RestControllerAdvice` centraliza el mapeo de excepciones para todos los controladores en un único punto, garantizando respuestas uniformes.
  - **Responsabilidades de Controller y Service:** `BookController` gestiona la capa HTTP (rutas, deserialización, `@Valid`, códigos de estado y cabeceras como `Location`), mientras que `BookService` contiene la lógica de negocio, la gestión en memoria y lanza excepciones de dominio (`BookNotFoundException`, `InvalidBookException`) sin conocer nada de HTTP ni `ResponseEntity`.

## Notas individuales

### David Muñoz Valdés
- **Concepto clave:** La importancia de separar el contrato HTTP inicial del formato final mediante DTOs (records inmutables) para desacoplar la API del modelo de dominio.
- **Dificultad:** Controlar las cabeceras `Location` en respuestas `201 Created` utilizando `URI.create("/books/" + id)`.

### Alejandro Espinosa
- **Concepto clave:** Delegación de responsabilidades: mantener un controlador delgado sin colecciones ni lógica de almacenamiento, delegando en un `@Service` desacoplado de tipos HTTP.
- **Dificultad:** Comprender la jerarquía de excepciones no chequeadas (`RuntimeException`) y su manejo transitorio local antes del advice global.

### Gabriel Romero Sánchez
- **Concepto clave:** Centralización de respuestas de error mediante `@RestControllerAdvice` y validación automática de payloads con `@Valid` y Bean Validation (`@NotBlank`, `@Min`).
- **Dificultad:** Configuración del entorno de compilación Java 25 (`JAVA_HOME`) y verificación del payload uniforme (`error`, `message`, `timestamp`) mediante MockMvc.