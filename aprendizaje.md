# Registro de Aprendizaje

### David Romero
- **Concepto clave:** La importancia de separar el contrato HTTP inicial del formato final mediante DTOs (records inmutables) para desacoplar la API del modelo de dominio.
- **Dificultad:** Controlar las cabeceras `Location` en respuestas `201 Created` utilizando `URI.create("/books/" + id)`.

### Alejandro Espinosa
- **Concepto clave:** Delegación de responsabilidades: mantener un controlador delgado sin colecciones ni lógica de almacenamiento, delegando en un `@Service` desacoplado de tipos HTTP.
- **Dificultad:** Comprender la jerarquía de excepciones no chequeadas (`RuntimeException`) y su manejo transitorio local antes del advice global.

### Gabriel Romero Sánchez
- **Concepto clave:** Centralización de respuestas de error mediante `@RestControllerAdvice` y validación automática de payloads con `@Valid` y Bean Validation (`@NotBlank`, `@Min`).
- **Dificultad:** Configuración del entorno de compilación Java 25 (`JAVA_HOME`) y verificación del payload uniforme (`error`, `message`, `timestamp`) mediante MockMvc.