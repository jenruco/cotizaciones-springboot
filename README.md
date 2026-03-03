# 📋 Microservicio de Gestión de Cotizaciones

API REST desarrollada con **Java 17** y **Spring Boot** para la gestión de cotizaciones comerciales. Permite administrar clientes, productos y cotizaciones con sus respectivos detalles, incluyendo cálculo automático de rentabilidad.

---

## 🧱 Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Oracle Database
- Swagger / OpenAPI 3 (SpringDoc)
- Lombok
- Maven

---

## ⚙️ Configuración de la base de datos Oracle

### 1. Crear el usuario y otorgar permisos

Conectarse a Oracle como `SYSDBA` y ejecutar:

```sql
CREATE USER cotizaciones IDENTIFIED BY cotizaciones123;

GRANT CONNECT, RESOURCE TO cotizaciones;
GRANT UNLIMITED TABLESPACE TO cotizaciones;
```

### 2. Crear las tablas

Ejecuta el script `util.sql` ubicado en la raíz del proyecto. Este crea las siguientes tablas:

- `cliente`
- `producto`
- `cotizacion`
- `cotizacion_detalle`

### 3. Configurar `application.properties`

```properties
# Datasource Oracle
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:XE
spring.datasource.username=cotizaciones
spring.datasource.password=cotizaciones123
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.OracleDialect
```

> ⚠️ Ajustar el host, puerto y SID/Service Name según la instancia de Oracle.

---

## 🚀 Levantar el microservicio

### Requisitos previos

- Java 17 instalado (`java -version`)
- Maven instalado
- Oracle Database corriendo y configurado

### Pasos

**1. Clonar el repositorio**

```bash
git clone <url-del-repositorio>
cd cotizacion
```

**2. Compilar el proyecto**

```bash
mvn clean install
```

**3. Ejecutar la aplicación**

```bash
mvn spring-boot:run
```


La aplicación estará disponible en: `http://localhost:8080`

---

## 📚 Documentación Swagger

Una vez levantado el servicio, accede a la documentación interactiva de la API en:

```
http://localhost:8080/swagger-ui/index.html
```

Desde ahí es posible explorar y probar todos los endpoints disponibles agrupados por módulo: **Clientes**, **Productos** y **Cotizaciones**.

---

## 📡 Endpoints principales

### Clientes — `/api/clientes`

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/api/clientes` | Crear nuevo cliente |
| `GET` | `/api/clientes` | Obtener todos los clientes |
| `GET` | `/api/clientes/{id}` | Obtener cliente por ID |
| `PUT` | `/api/clientes/{id}` | Editar cliente |
| `DELETE` | `/api/clientes/{id}` | Eliminación lógica (soft-delete) |

### Productos — `/api/productos`

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/api/productos` | Crear nuevo producto |
| `GET` | `/api/productos` | Obtener todos los productos |
| `GET` | `/api/productos/{id}` | Obtener producto por ID |
| `PUT` | `/api/productos/{id}` | Editar producto |
| `PUT` | `/api/productos/costo-producto/{id}` | Actualizar costo y PVP |
| `DELETE` | `/api/productos/{id}` | Eliminación lógica |

### Cotizaciones — `/api/cotizaciones`

| Método | Ruta | Descripción |
|--------|------|-------------|
| `POST` | `/api/cotizaciones` | Crear nueva cotización |
| `GET` | `/api/cotizaciones` | Obtener todas las cotizaciones |
| `GET` | `/api/cotizaciones/{id}` | Obtener cotización por ID |
| `PUT` | `/api/cotizaciones/{id}` | Editar cotización |
| `DELETE` | `/api/cotizaciones/{id}` | Eliminación lógica |
| `PUT` | `/api/cotizaciones/agregar-item/{id}` | Agregar ítem al detalle |
| `DELETE` | `/api/cotizaciones/eliminar-item/{id}` | Eliminar ítem del detalle |

---

## 🗂️ Estructura del proyecto

```
src/
└── main/
    └── java/com/jenruco/cotizacion/
        ├── application/
        │   └── service/          # Lógica de negocio (ServiceImpl)
        ├── domain/
        │   ├── model/            # Entidades del dominio
        │   └── port/
        │       ├── in/           # Interfaces de entrada (servicios)
        │       └── out/          # Interfaces de salida (repositorios)
        ├── exception/            # Manejo global de excepciones
        └── infraestructure/
            └── adapter/
                └── in/
                    ├── controller/   # Controllers REST + DTOs
                    └── mapper/       # Mappers entidad ↔ DTO
```

El proyecto sigue una arquitectura hexagonal (puertos y adaptadores).

---

## 🛡️ Manejo de errores

El microservicio cuenta con un `GlobalExceptionHandler` que centraliza las respuestas de error. Todos los errores devuelven la siguiente estructura:

```json
{
  "code": 400,
  "message": "Descripción del error",
  "date": "2025-01-01T10:00:00"
}
```

Los errores manejados incluyen validaciones de campos (`@Valid`), violaciones de integridad de datos, excepciones personalizadas (`CustomException`) y errores internos del servidor.

---

## 📝 Notas adicionales

- Las eliminaciones son **lógicas** (soft-delete): se marca el campo `estado = 'I'` en lugar de eliminar el registro físicamente.
- Al crear o editar una cotización, el sistema **recalcula automáticamente** el total PVP, total costo y rentabilidad.
- La validación del RUC se realiza mediante la clase utilitaria `ValidarRuc` al crear o editar clientes.