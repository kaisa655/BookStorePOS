# ADA 7 – Finalización del proyecto integrador: BookStore POS

## 1. Descripción de la versión final
BookStore POS es una aplicación web dinámica para administrar el inventario y las ventas de una librería. El navegador presenta la interfaz; Spring Boot recibe las peticiones HTTP; los controladores invocan servicios y DAO; JDBC consulta o modifica SQLite; y Thymeleaf genera la respuesta HTML.

## 2. Funcionalidades implementadas
- Inicio de sesión con usuario y contraseña almacenados en la tabla `users`.
- Contraseñas almacenadas con hash BCrypt.
- Sesión HTTP para conservar el usuario autenticado durante la navegación, con expiración de 30 minutos.
- Interceptor que restringe el panel, inventario y ventas a usuarios autenticados.
- Cierre de sesión con invalidación de la sesión.
- CRUD de libros: alta, consulta, búsqueda, actualización y eliminación.
- Registro de ventas con uno o varios libros en una misma operación, validación de existencias, historial y descuento de inventario.
- Posibilidad de agregar o quitar renglones de libros en el formulario de venta.
- Validación acumulada del stock cuando el mismo libro se agrega en más de un renglón; la venta se rechaza si la suma solicitada supera las existencias.
- Panel con resumen de libros, unidades, ventas recientes y stock bajo.

## 3. Arquitectura de la aplicación
| Componente | Responsabilidad |
|---|---|
| Interfaz web | Vistas HTML procesadas por Thymeleaf en `src/main/resources/templates`. |
| Servidor | Spring Boot recibe las solicitudes HTTP. |
| Controladores | `AuthController`, `DashboardController`, `BookController` y `SaleController`; utilizan inyección de dependencias por constructor. |
| Servicios | `BookService` y `SaleService` aplican validaciones y reglas de negocio y son administrados por Spring. |
| DAO | `BookDao`, `SaleDao` y `UserDao` ejecutan consultas preparadas con JDBC y son registrados como repositorios Spring. |
| Base de datos | SQLite almacena usuarios, libros, ventas y detalles. |
| Sesiones | `HttpSession` conserva la identidad del usuario y `LoginInterceptor` protege rutas. |

## 4. Base de datos y relaciones
- `users`: credenciales cifradas mediante hash y rol.
- `books`: ISBN, título, autor, precio y existencias.
- `sales`: fecha e importe total.
- `sale_details`: libro, cantidad, precio unitario y subtotal por venta.

Una venta puede contener varios detalles. Cada detalle referencia un libro. Las claves foráneas se activan en cada conexión SQLite.

## 5. Reglas de negocio demostrables
1. ISBN, título y autor son obligatorios; el precio y las existencias no pueden ser negativos.
2. Una venta debe contener al menos un artículo, con cantidad mayor que cero y precio no negativo.
3. No se permite vender más unidades que las disponibles. El registro de la venta, sus detalles y el descuento de existencias se ejecutan en una transacción; si falla una operación, se revierte la transacción.

## 6. Pruebas unitarias

Se incluyen pruebas automatizadas con JUnit 5 y Mockito:
- `SaleServiceTest`: cálculo, redondeo, validación de conceptos, libro existente, stock disponible, venta con varios libros y validación de cantidades acumuladas por libro.
- `BookServiceTest`: validación de libro, campos obligatorios, precio, existencias e identificador.

Ejecutar con `mvn clean test`. Las pruebas simulan los DAO y no necesitan alterar la base SQLite.

## 7. Ejecución local
Requisitos: JDK 17 o superior y Maven 3.8 o superior.

```bash
mvn clean test
mvn spring-boot:run
```
Abrir `http://localhost:8080`.

Acceso de demostración inicial: `admin` / `Admin123!`. La aplicación crea tres libros de ejemplo cuando no existen. Cambiar las credenciales de demostración antes de cualquier uso real.

## 8. Guion sugerido para el video (3 a 5 minutos)

**0:00–0:25 | Presentación.** Presentar brevemente a los integrantes y el propósito de BookStore POS.

**0:25–0:55 | Ejecución y servidor.** Mostrar la aplicación en el navegador. Explicar que Spring Boot funciona como servidor web y que localmente escucha en el puerto 8080. Si ya se publicó, mostrar la URL pública real y el proveedor utilizado.

**0:55–1:35 | Scripts y estructura.** Mostrar `web/` y explicar que los controladores reciben las solicitudes. Mostrar `service/` para las reglas, `dao/` para JDBC y `templates/` para las vistas HTML de Thymeleaf.

**1:35–2:35 | CRUD.** Crear un libro, buscarlo, editar sus datos y eliminar un registro de prueba que no tenga ventas asociadas. Explicar que `BookController` recibe los formularios y `BookService` valida antes de llamar a `BookDao`.

**2:35–3:25 | Ventas y base de datos.** Agregar dos libros distintos a una misma venta, confirmar la operación, mostrar el historial y comprobar que el inventario de ambos disminuyó. Después intentar una cantidad mayor al stock y mostrar el rechazo. Explicar la validación acumulada y la transacción de `SaleDao`.

**3:25–4:05 | Sesiones.** Mostrar `AuthController`, el atributo `user` de `HttpSession`, `LoginInterceptor` y el método de cierre de sesión. Cerrar sesión e intentar abrir `/dashboard` para evidenciar que se solicita autenticación.

**4:05–4:30 | Cierre.** Mostrar el repositorio, mencionar la base de datos y resumir las funciones completadas.

Ajustar los tiempos y la participación a la duración real. No afirmar que el sitio está publicado hasta disponer de una URL pública comprobada.

## 9. Enlaces de entrega
- Sitio publicado: [Agregar URL pública real después del despliegue].
- Repositorio GitHub: [Agregar URL del repositorio actualizado].
- Video demostrativo: [Agregar enlace con permisos de visualización].

## 10. Lista de verificación
- [ ] `mvn clean test` termina correctamente y se guardó evidencia del resultado.
- [ ] La aplicación inicia y permite iniciar sesión.
- [ ] Las rutas privadas redirigen al login cuando no hay sesión.
- [ ] Crear, consultar, buscar, editar y eliminar libros.
- [ ] Registrar una venta con dos o más libros y comprobar el descuento de stock de cada uno.
- [ ] Repetir un libro en dos renglones y comprobar que se valida la cantidad acumulada.
- [ ] Rechazar una venta con cantidad superior al stock.
- [ ] Consultar el historial de ventas.
- [ ] Cerrar sesión e intentar volver a una ruta privada.
- [ ] Configurar almacenamiento persistente para SQLite si el hosting usa contenedores efímeros.
- [ ] Publicar y comprobar la URL pública desde una ventana privada.
- [ ] Subir el código actualizado a GitHub.
- [ ] Grabar video de 3 a 5 minutos y comprobar sus permisos.

## 11. Consideraciones de despliegue
El proyecto incluye `Dockerfile` y un ejemplo `render.yaml`. SQLite necesita almacenamiento persistente: en Render el ejemplo monta un disco en `/var/data` y configura `BOOKSTORE_DB_PATH`. El proveedor puede cobrar por discos persistentes. La publicación debe realizarse desde la cuenta del equipo y validarse manualmente. No se incluye una URL pública porque todavía no se ha desplegado desde una cuenta del usuario.

Para un entorno productivo se recomienda migrar SQLite a una base de datos administrada, habilitar protección CSRF, administrar credenciales mediante variables seguras y crear una pantalla para cambiar la contraseña inicial.
