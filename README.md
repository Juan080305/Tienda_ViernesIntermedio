# Proyecto Tienda (TechShop) – Viernes Intermedio

Curso **SC-403 Desarrollo de Aplicaciones Web y Patrones** – Universidad Fidélitas, III cuatrimestre 2026
Profesor: Ing. Wilberth Molina Pérez · Estudiante: **Juan José Tijerino Vargas**

Proyecto incremental construido semana a semana en clase con Spring Boot 4.1.1, Java 21,
Thymeleaf, Bootstrap, MySQL (local y Aiven), Firebase Storage y Spring Security.

## Cómo ejecutarlo

1. Crear la base de datos ejecutando `src/main/resources/creaTablas.sql` en MySQL Workbench
   (crea `techshop`, el usuario `usuario_prueba` y los datos de prueba).
2. Copiar la llave de Firebase en `src/main/resources/firebase/` (no se sube a GitHub, ver `.gitignore`).
3. Para el registro de usuarios poner en `application.properties` la cuenta de Gmail y su contraseña
   de aplicación (`spring.mail.username` y `spring.mail.password`).
4. Abrir el proyecto en NetBeans y dar *Clean and Build*; ejecutar y abrir <http://localhost> (puerto 80).
5. Usuarios de prueba: `juan` / `123` (ADMIN), `rebeca` / `456` (VENDEDOR), `pedro` / `789` (USER).

La organización de las prácticas se lleva en un tablero Kanban: ver [KANBAN.md](KANBAN.md).

## Bitácora semanal (portafolio)

| Semana | Tema | Qué se hizo |
|---|---|---|
| 1 | Intro HTML, NetBeans, Git y Render | Proyecto Spring Boot `com.tienda`, `index.html`, páginas de ejemplo (`ejemplo2`, `multimedia`, `iframes`), `ProjectConfig`, `Dockerfile`, primer commit/push y despliegue en render.com |
| 2 | Menú con Bootstrap e internacionalización | WebJars (Bootstrap, Font Awesome, jQuery), fragmentos Thymeleaf (`head`, `header`, `footer`), archivos `messages_*.properties` (es, en, fr, pt), `LocaleResolver` + `LocaleChangeInterceptor`, script `creaTablas.sql` |
| 3 | Introducción a base de datos (JPA) y Aiven | Dependencias MySQL/JPA/Validation, conexión en `application.properties`, capas `Categoria` → `CategoriaRepository` → `CategoriaService` → `CategoriaController`, listado de categorías y base de datos en la nube con Aiven |
| 4 | CRUD de categorías y Firebase Storage | Ventana modal para agregar/modificar, eliminar con confirmación genérica, mensajes tipo *toast*, `rutinas.js` + `categoria.js`, subida de imágenes a Firebase (`StorageConfig`, `FirebaseStorageService`) |
| 5 | CRUD de productos | Se replica todo el CRUD de categoría hacia la tabla `producto`: `Producto`, `ProductoRepository`, `ProductoService`, `ProductoController`, plantillas y `producto.js` |
| 6 | Asociaciones JPA y página de inicio con tarjetas | `@ManyToOne` Producto → Categoria y `@OneToMany` Categoria → productos; `IndexController` con pestañas por categoría (`/consultas/{idCategoria}`) y productos en tarjetas Bootstrap |
| 7 | Caso práctico 1 | Evaluación en un proyecto aparte; no hubo cambios en este repositorio esa semana |
| 8 | Consultas | Misma consulta por rango de precios hecha de 3 formas: derivada, JPQL y SQL nativa; `ConsultaController`; fragmento reutilizable `formConsulta(color, texto, ruta)`; **Práctica 2**: consulta propia de productos por existencias |
| 9 | Introducción a la seguridad | Spring Security con 3 usuarios en memoria (juan/ADMIN, rebeca/VENDEDOR, pedro/USUARIO), `SecurityFilterChain` por eslabones, login/logout, página de acceso denegado y `sec:authorize` en el menú y los botones |
| 10 | Seguridad con base de datos | Entidades `Usuario`, `Rol`, `Ruta`; `UsuarioDetailsService` (login contra la tabla usuario y roles `ROLE_`); `SecurityFilterChain` que arma los permisos recorriendo la tabla `ruta`; imagen del usuario en el menú |
| 11 | CRUD de usuarios y registro | `UsuarioController` (modal agregar/modificar, eliminar), registro público con correo de activación (`RegistroController`, `RegistroService`, `CorreoService`), recordar contraseña, rol `USER` automático para usuarios nuevos |
| 12 | Carrito de compras y facturación | Carrito en la sesión (`CarritoService`, `Item`), agregar por AJAX con token CSRF, modificar/eliminar ítems, facturar (`Factura`, `Venta`, `EstadoFactura`) rebajando existencias, consulta JPQL con *fetch join* y factura imprimible |
| 13 | Constantes y permisos | Tabla `constante` administrable (`ConstanteController`), tipo de cambio para mostrar el total del carrito en dólares, `servidor.http` leído desde la BD, y Seguridad > Permisos para asignar/quitar roles (`UsuarioRolController`) |

### Comentarios personales

- **Semana 1:** fue la primera vez que creé un proyecto web con Spring Boot. Me llamó la atención que con
  solo dar *push* a GitHub, Render vuelve a compilar y publica el sitio con un URL público. Aprendí la
  estructura básica de un HTML (head, body, h1, h2, p, comentarios) y las etiquetas semánticas
  header/aside/section/footer. Ojo: el proyecto no se debe guardar dentro de OneDrive.
- **Semana 2:** con los fragmentos de Thymeleaf ya no hay que repetir el menú en cada página: se escribe
  una vez en `general/fragmentos.html` y se reutiliza con `th:replace`. La internacionalización me pareció
  muy útil: los textos salen de `messages.properties` con `#{clave}` y cambian según `?lang=`.
- **Semana 3:** la clase más importante hasta ahora. Entendí el flujo MVC completo: la entidad mapea la tabla,
  el repositorio hereda de `JpaRepository` (ya trae insert/select/update/delete) y una consulta derivada como
  `findByActivoTrue` se arma solo con el nombre del método. `@Column` informa a la base de datos y
  `@NotBlank`/`@Size` validan antes de llegar a ella (seguridad por diseño). Lombok (`@Getter`, `@Setter`,
  `@RequiredArgsConstructor`) deja las clases mucho más limpias.
- **Semana 4:** completamos el CRUD de categorías. Una sola ventana modal sirve para agregar y para
  modificar (el JavaScript la llena con los `data-*` del botón) y la ventana de eliminar es genérica: recibe la
  ruta y el nombre del id. Las imágenes se suben a Firebase y en la tabla solo queda el URL firmado.
  Aprendí que el JSON de Firebase es una llave privada: no se debe subir a un repositorio público.
- **Semana 5:** lo que con categorías duró dos semanas, con productos salió en una clase: se copian las
  estructuras y se reemplaza `categoria` por `producto` (Ctrl+H) ajustando los atributos (precio en
  `BigDecimal`, existencias, detalle). Ahí se nota el valor de entender bien la plantilla base.
- **Semana 6:** con las asociaciones ya no se trabaja con el `idCategoria` suelto sino con el objeto
  `Categoria`; por eso el `select` del formulario se llama `categoria.idCategoria`. Lo más interesante fue que
  `categoria.getProductos()` trae los productos sin escribir ninguna consulta. Las tarjetas ya traen el
  botón del carrito, que se programa más adelante en el curso.
- **Semana 7:** caso práctico 1 (evaluación individual en otro proyecto).
- **Semana 8:** la misma consulta de tres maneras. La derivada sale "gratis" por el nombre del método, la
  JPQL trabaja sobre las clases y la nativa es SQL puro del motor (útil si la solución es solo para un motor
  como Oracle o SQL Server, como explicó el profesor). También me gustó factorizar los tres formularios en
  un solo fragmento que recibe parámetros. Para la práctica 2 hice una consulta derivada de inventario bajo:
  `findByExistenciasLessThanEqualOrderByExistenciasAsc`.
- **Semana 9:** la cadena de seguridad se arma por eslabones: autorización de rutas, login, logout
  (invalidando la sesión y borrando la cookie `JSESSIONID`), manejo de excepciones y sesiones. Probé con
  los tres usuarios: Rebeca ve el menú pero no los botones de agregar/modificar/eliminar, y Pedro no ve el
  menú y si escribe la ruta le sale "acceso denegado". Lo importante: ocultar un botón no es seguridad, la
  seguridad real está en el `SecurityConfig`.
- **Semana 10:** (la clase se reprogramó y la vi con la grabación). Ya no hay usuarios ni rutas "quemados"
  en el código: si mañana hay que proteger una ruta nueva, basta con un `INSERT` en la tabla `ruta`. Las
  claves en la BD están encriptadas con BCrypt. Observé que con los datos del script `/consultas/**`
  requiere el rol VENDEDOR, entonces un visitante sin sesión que toca una pestaña del inicio es enviado al
  login; si se quisiera abierta habría que cambiar esa fila de la tabla `ruta`.
- **Semana 11:** el registro funciona en dos pasos: se crea el usuario inactivo con una clave temporal
  aleatoria de 40 caracteres y se le envía un enlace por correo; al abrirlo escoge su contraseña (que se
  guarda con BCrypt) y su foto.
  El correo se envía con una cuenta de Gmail usando una contraseña de aplicación.
- **Semana 12:** el carrito no se guarda en la base de datos sino en la sesión; solo al facturar se crean la
  factura y sus ventas (con `cascade`) y se rebajan las existencias, todo en una misma transacción. El botón
  de las tarjetas usa AJAX y como hay Spring Security hay que mandar el token CSRF (por eso los `<meta>` en
  el head). Guardar el `precioHistorico` en la venta tiene sentido: si mañana cambia el precio, la factura
  vieja no cambia.
- **Semana 13:** las constantes permiten cambiar valores (tipo de cambio, dirección del servidor) sin
  recompilar ni volver a desplegar. Con eso el carrito muestra el total en dólares. En la pantalla de
  permisos tuve que usar `${param.username}` porque en Thymeleaf 3.1 ya no existe `#request`.

> Nota: los archivos multimedia pesados de RecursosLec01 (`img/lunes.jpg`, `audios/musica.mp3`,
> `videos/torpedo.mp4`) no se versionan; si se quieren ver las páginas de ejemplo completas se copian
> desde el zip del campus a `src/main/resources/static`.
