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
| [`fase2-estructuras-datos/`](fase2-estructuras-datos) | Estructuras de datos (colecciones) | ⏳ Pendiente |
| [`fase3-poo/`](fase3-poo) | Programación Orientada a Objetos | ⏳ Pendiente |
| [`fase4-bd/`](fase4-bd) | Persistencia en base de datos | ⏳ Pendiente |
| [`fase5-api/`](fase5-api) | API REST | ⏳ Pendiente |
| [`fase6-patrones/`](fase6-patrones) | Patrones de diseño | ⏳ Pendiente |

Cada carpeta de fase pendiente tiene su propio `README.md` con el detalle de qué se va a
implementar ahí.

## Fase 1 — Lógica y funciones

Programa de consola (`Biblioteca.java`) que gestiona libros en memoria usando arrays de tamaño
fijo y funciones estáticas: alta de libro, listado y búsqueda por título.
