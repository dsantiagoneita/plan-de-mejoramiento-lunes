# 🎓 GUÍA DE REPASO - PREGUNTAS Y RESPUESTAS PARA SUSTENTACIÓN

Esta guía contiene las respuestas clave para defender tu proyecto "Sistema de Citas". Memoriza los conceptos en **negrita**.

---

## 🔒 BLOQUE 1: SEGURIDAD

### ❓ P: "¿Por qué las contraseñas en la base de datos se ven como caracteres raros?"
**R:** "Porque usamos **Spring Security** para proteger los datos.
En el código (`SecurityConfig.java`), configuramos un encriptador llamado **BCryptPasswordEncoder**.
Antes de guardar cualquier usuario, el sistema toma la contraseña real y la transforma en un **Hash** (código encriptado) que es imposible de revertir. Así, aunque alguien robe la base de datos, no sabrá las contraseñas reales."

### ❓ P: "¿Cómo sabe el sistema quién puede entrar y quién no?"
**R:** "Gracias al **SecurityFilterChain** en la configuración.
Ahí definimos reglas: las rutas como `/login` y `/register` son públicas (`permitAll`), pero las rutas de gestión como `/citas` o `/usuarios` requieren que el usuario esté autenticado (`authenticated`)."

---

## 🏗️ BLOQUE 2: ARQUITECTURA Y CÓDIGO

### ❓ P: "¿Cuál es la diferencia entre `UsuarioController` y `UsuarioRestController`?"
**R:** "Son para dos públicos diferentes:
1.  **`@Controller` (Web):** Es para **humanos**. Devuelve páginas HTML (vistas Thymeleaf) que se ven en el navegador.
2.  **`@RestController` (API):** Es para **máquinas**. Devuelve datos puros en formato **JSON**. Sirve para conectar el sistema con aplicaciones móviles o herramientas como Postman."

### ❓ P: "¿Qué es la Inyección de Dependencias (`@Autowired`)?"
**R:** "Es la forma en que Spring conecta las piezas del rompecabezas.
En lugar de que yo tenga que crear los objetos manualmente con `new UsuarioRepository()`, le pongo **`@Autowired`** y Spring se encarga de buscar esa pieza en su memoria y dármela lista para usar. Hace el código más limpio y fácil de probar."

### ❓ P: "¿Para qué sirve el archivo `pom.xml`?"
**R:** "Es el corazón de **Maven** (el gestor del proyecto).
Ahí está la lista de ingredientes (dependencias) que necesita el proyecto para funcionar: Spring Boot, MySQL, Thymeleaf, etc. Sin este archivo, el proyecto no compila."

---

## 💾 BLOQUE 3: BASE DE DATOS

### ❓ P: "Explícame la relación `@ManyToOne` en la Cita."
**R:** "Significa **'Muchos a Uno'**.
En el negocio, **Un Usuario** puede pedir **Muchas Citas**, pero **Una Cita** pertenece a **Un solo Usuario**.
En la base de datos, esto crea una columna llamada `usuario_id` (Llave Foránea) en la tabla de Citas para saber de quién es."

### ❓ P: "¿Qué hace la anotación `@Entity`?"
**R:** "Le dice a Java que esa clase (por ejemplo `Usuario.java`) no es una clase normal, sino que representa una **Tabla en la Base de Datos**. Cada variable de la clase será una columna en esa tabla."

---

## 🔄 BLOQUE 4: FUNCIONAMIENTO (EL FLUJO)

### ❓ P: "¿Qué pasa internamente cuando guardo un registro?"
**R:** "El flujo es de 4 pasos (MVC):
1.  **Vista:** El usuario llena el formulario HTML y envía los datos.
2.  **Controlador:** Recibe los datos con `@ModelAttribute`.
3.  **Servicio:** Aplica reglas de negocio (como encriptar la contraseña o validar el email).
4.  **Repositorio:** Usa JPA para guardar finalmente los datos en la base de datos MySQL."

---

## 🚀 TIPS DE ORO PARA MAÑANA
*   Si te preguntan algo que no sabes, di: *"En este momento no recuerdo el término exacto, pero la lógica es..."* y explica con tus palabras.
*   Ten abierto **Postman** y el navegador.
*   Ten corriendo el proyecto (botón Play verde) antes de empezar.
