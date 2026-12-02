# Registro del equipo

| Integrante | Usuario GitHub | Rol principal / Slices desarrollados |
| :--- | :--- | :--- |
| David Muñoz Valdés | David-dev03 | Entregas 1, 2 y 3 (Controlador base, DTOs y semántica ResponseEntity) |
| Alejandro Espinosa | aespinosal-glitch | Entregas 4 y 5 (Capa BookService, excepciones de dominio y tests unitarios) |
| Gabriel Romero Sánchez | Gariston (lagartijaquejica) | Entrega 6 (GlobalExceptionHandler, Bean Validation, tests MockMvc e integración CRUD) |

### Coordinación y revisiones realizadas
- Reparto secuencial por checkpoints siguiendo el ciclo rojo-verde-refactor (TDD).
- **Revisión realizada:** Al integrar la entrega 6, Gabriel revisó la capa `BookService` y las excepciones de dominio implementadas en las entregas 4 y 5 (`BookNotFoundException`, `InvalidBookException`) para asegurar que el servicio seguía lanzando las excepciones esperadas al retirar los handlers locales de `BookController`, así como la semántica `Location` de la entrega 3 en las pruebas de integración.
- Verificación local de la suite Maven Wrapper (`mvnw test`) en verde antes de cada commit.
- Trazabilidad y autoría individual de commits y tests propios en la rama principal.