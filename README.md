# Gestión de Usuarios (MVC con Java Servlets y JSP)

Aplicación web educativa desarrollada en Java bajo el patrón arquitectónico **Modelo-Vista-Controlador (MVC)** utilizando **Jakarta Servlets**, **JSP**, **JSTL** y conexión a base de datos relacional mediante **JDBC** (con patrón **Singleton** y enfoque **Active Record** en el modelo `Persona`).

---

## Propósito y descripción del proyecto

Este proyecto tiene como objetivo practicar los fundamentos del desarrollo web en Java con arquitectura MVC sin frameworks pesados, separando:

- **Modelo (`Persona` + paquete `clases.bdd`)**: representación de los datos como JavaBean y operaciones de acceso a la base de datos.
- **Controladores (`HttpServlet`)**: recepción de peticiones HTTP (`GET`/`POST`), comunicación con el modelo y redirección hacia las vistas.
- **Vistas (`HTML` / `JSP`)**: presentación de la información y formularios al usuario.

### Funcionalidades CRUD

La aplicación contempla las cuatro operaciones básicas sobre la entidad `Persona` (`id`, `cedula`, `nombre`, `apellido`):

- **Crear (`Create`)**: formulario y servlet dedicado para registrar una nueva persona en la base de datos (`CrearPersona.java` -> `crear.jsp`).
- **Listar (`Read`)**: consulta y visualización de todas las personas registradas (`GestionUsuarios.java` -> `listar.jsp`).
- **Actualizar (`Update`)**: carga de datos existentes por `id` y guardado de modificaciones (`ActualizarPersona.java` -> `actualizar.jsp`).
- **Eliminar (`Delete`)**: confirmación y eliminación de un registro por `id` (`EliminarPersona.java` -> `eliminar.jsp`).

> **Nota:** Esta aplicación no cuenta con sistema de autenticación/login; al desplegarla se accede directamente a la página de inicio y al listado.

---

### Rutas y validaciones

| Ruta | Métodos | Descripción |
| --- | --- | --- |
| `/` (`index.html`) | `GET` | Página de inicio con integrantes y acceso al listado |
| `/listar` | `GET`, `POST` | Consulta y muestra todas las personas registradas |
| `/CrearPersona` | `GET`, `POST` | Muestra el formulario y registra una nueva persona |
| `/ActualizarPersona` | `GET`, `POST` | Carga los datos por `id` y guarda las modificaciones |
| `/EliminarPersona` | `GET`, `POST` | Muestra confirmación por `id` y elimina el registro |

- Todos los campos (`cedula`, `nombre`, `apellido`) son obligatorios.
- `cedula`: solo dígitos numéricos, máximo **10 caracteres**.
- `nombre` y `apellido`: máximo **100 caracteres**.
- Diseño responsive web-first con tabla adaptable a tarjetas en pantallas pequeñas.

---

## Desarrolladores

- **Erick Bajaña** *(Configuración JDBC, base de datos, eliminación y estilos base)*
- **Andrés Veas** *(Listado de personas)*
- **Franciel Tipantuña** *(Creación de personas, mejoras responsive, refactor CRUD y documentación)*
- **Sabina Zabala** *(Actualización de personas)*

---

## Requisitos previos

- **JDK** (Java 21+ / configurado en `pom.xml` con `<release>25</release>`, adaptable según tu JDK local)
- **Apache Tomcat 10.1 o 11** *(necesario por el uso de `jakarta.servlet` / `jakarta.tags.core`)*
- **Apache Maven** *(incluido en Eclipse mediante m2e, o instalado en el sistema para compilación manual)*
- **Gestor de base de datos** (cualquiera de las siguientes opciones):
  - **MariaDB** (instalación local independiente)
  - **XAMPP** (incluye servidor MySQL/MariaDB y phpMyAdmin)
  - **MySQL Server** (cualquier versión reciente, ej. MySQL 8.x)
- **IDE recomendado:** Eclipse IDE for Enterprise Java and Web Developers

---

## Estructura de archivos

La estructura sigue la convención de un proyecto web Maven, considerando **un servlet por operación CRUD** y **un archivo `.jsp` por operación CRUD**:

```text
Labo4-MVC-GestionUsuarios/
├── pom.xml                                        # Dependencias (JSTL, EL, drivers MariaDB y MySQL)
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── clases/
        │       ├── Persona.java                   # Modelo (JavaBean / Active Record)
        │       ├── GestionUsuarios.java           # Servlet Listar (/listar)
        │       ├── ActualizarPersona.java         # Servlet Actualizar (/ActualizarPersona)
        │       ├── EliminarPersona.java           # Servlet Eliminar (/EliminarPersona)
        │       ├── CrearPersona.java              # [Por agregar] Servlet Crear (/CrearPersona)
        │       └── bdd/
        │           ├── DatabaseConfig.java        # Singleton: lee application.properties
        │           ├── DatabaseConnection.java    # Singleton: administra la Connection JDBC
        │           └── script.sql                 # Script de creación de BD, tabla, usuario y datos
        ├── resources/
        │   └── application.properties             # Configuración de conexión a la BD local
        └── webapp/
            ├── index.html                         # Página de inicio (presentación e integrantes)
            ├── listar.jsp                         # Vista Read (listado de personas)
            ├── actualizar.jsp                     # Vista Update (editar persona)
            ├── eliminar.jsp                       # Vista Delete (confirmar eliminación)
            ├── crear.jsp                          # [Por agregar] Vista Create (nueva persona)
            ├── css/
            │   └── styles.css                     # Hoja de estilos base
            ├── META-INF/
            │   └── MANIFEST.MF
            └── WEB-INF/
                └── web.xml                        # Descriptor de despliegue Jakarta EE 6.0
```

---

## Configuración de la base de datos (MariaDB vs. MySQL / XAMPP)

El proyecto ya incluye en `pom.xml` los dos conectores JDBC (`mariadb-java-client` y `mysql-connector-j`), por lo que **no necesitas descargar archivos `.jar` manualmente**.

### Paso 1: Clonar el repositorio

```bash
git clone <URL_DEL_REPOSITORIO>
cd Labo4-MVC-GestionUsuarios
```

### Paso 2: Iniciar el servicio y ejecutar `script.sql`

El archivo `src/main/java/clases/bdd/script.sql` crea la base de datos `gestionPersonas`, la tabla `personas`, el usuario `'user'@'localhost'` (con contraseña `12345`) con permisos totales sobre esa base e inserta 3 registros de ejemplo.

#### Opción A: Si usas MariaDB

1. Asegúrate de que el servicio de **MariaDB** esté iniciado (en Windows puedes verificarlo en *Servicios* -> `MariaDB`).
2. Abre tu cliente favorito (HeidiSQL, DBeaver, o la consola de MariaDB con `mariadb -u root -p`).
3. Ejecuta el contenido completo de `src/main/java/clases/bdd/script.sql`.
4. **Qué tocar en `src/main/resources/application.properties`:**
   - **No necesitas cambiar el driver ni el protocolo**, ya viene listo para MariaDB:
     ```properties
     db.driver=org.mariadb.jdbc.Driver
     db.protocol=mariadb
     db.host=localhost
     db.port=3306
     db.name=gestionPersonas
     db.user=user
     db.password=12345
     ```
   - **Solo cambia** `db.port` si instalaste MariaDB en otro puerto (por ejemplo `3307`), o `db.password` si cambiaste la contraseña del usuario `user`.

#### Opción B: Si usas MySQL de XAMPP

1. Abre el **XAMPP Control Panel** y haz clic en **Start** en la fila de **MySQL** *(y en Apache si vas a usar phpMyAdmin)*.
2. **Verifica el puerto** que aparece junto a MySQL en XAMPP (normalmente es `3306`; si cambiaste el puerto por conflicto con otra BD, anótalo).
3. Haz clic en **Admin** (en la fila de MySQL) o entra a `http://localhost/phpmyadmin` en tu navegador.
4. En phpMyAdmin, ve a la pestaña **SQL** (o **Importar**), pega o selecciona el archivo `src/main/java/clases/bdd/script.sql` y ejecútalo.
5. **Qué tocar en `src/main/resources/application.properties`:**
   - Las versiones actuales de XAMPP usan MariaDB internamente aunque el botón diga "MySQL", así que suele funcionar tal como está (`db.protocol=mariadb`).
   - Si prefieres usar explícitamente el protocolo/conector de MySQL o tienes un XAMPP antiguo con MySQL puro, cambia estas dos líneas en `src/main/resources/application.properties`:
     ```properties
     db.driver=com.mysql.cj.jdbc.Driver
     db.protocol=mysql
     ```
   - Si XAMPP te mostró otro puerto distinto a `3306`, actualiza `db.port`:
     ```properties
     db.port=3307
     ```

#### Opción C: Si usas MySQL Server (standalone, ej. MySQL 8.x)

1. Inicia el servicio de **MySQL** en tu sistema operativo (en Windows: *Servicios* -> `MySQL80` o similar; en Linux: `sudo systemctl start mysql`).
2. Abre **MySQL Workbench**, DBeaver o la consola (`mysql -u root -p`) y ejecuta `src/main/java/clases/bdd/script.sql`.
   - *Nota:* Si tu instalación de MySQL tiene activada la validación de contraseñas seguras y no te deja crear `'user'@'localhost'` con la contraseña `12345`, cámbiala por una contraseña más robusta en `script.sql` antes de ejecutarlo y actualiza `db.password` con el mismo valor.
3. **Qué cambiar obligatoriamente en `src/main/resources/application.properties`:**
   - Cambia `db.driver` y `db.protocol` para usar el driver oficial de MySQL:
     ```properties
     db.driver=com.mysql.cj.jdbc.Driver
     db.protocol=mysql
     db.host=localhost
     db.port=3306
     db.name=gestionPersonas
     db.user=user
     db.password=12345
     ```
   - Si cambiaste la contraseña del usuario `user` (o decides usar `root` con tu propia contraseña), colócala en `db.password=` (y en `db.user=` si cambias de usuario).

> **Importante:** Cada vez que modifiques `src/main/resources/application.properties`, guarda el archivo y recompila/republica el proyecto en Tomcat para que tome los nuevos valores.

---

## Ejecución en Eclipse IDE (Recomendado)

1. **Importar el proyecto:**
   - En Eclipse, ve a **File -> Import... -> Maven -> Existing Maven Projects**.
   - Selecciona la carpeta raíz `Labo4-MVC-GestionUsuarios` y finaliza.
2. **Actualizar dependencias Maven:**
   - Clic derecho sobre el proyecto -> **Maven -> Update Project...** (marca *Force Update of Snapshots/Releases* si es la primera vez) -> **OK**.
   - *(Si tu PC no tiene JDK 25 instalado, ajusta temporalmente `<release>` en `pom.xml` a tu versión de JDK o configura el Build Path en Eclipse).*
3. **Configurar Apache Tomcat en Eclipse:**
   - Abre la vista **Servers** (`Window -> Show View -> Servers`).
   - Clic en **Create a new server** -> selecciona **Apache -> Tomcat v10.1 Server** (o **v11.0**) -> apunta a la carpeta donde descomprimiste Tomcat.
4. **Desplegar y ejecutar:**
   - Asegúrate de que tu servicio de MariaDB/MySQL esté encendido y `script.sql` ejecutado.
   - Clic derecho sobre el proyecto -> **Run As -> Run on Server** -> selecciona tu Tomcat -> **Finish**.
   - Abre el navegador (o el navegador interno de Eclipse) en:
     ```text
     http://localhost:8080/GestionUsuarios/
     ```

---

## Ejecución en otros IDEs o despliegue manual

Si utilizas **IntelliJ IDEA**, **Visual Studio Code**, **Apache NetBeans** o prefieres desplegar sin integración directa del IDE:

1. **Compilar y empaquetar el archivo `.war` con Maven** desde la raíz del proyecto:
   ```bash
   mvn clean package
   ```
   Esto generará el archivo `target/GestionUsuarios-0.0.1-SNAPSHOT.war`.
2. **Desplegar manualmente en Apache Tomcat:**
   - Copia `target/GestionUsuarios-0.0.1-SNAPSHOT.war` a la carpeta `webapps/` de tu instalación de Apache Tomcat.
   - Renombra el archivo copiado a `GestionUsuarios.war` para que la ruta sea limpia.
3. **Iniciar Apache Tomcat:**
   - En Windows ejecuta `bin\startup.bat` dentro de la carpeta de Tomcat.
   - En Linux/macOS ejecuta `./bin/startup.sh`.
4. **Probar en el navegador:**
   - Tomcat descomprimirá el `.war` automáticamente y podrás acceder en:
     ```text
     http://localhost:8080/GestionUsuarios/
     ```

*(En IntelliJ IDEA Ultimate o NetBeans también puedes configurar Tomcat en Run/Debug Configurations apuntando al artefacto `war exploded` o `war`).*
