# Miniproducto de patrones de diseño · Hospedaje "Bombonaje"

Aplicación pequeña del Tema 2 (Unidad IV, Diseño Detallado de Software). Toma tres funciones del sistema del
Hospedaje Bombonaje y en ellas aplica un patrón de cada categoría, con MVC en la presentación.

> En construcción: este es el commit base (capa de datos y presentación MVC). Cada integrante agrega su patrón.

## Requisitos

- JDK 17 o superior
- Maven 3.9 o superior

No hace falta instalar una base de datos: usa H2 en memoria, que se crea al iniciar con `schema.sql` y `data.sql`.

## Cómo ejecutarlo

```bash
mvn spring-boot:run
```

Luego abrir http://localhost:8085

Pruebas: `mvn test`
