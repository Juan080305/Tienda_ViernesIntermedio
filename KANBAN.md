# Tablero Kanban del curso

Este tablero organiza las prácticas y avances del proyecto Tienda. La versión "viva" se maneja en
**GitHub Projects** (pestaña *Projects* del repositorio, plantilla *Board*) con las columnas
**Por hacer → En progreso → Hecho**; este archivo es la copia de respaldo en el repositorio.

## Hecho

| Tarjeta | Semana | Commit |
|---|---|---|
| Crear proyecto Spring Boot, primer push y despliegue en Render | 1 | Semana 1 |
| Menú con Bootstrap, fragmentos e internacionalización (es/en/fr/pt) | 2 | Semana 2 |
| Conectar MySQL (local / Aiven) y listar categorías | 3 | Semana 3 |
| CRUD de categorías con ventanas modales e imágenes en Firebase | 4 | Semana 4 |
| CRUD de productos | 5 | Semana 5 |
| Asociaciones producto–categoría y tarjetas en el inicio | 6 | Semana 6 |
| Caso práctico 1 (proyecto aparte) | 7 | — |
| Consultas derivadas, JPQL y SQL + **Práctica 2** (consulta por existencias) | 8 | Semana 8 |
| Seguridad en memoria: login, logout, acceso denegado | 9 | Semana 9 |
| Seguridad con usuarios, roles y rutas en la base de datos | 10 | Semana 10 |
| CRUD de usuarios y registro con correo de activación | 11 | Semana 11 |
| Carrito de compras y facturación | 12 | Semana 12 |
| Constantes, total en dólares y gestión de permisos | 13 | Semana 13 |

## En progreso

- Portafolio de evidencias GitHub (PDF con enlace e historial de commits) – semana 14.

## Por hacer

- Configurar la cuenta de correo en `application.properties` y probar el registro completo.
- Volver a desplegar en Render con la versión final.
- Caso práctico 2 / proyecto final del cuatrimestre.

## Cómo se usa el tablero en GitHub

1. En el repositorio: **Projects → New project → Board**, nombre "Tienda – Viernes Intermedio".
2. Cada práctica o avance se crea como *Issue* (por ejemplo "Práctica 2: consulta propia") y se agrega al tablero.
3. Al empezar a trabajarla se mueve a **En progreso**; el commit que la termina menciona el número del
   issue (`Closes #N`) y la tarjeta pasa sola a **Hecho**.
