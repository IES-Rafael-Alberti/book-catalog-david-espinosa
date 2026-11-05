# Declaración de uso de Inteligencia Artificial

- **Herramienta utilizada:** Gemini (Google).
- **Fines de uso:**
  - Resolución de incidencias de entorno de compilación (compatibilidad de Java 25 y variables de entorno en Windows).
  - Consulta de sintaxis para aserciones de MockMvc (`jsonPath`, `header`) y validadores de Bean Validation (`jakarta.validation`).
  - Redacción y maquetación de la documentación técnica y tablas de endpoints en formato Markdown.
- **Verificación humana:** Cada fragmento de código y configuración fue analizado, adaptado a la arquitectura en memoria sin persistencia JPA y validado ejecutando localmente la suite de pruebas completa con Maven Wrapper (`./mvnw test` / `mvnw.cmd test`) hasta obtener `BUILD SUCCESS`.