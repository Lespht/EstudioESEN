# EstudioESEN — Sistema de Biblioteca (práctica para prueba de suficiencia)

Este repositorio es material de práctica para una prueba de suficiencia de una asignatura de
Java. El mismo ejercicio (un sistema de gestión de biblioteca) se va desarrollando en fases
progresivas, cada una ampliando la anterior con un nuevo concepto del temario.

## Estructura

Cada carpeta `faseN-*` es un snapshot **independiente y compilable** del proyecto en ese punto
del temario. No dependen entre sí: se puede abrir/compilar cualquier fase por separado.

| Carpeta | Tema | Estado |
|---|---|---|
| [`fase1-logica-funciones/`](fase1-logica-funciones) | Lógica de control y funciones | ✅ Completa |
| [`fase2-estructuras-datos/`](fase2-estructuras-datos) | Estructuras de datos (colecciones) | ✅ Completa |
| [`fase3-poo/`](fase3-poo) | Programación Orientada a Objetos | ✅ Completa |
| [`fase4-bd/`](fase4-bd) | Persistencia en base de datos | ✅ Completa |
| [`fase5-api/`](fase5-api) | API REST | ✅ Completa |
| [`fase6-patrones/`](fase6-patrones) | Patrones de diseño | ⏳ Pendiente |

Cada carpeta de fase pendiente tiene su propio `README.md` con el detalle de qué se va a
implementar ahí.

## Fase 1 — Lógica y funciones

Programa de consola (`Biblioteca.java`) que gestiona libros en memoria usando arrays de tamaño
fijo y funciones estáticas: alta de libro, listado y búsqueda por título.

## Fase 2 — Estructuras de datos

Misma funcionalidad que fase 1, pero reemplazando los arrays de tamaño fijo por `ArrayList<String>`,
eliminando el límite `MAX_LIBROS`.

## Fase 3 — POO

Refactor a objetos: clase `Libro` (encapsulada, con constructor y getters) y `Biblioteca` como
clase de instancia que mantiene un `ArrayList<Libro>`, con `Main` como punto de entrada.

## Fase 4 — Persistencia en base de datos

Se reemplaza el `ArrayList` en memoria por SQLite vía JDBC. Proyecto gestionado con Maven
(`pom.xml`), con `ConexionBD` como capa de acceso a datos separada de `Biblioteca`.

## Fase 5 — API REST

La lógica de fase4 se expone como API REST con Javalin (puerto 7000), con endpoints para
crear, listar y buscar libros, serializando JSON automáticamente.
