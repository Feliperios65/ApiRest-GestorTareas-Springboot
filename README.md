# 🚀 API REST Administrador de tareas con Spring Boot


**Una API RESTful robusta y escalable para una gestión eficiente de tareas, creada con Spring Boot.**

</div>

## 📖 Descripcion

Este repositorio alberga una potente API REST de backend diseñada para administrar tareas. Desarrollado utilizando Java y el marco Spring Boot, proporciona un conjunto completo de puntos finales para crear, recuperar, actualizar y eliminar tareas (operaciones CRUD). La API está construida con un enfoque en la mantenibilidad, la escalabilidad y el cumplimiento de los principios RESTful, lo que la convierte en una base ideal para diversas aplicaciones de gestión de tareas, desde simples organizadores personales hasta complejas herramientas de gestión de proyectos.

## ✨ Características

🎯 Tarea Operaciones CRUD: Capacidades completas para crear, leer, actualizar y eliminar tareas.
🌐 Diseño de API RESTful: Se adhiere al estilo arquitectónico REST para una comunicación clara.
🛠️ Potencia de la bota de resorte: Aprovecha las características de rápido desarrollo y el sólido ecosistema de Spring Boot.
🗄️ Persistencia de la base de datos: Integración perfecta con bases de datos relacionales utilizando Spring Data JPA.
⚙️ Entorno configurable: Fácil configuración para diferentes entornos (desarrollo, producción) vía application.properties.
✅ Manejo robusto de errores: Proporciona respuestas de error significativas para varios escenarios.

## 🛠️ Tech Stack

**Backend:**

[![Java](https://img.shields.io/badge/Java-007396?style=for-the-badge&logo=java&logoColor=white)](https://www.java.com/)

[![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)

[![Maven](https://img.shields.io/badge/Apache_Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org/)

**Database :**

[![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white)](https://spring.io/projects/spring-data-jpa)

[![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)](https://hibernate.org/)

[![H2 Database](https://img.shields.io/badge/H2_Database-F03C02?style=for-the-badge&logo=h2&logoColor=white)](https://www.h2database.com/html/main.html) (Recommended for local development)
<!-- Optional: If other databases are explicitly supported, add badges like PostgreSQL or MySQL -->

## 🚀 Inicio rápido

Sigue estos pasos para poner en marcha tu entorno de desarrollo local.

### Requisitos previos

Antes de comenzar, asegúrate de tener instalado lo siguiente:

- **Java Development Kit (JDK)**: Versión 17 o posterior.
- [Descargar OpenJDK](https://openjdk.java.net/install/index.html)
- **Apache Maven**: Versión 3.6 o posterior.
- [Descargar Maven](https://maven.apache.org/download.cgi)
- **Una base de datos relacional**:
- Para desarrollo, la base de datos H2 integrada se suele usar por defecto con Spring Boot.
- Para producción o desarrollo externo, se recomienda una base de datos como PostgreSQL o MySQL.

### Instalación

1.  **Clonar el repositorio**
    ```bash
    git clone https://github.com/Feliperios65/ApiRest-GestorTareas-Springboot.git
    cd ApiRest-GestorTareas-Springboot
    ```

2.  **Configurar variables de entorno y base de datos**
La aplicación utiliza `src/main/resources/application.properties` para la configuración.

- **Configuración de la base de datos**:
Por defecto, Spring Boot puede configurar una base de datos H2 en memoria. Si desea utilizar una base de datos externa (por ejemplo, PostgreSQL, MySQL), deberá actualizar `application.properties` con los datos de conexión de su base de datos.

  Ejemplo para PostgreSQL:
        ```properties
        spring.datasource.url=jdbc:postgresql://localhost:5432/your_database_name
        spring.datasource.username=your_username
        spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update # or create, validate
        spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
        ```
       Asegúrese de que el controlador JDBC correspondiente esté presente en `pom.xml` si aún no está (por ejemplo, la dependencia `postgresql`).

- **Puerto del servidor**:
El puerto predeterminado para las aplicaciones Spring Boot es 8080. Puede cambiarlo en `application.properties` si es necesario:
```properties
server.port=8081
```

3. **Construir el proyecto**
Use Maven para compilar el proyecto. Esto descargará las dependencias y compilará el código.
 ```bash
mvn clean install
```

4. **Iniciar el servidor API**
Puede ejecutar la aplicación directamente usando el plugin Maven de Spring Boot:
```bash
mvn spring-boot:run
```
Alternativamente, después de compilar, puede ejecutar el archivo JAR generado:
```bash
java -jar target/ApiRest-GestorTareas-Springboot-0.0.1-SNAPSHOT.jar # Ajuste la versión según sea necesario
```

5. **Acceder a la API**
La API se ejecutará en `http://localhost:[puerto]` (predeterminado: 8080).

## 📁 Project Structure

```
ApiRest-GestorTareas-Springboot/
├── .mvn/ # Archivos de envoltura de Maven (garantiza el uso consistente de Maven)
├── src/ # Directorio del código fuente
│ ├── main/ # Código fuente de la aplicación principal
│ │ ├── java/ # Archivos fuente de Java
│ │ │ └── com/
│ │ │ └── example/
│ │ │ └── task/ # Estructura del paquete (p. ej., controlador, servicio, repositorio, modelo)
│ │ │ ├── controller/ # Puntos finales de la API REST
│ │ │ ├── model/ # Entidades de datos (p. ej., Task.java)
│ │ │ ├── repository/ # Capa de acceso a datos (p. ej., TaskRepository.java)
│ │ │ └── service/ # Lógica de negocio (p. ej., TaskService.java)
│ │ └── resources/ # Recursos de la aplicación
│ │ ├── application.properties # Archivo de configuración principal
│ │ └── static/ # Recursos web estáticos (si los hay)
│ │ └── templates/ # Plantillas (si las hay, p. ej., Thymeleaf)
│ └── test/ # Archivos fuente de prueba (para Pruebas unitarias/de integración)
│ └── java/
│ └── com/
│ └── example/
│ └── tasks/
│ └── ... # Clases de prueba
├── pom.xml # Modelo de objetos del proyecto Maven (define las dependencias y el proceso de compilación)
├── mvnw # Script de Maven Wrapper (Linux/macOS)
├── mvnw.cmd # Script de Maven Wrapper (Windows)
└── .gitignore # Especifica que se deben ignorar los archivos no rastreados intencionalmente
```

## ⚙️ Configuración

La configuración principal de esta aplicación Spring Boot se gestiona mediante `src/main/resources/application.properties`.

### Variables de entorno

Si bien no se utilizan explícitamente mediante archivos `.env` en una configuración típica de Spring Boot, los valores de `application.properties` pueden sobrescribirse mediante variables de entorno del sistema o argumentos de la línea de comandos. Por ejemplo, para configurar el puerto del servidor:

```bash
java -jar your-app.jar --server.port=8081
```

O bien, configurando una variable de entorno antes de la ejecución:

```bash
export SERVER_PORT=8081
java -jar your-app.jar
```

### Propiedades de configuración

| Propiedad | Descripción | Predeterminado | Ejemplo |

|----------|-------------|---------|---------|

| `server.port` | Puerto en el que se ejecutará el servidor API. | `8080` | `server.port=8081` |

| `spring.datasource.url` | URL JDBC para la conexión a la base de datos. | (H2 predeterminado) | `spring.datasource.url=jdbc:postgresql://localhost:5432/tasksdb` |

| `spring.datasource.username` | Nombre de usuario para el acceso a la base de datos. | `sa` (H2 predeterminado) | `spring.datasource.username=admin` |

| `spring.datasource.password` | Contraseña para el acceso a la base de datos. | (vacío para H2 predeterminado) | `spring.datasource.password=secret` |

| `spring.jpa.hibernate.ddl-auto` | Estrategia de generación de DDL de Hibernate. | `none` (o `update` en dev) | `spring.jpa.hibernate.ddl-auto=update` |

| `spring.jpa.show-sql` | Habilitar el registro de sentencias SQL. | `false` | `spring.jpa.show-sql=true` |

## 📚 API Reference

Esta sección describe los puntos finales de API principales para la gestión de tareas.

### URL base

`http://localhost:[puerto]/api/v1/tareas` (el puerto predeterminado es 8080)

### Estructura del objeto de tarea

Las tareas suelen tener la siguiente estructura (ejemplo):
```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs, bread, butter",
  "state": "in progress",
  "priority": mid,
  "createdAt": "2025-12-15T10:00:00Z",
  "updatedAt": "2025-12-15T10:00:00Z"
}
```

### Endpoints

#### `OBTENER /api/tareas`

Recupera una lista de todas las tareas.

- **Respuesta `200 OK`**: 
```json 
[ 
{ "id": 1, "title": "Comprar alimentos", "state": "en progreso", ... }, 
{ "id": 2, "title": "Llamar a mamá", "state": "en progreso", ... } 
] 
```

#### `GET /api/v1/tareas/{id}`

Rescupera una sola tarea por ID.

- **Parámetros**: 
- `id` (ruta): El único identificador de una tarea
- **Respuesta `200 OK`**: 
```json 
{ "id": 1, "title": "Comprar alimentos", "state": "en progreso", ... } 
```
- **Respuesta `404 No encontrada`**: si la tarea no existe

#### `POST /api/v1tasks`

Crear nueva tarea.

- **Cuerpo de la solicitud**: 
```json 
{ 
"title": "Aprender Spring Boot", 
"description": "Completa un tutorial sobre los conceptos básicos de Spring Boot", 
"estado": "en progreso" 
} 
```
- **Respuesta `201 Creado`**: La tarea recién creada. 
```json 
{ "id": 3, "title": "Aprender Spring Boot", "descripción": "...", "estado": "en progreso", ... } 
```
- **Respuesta `400 Solicitud incorrecta`**: si el cuerpo de la solicitud no es válido (por ejemplo, falta el título).

#### `PUT /api/v1/tareas/{id}`

Actualiza una tarea existente.

- **Parámetros**: 
- `id` (ruta): El identificador único de la tarea a actualizar.
- **Cuerpo de la solicitud**: 
```json 
{ 
"title": "Aprenda Spring Boot Avanzado", 
"description": "Explora Spring Security y AOP", 
"state": verdadero 
} 
```
- **Respuesta `200 OK`**: La tarea actualizada. 
```json 
{ "id": 3, "title": "Aprenda Spring Boot Advanced", "descripción": "...", "estado": "en progreso", ... } 
```
- **Respuesta `400 Solicitud incorrecta`**: si el cuerpo de la solicitud no es válido.
- **Respuesta `404 No encontrada`**: Si la tarea no existe.

#### `BORRAR /api/v1/tareas/{id}`

Elimina una tarea por su ID.

- **Parámetros**: 
- `id` (ruta): El identificador único de la tarea a eliminar.
- **Respuesta `204 Sin contenido`**: Si la tarea se eliminó correctamente.
- **Respuesta `404 No encontrada`**: Si la tarea no existe.

---
<div align="center">

**⭐ Star this repo if you find it helpful!**

Made with ❤️ by [Feliperios65](https://github.com/Feliperios65)

</div>

