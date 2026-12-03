# BookStore POS – Aplicación web dinámica

Sistema de punto de venta para una librería, ampliado de Java de consola a una aplicación web con **Java 17, Spring Boot, Thymeleaf, JDBC y SQLite**. Incluye autenticación, sesiones HTTP, CRUD de libros, ventas de uno o varios libros por operación, validación de inventario e historial.

## Requisitos
- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Navegador web moderno.

## Ejecutar localmente
Desde la carpeta raíz del proyecto:

```bash
mvn clean test
mvn spring-boot:run
```
Abre `http://localhost:8080`.

## Funcionalidades principales
- Inicio y cierre de sesión con contraseñas protegidas mediante BCrypt.
- Administración del catálogo: registrar, consultar, buscar, editar y eliminar libros.
- Punto de venta con varios libros en una sola operación.
- Validación de cantidades y existencias, incluso si un libro aparece en más de un renglón.
- Registro transaccional de venta, detalles y actualización de inventario.
- Historial de ventas y panel principal.

## Acceso inicial
- Usuario: `admin`
- Contraseña: `Admin123!`

La cuenta inicial se crea automáticamente al arrancar, almacenando la contraseña mediante BCrypt. Cambia las credenciales iniciales antes de publicar el sistema en un entorno real. El acceso requiere sesión; cerrar sesión invalida la sesión HTTP.

## Funcionalidades
- **Autenticación:** formulario de inicio de sesión, validación de credenciales y sesión de 30 minutos.
- **CRUD de libros:** registrar, consultar, buscar por título/ISBN, editar y eliminar.
- **Ventas:** registrar uno o varios libros por operación, validar existencias, guardar el movimiento y descontar stock.
- **Historial:** consulta de ventas registradas.
- **Panel:** resumen de inventario, ventas recientes y alerta de stock bajo.

## Arquitectura
- `model`: entidades `Book` y `SaleItem`.
- `dao`: operaciones JDBC para libros, ventas y usuarios, registradas como repositorios Spring.
- `service`: reglas de negocio y validaciones, administradas por Spring.
- `database`: conexión e inicialización del esquema SQLite.
- `web`: controladores HTTP para autenticación, panel, libros y ventas; reciben sus dependencias por constructor.
- `config`: configuración de contraseña e interceptor de sesión.
- `resources/templates`: vistas HTML Thymeleaf.
- `resources/static/css`: estilos de la interfaz.
- `src/test`: pruebas unitarias con JUnit 5 y Mockito para ventas y catálogo.

## Base de datos
Al iniciar, la aplicación crea la carpeta `database/` y el archivo `bookstore.db` si no existen. El esquema se encuentra también en `database.sql`. Las tablas principales son `users`, `books`, `sales` y `sale_details`.

## Publicación
La aplicación escucha en el puerto definido por la variable de entorno `PORT` (por defecto 8080). Puede desplegarse en un servicio que admita aplicaciones Java/Spring Boot. **Importante:** SQLite guarda los datos en un archivo local; para un despliegue persistente configura un disco persistente en el proveedor o migra la capa DAO a una base de datos administrada como PostgreSQL/MySQL. No se debe asumir que el almacenamiento efímero de un hosting conserva la base de datos después de reinicios o nuevos despliegues.

## Pruebas automatizadas

Ejecuta desde la raíz del proyecto:

```bash
mvn clean test
```

Las pruebas cubren el cálculo y validación de ventas, disponibilidad de existencias y reglas básicas del catálogo. Mockito simula los DAO para aislar los servicios de la base de datos.

## Evidencia para ADA 7
1. Mostrar el sitio web en ejecución.
2. Explicar el servidor Spring Boot y el puerto de ejecución.
3. Mostrar los controladores en `web/`, los DAO, los servicios y las vistas Thymeleaf.
4. Demostrar alta, consulta, edición y eliminación de libros.
5. Demostrar el registro de una venta con varios libros y la validación de existencias.
6. Explicar `HttpSession`, el interceptor `LoginInterceptor` y el cierre de sesión.
7. Mostrar el esquema y las tablas de SQLite.

## Nota
Este proyecto es una base funcional de desarrollo académico. Antes de producción conviene añadir gestión de usuarios, cambio de contraseña, protección CSRF, roles administrativos y migración a una base de datos de servidor.

### Despliegue con Docker / Render
Se incluye `Dockerfile` para construir la aplicación y `render.yaml` como ejemplo de servicio con disco persistente. El disco persistente es importante porque la base SQLite se guarda como archivo. En otro proveedor, configura `BOOKSTORE_DB_PATH` apuntando a una ruta persistente y define `PORT` según lo requiera el servicio. El despliegue real requiere una cuenta del proveedor y debe verificarse después de publicar.
