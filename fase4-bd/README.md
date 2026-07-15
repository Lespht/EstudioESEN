# Fase 4 — Persistencia en base de datos

**Estado:** completa.

## Qué se implementó

- Conexión a SQLite vía JDBC (`ConexionBD`) para persistir libros en vez de mantenerlos solo
  en memoria.
- Tabla `libros` (id, titulo, autor, isbn) creada automáticamente al arrancar.
- Operaciones CRUD (alta, listado, búsqueda por título) contra la base de datos usando
  `PreparedStatement`.

Este snapshot debe quedar como un proyecto Java independiente y compilable, sin depender de
las carpetas de otras fases.

## Setup técnico

- Build tool: **Maven** (`pom.xml`), a diferencia de fase1-3 que se compilan a mano.
- Driver: [`org.xerial:sqlite-jdbc:3.51.1.0`](https://mvnrepository.com/artifact/org.xerial/sqlite-jdbc) (JDBC embebido, no requiere instalar un servidor de base de datos aparte).
- Paquete Java: `biblioteca` (`src/main/java/biblioteca/`).
- Compilar: `mvn compile`
- Ejecutar (una vez que exista `biblioteca.Main`): `mvn compile exec:java`
