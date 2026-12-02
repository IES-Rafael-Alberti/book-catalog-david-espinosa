# Declaración de uso de Inteligencia Artificial

- **Herramienta utilizada:** Gemini (Google).
- **Alcance (Gabriel Romero Sánchez — Entrega 6, pruebas y documentación):**
  - `BookRequestDTO.java`: consulta y verificación de anotaciones de Bean Validation (`@NotBlank`, `@Min`).
  - `BookController.java`: activación de `@Valid` en `create` y `update` y retirada de handlers locales.
  - `ErrorResponseDTO.java` / `GlobalExceptionHandler.java`: estructura del cuerpo de error uniforme (`error`, `message`, `timestamp`) y mapeo con `@RestControllerAdvice`.
  - `BookGlobalErrorMockMvcTest.java` y `BookCatalogHttpIntegrationTest.java`: sintaxis de aserciones MockMvc (`jsonPath`, `header`, `Location`) y prueba de ciclo CRUD completo.
  - `README.md`, `aprendizaje.md` y `equipo.md`: redacción, tabla de endpoints y maquetación en Markdown.
  - Resolución de incidencias de entorno de compilación (`JAVA_HOME` con Java 25 en Windows).
- **Verificación:**
  - Ejecución completa de la suite con `.\mvnw.cmd test` hasta obtener `BUILD SUCCESS` y revisión de `git diff --check` y `git status`.