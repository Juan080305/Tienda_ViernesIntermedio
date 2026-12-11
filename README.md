# Proyecto Tienda (TechShop) – Viernes Intermedio

Curso **SC-403 Desarrollo de Aplicaciones Web y Patrones** – Universidad Fidélitas, III cuatrimestre 2026
Profesor: Ing. Wilberth Molina Pérez · Estudiante: **Juan José Tijerino Vargas**

Proyecto incremental construido semana a semana en clase con Spring Boot 4.1.1, Java 21,
Thymeleaf, Bootstrap, MySQL (local y Aiven), Firebase Storage y Spring Security.

## Cómo ejecutarlo

1. Abrir el proyecto en NetBeans (con el plugin de Spring Boot) y dar *Clean and Build* (martillo y escoba).
2. Ejecutar y abrir <http://localhost> (puerto 80, ver `application.properties`).

## Bitácora semanal (portafolio)

| Semana | Tema | Qué se hizo |
|---|---|---|
| 1 | Intro HTML, NetBeans, Git y Render | Proyecto Spring Boot `com.tienda`, `index.html`, páginas de ejemplo (`ejemplo2`, `multimedia`, `iframes`), `ProjectConfig`, `Dockerfile`, primer commit/push y despliegue en render.com |
| 2 | Menú con Bootstrap e internacionalización | WebJars (Bootstrap, Font Awesome, jQuery), fragmentos Thymeleaf (`head`, `header`, `footer`), archivos `messages_*.properties` (es, en, fr, pt), `LocaleResolver` + `LocaleChangeInterceptor`, script `creaTablas.sql` |

### Comentarios personales

- **Semana 1:** fue la primera vez que creé un proyecto web con Spring Boot. Me llamó la atención que con
  solo dar *push* a GitHub, Render vuelve a compilar y publica el sitio con un URL público. Aprendí la
  estructura básica de un HTML (head, body, h1, h2, p, comentarios) y las etiquetas semánticas
  header/aside/section/footer. Ojo: el proyecto no se debe guardar dentro de OneDrive.
- **Semana 2:** con los fragmentos de Thymeleaf ya no hay que repetir el menú en cada página: se escribe
  una vez en `general/fragmentos.html` y se reutiliza con `th:replace`. La internacionalización me pareció
  muy útil: los textos salen de `messages.properties` con `#{clave}` y cambian según `?lang=`.

> Nota: los archivos multimedia pesados de RecursosLec01 (`img/lunes.jpg`, `audios/musica.mp3`,
> `videos/torpedo.mp4`) no se versionan; si se quieren ver las páginas de ejemplo completas se copian
> desde el zip del campus a `src/main/resources/static`.
