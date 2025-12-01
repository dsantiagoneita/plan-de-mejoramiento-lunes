# Sistema de Citas para Estudio de Tatuajes

Sistema web completo para gestión de citas en un estudio de tatuajes, desarrollado con Spring Boot 3.3.0, Spring Security, JPA/Hibernate y MySQL.

## 📋 Características

- ✅ **4 CRUDs completos**: Usuarios, Profesionales, Servicios y Citas
- ✅ **APIs REST** para cada entidad (probables en Postman)
- ✅ **Spring Security** con autenticación basada en roles
- ✅ **Control de acceso por roles**:
  - **ROLE_USER**: Solo acceso a gestión de Citas
  - **ROLE_ADMIN**: Acceso completo a todos los CRUDs
- ✅ **Interfaz web** con Thymeleaf
- ✅ **Base de datos MySQL** con relaciones entre entidades

## 🗄️ Modelo de Base de Datos

```
┌─────────────┐         ┌──────────────┐
│   usuario   │────┐    │  profesional │
│             │    │    │              │
│ - id        │    │    │ - id         │
│ - nombre    │    │    │ - especialidad│
│ - email     │    │    │ - horario    │
│ - password  │    │    │ - usuario_id │
│ - telefono  │    │    └──────────────┘
│ - role      │    │            │
│ - fecha_reg │    │            │
└─────────────┘    │            │
       │           │            │
       │           └────────────┼────────┐
       │                        │        │
       │                        ▼        │
       │                  ┌──────────┐   │
       └─────────────────►│   cita   │◄──┘
                          │          │
                          │ - id     │
                          │ - fecha  │◄──┐
                          │ - estado │   │
                          │ - usuario│   │
                          │ - servicio   │
                          │ - profesional│
                          └──────────┘   │
                                         │
                          ┌──────────┐   │
                          │ servicio │───┘
                          │          │
                          │ - id     │
                          │ - nombre │
                          │ - descripcion
                          │ - duracion
                          │ - precio │
                          └──────────┘
```

## 🚀 Requisitos Previos

- **Java 17** o superior
- **Maven 3.6+**
- **MySQL 8.0+**
- **Eclipse IDE** (o cualquier IDE compatible con Spring Boot)
- **Postman** (para probar las APIs REST)

## ⚙️ Configuración

### 1. Configurar Base de Datos

Edita `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sistema_citas?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=tu_password
```

**Nota**: La base de datos y las tablas se crean automáticamente gracias a `spring.jpa.hibernate.ddl-auto=update`

### 2. Crear Usuario Administrador (Opcional)

Si deseas tener un administrador desde el inicio, ejecuta el script SQL:

```bash
mysql -u root -p < CREAR_ADMIN.sql
```

Esto creará un administrador con:
- **Email**: `admin@tattoostudio.com`
- **Password**: `admin123`

### 3. Ejecutar la Aplicación

**Desde Eclipse:**
1. Importar como proyecto Maven existente
2. Click derecho en el proyecto → Run As → Spring Boot App

**Desde línea de comandos:**
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

### 4. Primera Vez - Crear Usuarios

**Opción A - Registrarse como Usuario Normal:**
1. Acceder a `http://localhost:8080/`
2. Click en "¿No tienes cuenta? Regístrate"
3. Completar el formulario
4. Iniciar sesión

**Opción B - Usar Administrador (si ejecutaste el script):**
1. Acceder a `http://localhost:8080/`
2. Iniciar sesión con `admin@tattoostudio.com` / `admin123`

## 👥 Credenciales

### Administrador (si ejecutaste CREAR_ADMIN.sql)
- **Email**: `admin@tattoostudio.com`
- **Password**: `admin123`
- **Acceso**: Todos los CRUDs

### Usuarios Normales
Los usuarios normales se crean mediante el formulario de registro en la aplicación web.
- **Acceso**: Solo CRUD de Citas y edición de su propio perfil

## 🔐 Sistema de Roles y Permisos

### ROLE_USER (Usuario Normal)
- ✅ Ver, crear, editar y eliminar **citas**
- ✅ Editar **su propio perfil** (nombre, teléfono, contraseña)
- ✅ Acceso a `/citas`, `/api/citas` y `/perfil`
- ❌ Sin acceso a gestión de usuarios, profesionales o servicios

### ROLE_ADMIN (Administrador)
- ✅ Acceso completo a todos los CRUDs
- ✅ Gestión de usuarios (`/usuarios`, `/api/usuarios`)
- ✅ Gestión de profesionales (`/profesionales`, `/api/profesionales`)
- ✅ Gestión de servicios (`/servicios`, `/api/servicios`)
- ✅ Gestión de citas (`/citas`, `/api/citas`)
- ✅ Editar su propio perfil (`/perfil`)

## 🌐 Rutas de la Aplicación

### Rutas Públicas
- `/` - Redirige automáticamente a `/login`
- `/login` - Inicio de sesión (primera vista de la aplicación)
- `/register` - Registro de nuevos usuarios

### Rutas Protegidas (Requieren autenticación)

#### Para Usuarios (ROLE_USER)
- `/citas` - Listar citas (vista inicial después de login)
- `/citas/new` - Crear nueva cita
- `/citas/edit/{id}` - Editar cita
- `/citas/delete/{id}` - Eliminar cita
- `/perfil` - Ver y editar su propio perfil

#### Para Administradores (ROLE_ADMIN)
- `/usuarios` - CRUD de usuarios (vista inicial después de login)
- `/profesionales/**` - CRUD de profesionales
- `/servicios/**` - CRUD de servicios
- `/citas/**` - CRUD de citas
- `/perfil` - Ver y editar su propio perfil

## 📡 APIs REST

Todas las APIs REST están bajo el prefijo `/api` y requieren autenticación.

### Endpoints Disponibles

#### API de Citas (`/api/citas`)
**Acceso**: ROLE_USER, ROLE_ADMIN

- `GET /api/citas` - Listar todas las citas
- `GET /api/citas/{id}` - Obtener cita por ID
- `POST /api/citas` - Crear nueva cita
- `PUT /api/citas/{id}` - Actualizar cita
- `DELETE /api/citas/{id}` - Eliminar cita

#### API de Usuarios (`/api/usuarios`)
**Acceso**: ROLE_ADMIN únicamente

- `GET /api/usuarios` - Listar todos los usuarios
- `GET /api/usuarios/{id}` - Obtener usuario por ID
- `POST /api/usuarios` - Crear nuevo usuario
- `PUT /api/usuarios/{id}` - Actualizar usuario
- `DELETE /api/usuarios/{id}` - Eliminar usuario

#### API de Profesionales (`/api/profesionales`)
**Acceso**: ROLE_ADMIN únicamente

- `GET /api/profesionales` - Listar todos los profesionales
- `GET /api/profesionales/{id}` - Obtener profesional por ID
- `POST /api/profesionales` - Crear nuevo profesional
- `PUT /api/profesionales/{id}` - Actualizar profesional
- `DELETE /api/profesionales/{id}` - Eliminar profesional

#### API de Servicios (`/api/servicios`)
**Acceso**: ROLE_ADMIN únicamente

- `GET /api/servicios` - Listar todos los servicios
- `GET /api/servicios/{id}` - Obtener servicio por ID
- `POST /api/servicios` - Crear nuevo servicio
- `PUT /api/servicios/{id}` - Actualizar servicio
- `DELETE /api/servicios/{id}` - Eliminar servicio

### 🧪 Probar APIs con Postman

Consulta el archivo **`POSTMAN_TESTING.md`** para instrucciones detalladas sobre cómo probar todas las APIs con Postman.

**Resumen rápido:**
1. Inicia sesión en la aplicación web
2. Copia la cookie `JSESSIONID` desde el navegador
3. En Postman, agrega un header: `Cookie: JSESSIONID=<tu-valor>`
4. Realiza peticiones a los endpoints

**Nota**: CSRF está deshabilitado para `/api/**`, no necesitas tokens CSRF.

## 🔧 Tecnologías Utilizadas

- **Spring Boot 3.3.0** - Framework principal
- **Spring Security 6** - Autenticación y autorización
- **Spring Data JPA** - Persistencia de datos
- **Hibernate** - ORM
- **MySQL** - Base de datos
- **Thymeleaf** - Motor de plantillas
- **Maven** - Gestión de dependencias
- **BCrypt** - Encriptación de contraseñas

## 📦 Dependencias Principales

```xml
<dependencies>
    <!-- Spring Boot Starters -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Thymeleaf Security -->
    <dependency>
        <groupId>org.thymeleaf.extras</groupId>
        <artifactId>thymeleaf-extras-springsecurity6</artifactId>
    </dependency>
    
    <!-- MySQL Driver -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

## 🏗️ Estructura del Proyecto

```
sistema-citas/
├── src/
│   ├── main/
│   │   ├── java/com/tattoostudio/sistemacitas/
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── CustomAuthenticationSuccessHandler.java
│   │   │   ├── controller/
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── RegistrationController.java
│   │   │   │   ├── CitaController.java
│   │   │   │   ├── UsuarioController.java
│   │   │   │   ├── ProfesionalController.java
│   │   │   │   ├── ServicioController.java
│   │   │   │   └── api/
│   │   │   │       ├── CitaRestController.java
│   │   │   │       ├── UsuarioRestController.java
│   │   │   │       ├── ProfesionalRestController.java
│   │   │   │       └── ServicioRestController.java
│   │   │   ├── model/
│   │   │   │   ├── Usuario.java
│   │   │   │   ├── Profesional.java
│   │   │   │   ├── Servicio.java
│   │   │   │   └── Cita.java
│   │   │   ├── repository/
│   │   │   │   ├── UsuarioRepository.java
│   │   │   │   ├── ProfesionalRepository.java
│   │   │   │   ├── ServicioRepository.java
│   │   │   │   └── CitaRepository.java
│   │   │   ├── service/
│   │   │   │   ├── CustomUserDetailsService.java
│   │   │   │   ├── UsuarioService.java
│   │   │   │   ├── ProfesionalService.java
│   │   │   │   ├── ServicioService.java
│   │   │   │   └── CitaService.java
│   │   │   └── SistemaCitasApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── templates/
│   │       └── static/
│   └── test/
├── pom.xml
├── README.md
├── POSTMAN_TESTING.md
└── SETUP_DATABASE.sql
```

## 🐛 Solución de Problemas Comunes

### Error: "Access Denied" al intentar acceder a un CRUD

**Causa**: El usuario no tiene el rol adecuado.

**Solución**: 
- Verifica que el usuario tenga el rol correcto en la base de datos
- Usuarios normales solo pueden acceder a `/citas`
- Administradores pueden acceder a todo

### Error: "403 Forbidden" en Postman

**Causa**: No estás autenticado o no tienes permisos.

**Solución**:
1. Asegúrate de incluir la cookie `JSESSIONID` en los headers
2. Verifica que el usuario tenga el rol necesario para ese endpoint
3. Para APIs REST, CSRF está deshabilitado, no necesitas token

### Error de conexión a MySQL

**Causa**: Credenciales incorrectas o MySQL no está corriendo.

**Solución**:
1. Verifica que MySQL esté corriendo
2. Comprueba las credenciales en `application.properties`
3. Asegúrate de que la base de datos `sistema_citas` exista

### Las contraseñas no funcionan

**Causa**: Las contraseñas deben estar encriptadas con BCrypt.

**Solución**:
- Usa el endpoint de registro (`/register`) para crear usuarios
- O usa el script `SETUP_DATABASE.sql` que incluye contraseñas ya encriptadas

## 📝 Notas Importantes

1. **Primera vista es Login**: Al acceder a la aplicación (`http://localhost:8080/`), automáticamente redirige al login. No hay página de inicio pública.

2. **Seguridad**: Las contraseñas se encriptan automáticamente con BCrypt al registrar usuarios.

3. **Roles**: Al registrarse, los usuarios reciben automáticamente el rol `ROLE_USER`. Para crear administradores, usa el script `CREAR_ADMIN.sql` o modifica manualmente la base de datos.

4. **Menú dinámico**: El menú de navegación se adapta automáticamente según el rol del usuario:
   - **Usuario normal**: Solo ve Citas y Mi Perfil
   - **Administrador**: Ve todos los CRUDs

5. **Edición de perfil**: Los usuarios solo pueden editar su propio perfil. El email no se puede modificar por seguridad.

6. **CSRF**: Está deshabilitado para las APIs REST (`/api/**`) para facilitar las pruebas con Postman.

7. **Sesiones**: La autenticación usa sesiones HTTP. La cookie `JSESSIONID` debe incluirse en todas las peticiones autenticadas.

8. **Formato de fechas**: Las fechas deben enviarse en formato ISO 8601: `YYYY-MM-DDTHH:mm:ss`

## 📞 Documentación Adicional

Para más información sobre el proyecto, consulta:
- **`FLUJO_VISUAL.md`** - Descripción detallada del flujo visual y experiencia de usuario
- **`POSTMAN_TESTING.md`** - Guía completa de pruebas con Postman
- **`CREAR_ADMIN.sql`** - Script para crear usuario administrador inicial

## 📄 Licencia

Este proyecto es de uso educativo.
