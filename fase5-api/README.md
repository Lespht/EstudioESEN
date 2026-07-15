# Fase 5 — API

**Estado:** completa.

## Qué se implementó

- API REST con **Javalin** sobre el puerto 7000, reemplazando el menú de consola de las fases
  anteriores.
- Endpoints: `GET /libros` (listar), `POST /libros` (crear), `GET /libros/buscar?titulo=` (buscar),
  persistidos en SQLite (igual que fase4).
- `LibroFactory` valida título/ISBN antes de construir un `Libro`.
- Serialización JSON automática (Jackson, vía `javalin-bundle`).

Este snapshot debe quedar como un proyecto Java independiente y compilable, sin depender de
las carpetas de otras fases.

## Setup técnico

- Build tool: **Maven** (`pom.xml`).
- Framework web: [`io.javalin:javalin-bundle:7.2.2`](https://javalin.io/download) (incluye
  Javalin + Jackson para JSON + Logback para logging, ya integrados).
- Driver de BD: `org.xerial:sqlite-jdbc:3.51.1.0` (mismo que fase4-bd).
- Paquete Java: `biblioteca` (`src/main/java/biblioteca/`).
- Compilar: `mvn compile`
- Ejecutar (una vez que exista `biblioteca.Main`): `mvn compile exec:java`

### Trade-offs a tener en cuenta

- Javalin 7 requiere **Java 17+** (usa Jetty 12). El proyecto compila con
  `maven.compiler.release=21`, igual que fase4-bd, así que no hay conflicto con el JDK 26
  instalado en el sistema.
- Se usó `javalin-bundle` en vez de `javalin` + dependencias sueltas para no tener que agregar
  manualmente `jackson-databind` y un binding de SLF4J. Si en algún momento preferís algo más
  liviano, se puede cambiar a `javalin` core y agregar solo lo que se use.
