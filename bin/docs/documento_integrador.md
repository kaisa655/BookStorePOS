# Documento integrador — BookStore POS

> Completar los datos entre corchetes. Agregar evidencias auténticas de ejecución, pruebas, repositorio y aceptación. Marcar las prácticas únicamente cuando exista evidencia.

## Portada
- Universidad: [Nombre]
- Asignatura: Construcción de Software
- Proyecto: BookStore POS
- Integrantes: [Nombres]
- Docente: [Nombre]
- Fecha: [Fecha]

## 1. Introducción
BookStore POS es una aplicación web de punto de venta para una librería. Permite administrar el catálogo de libros, consultar existencias, registrar ventas y revisar el historial de operaciones. La aplicación está desarrollada en Java 17 con Spring Boot, Thymeleaf, JDBC y SQLite.

## 2. Objetivo
Construir una aplicación organizada y mantenible que apoye las operaciones básicas de una librería, aplicando prácticas de construcción de software, pruebas automatizadas y control de versiones.

## 3. Arquitectura y estructura del repositorio
La aplicación utiliza una separación por responsabilidades:

| Carpeta / archivo | Responsabilidad |
|---|---|
| `model` | Entidades y datos del dominio, como `Book` y `SaleItem`. |
| `dao` | Acceso a SQLite mediante JDBC y consultas preparadas. |
| `service` | Reglas de negocio y validaciones del catálogo y las ventas. |
| `database` | Creación del esquema y apertura de conexiones SQLite. |
| `web` | Controladores que reciben solicitudes HTTP y preparan las vistas. |
| `config` | Configuración de contraseñas, rutas protegidas e interceptor de sesión. |
| `resources/templates` | Vistas HTML procesadas con Thymeleaf. |
| `resources/static` | Recursos estáticos, como hojas de estilo. |
| `src/test` | Pruebas unitarias automatizadas con JUnit 5 y Mockito. |
| `docs` | Propuesta, casos de prueba y documentación de la entrega. |

**URL del repositorio GitHub:** [Agregar URL real del repositorio]

## 4. Checklist de prácticas de construcción de software

### 4.1 Prácticas consideradas
La actividad solicita listar las prácticas de construcción abordadas en los temas 1 y 3 de la asignatura. La siguiente lista funciona como base de organización y debe cotejarse con los apuntes y materiales oficiales del curso para asegurar que incluya todas las prácticas vistas:

- Verificación de requisitos y prerrequisitos antes de implementar.
- Codificación con convenciones consistentes de nombres y formato.
- Separación de responsabilidades y organización por capas.
- Documentación interna mediante comentarios útiles y nombres descriptivos.
- Refactorización para mejorar legibilidad y reducir acoplamiento.
- Pruebas unitarias automatizadas.
- Integración de módulos y verificación de su funcionamiento conjunto.
- Control de versiones y registro de cambios.

### 4.2 Checklist de aplicación

| Práctica | Sí | No | Evidencia / observaciones |
|---|:---:|:---:|---|
| Se documentaron los requisitos antes de implementar. | ☐ | ☐ | `docs/propuesta.md` |
| Se definieron paquetes por responsabilidad. | ☐ | ☐ | Estructura de `src/main/java` |
| Se aplicaron convenciones de nombres de Java. | ☐ | ☐ | Código fuente |
| Se incorporó documentación interna en clases y métodos relevantes. | ☐ | ☐ | Clases de modelo, servicios y DAO |
| Se aplicó inyección de dependencias de Spring en los controladores. | ☐ | ☐ | Constructores de los controladores |
| Se separaron las reglas de negocio del acceso a datos. | ☐ | ☐ | `service` y `dao` |
| Se refactorizaron validaciones y cálculos de venta. | ☐ | ☐ | `SaleService.java` |
| Se eliminaron componentes de consola que no pertenecen a la aplicación web. | ☐ | ☐ | Eliminación de `Main.java` y `ui/ConsoleMenu.java` |
| Se diseñaron pruebas unitarias del módulo de ventas. | ☐ | ☐ | `SaleServiceTest.java` |
| Se diseñaron pruebas unitarias del módulo de catálogo. | ☐ | ☐ | `BookServiceTest.java` |
| Se automatizaron pruebas con JUnit 5 y Mockito. | ☐ | ☐ | `pom.xml` y resultado `mvn test` |
| Se integró la aplicación con SQLite mediante JDBC. | ☐ | ☐ | `Database.java` y DAO |
| Se verificó el funcionamiento integral del sistema. | ☐ | ☐ | Evidencia de ejecución y aceptación |
| Se registraron cambios en Git. | ☐ | ☐ | Historial de commits del repositorio |

### 4.3 Comentario sobre las prácticas
La refactorización incorporó inyección de dependencias de Spring para evitar que los controladores construyan manualmente sus DAO y servicios. También se reforzaron las validaciones del módulo de ventas, se utilizó `BigDecimal` para realizar el cálculo y redondeo del total monetario, y se ampliaron las pruebas automatizadas. Se retiró el menú de consola y su clase de inicio independiente porque la versión entregada es una aplicación web cuyo punto de entrada es `BookStoreApplication`.

## 5. Casos de pruebas unitarias diseñados y automatizados
Se utilizan JUnit 5 y Mockito para probar la lógica de los servicios sin depender de una base SQLite real.

### 5.1 Módulo principal de ventas
`SaleServiceTest` verifica cálculo de totales, redondeo, validación de conceptos, existencia del libro, disponibilidad de stock y registro de una venta válida.

### 5.2 Módulo de catálogo
`BookServiceTest` verifica el rechazo de libros nulos, campos obligatorios vacíos, precios negativos, existencias negativas e identificadores inválidos.

La matriz completa se encuentra en `docs/casos_de_prueba.md`.

**Comando de ejecución:**

```bash
mvn clean test
```

Agregar una captura real del resultado de Maven y conservar el reporte generado en `target/surefire-reports`.

## 6. Código construido y control de versiones
- Lenguaje: Java 17.
- Framework web: Spring Boot.
- Motor de vistas: Thymeleaf.
- Gestor de dependencias y construcción: Maven.
- Base de datos: SQLite.
- Acceso a datos: JDBC con `PreparedStatement`.
- Pruebas: JUnit 5 y Mockito.
- Repositorio GitHub: [URL real].

### Archivos principales

| Archivo | Responsabilidad |
|---|---|
| `BookStoreApplication.java` | Inicia Spring Boot, prepara la base y datos iniciales de demostración. |
| `Database.java` | Abre conexiones y crea las tablas SQLite. |
| `Book.java` | Representa un libro. |
| `SaleItem.java` | Representa un concepto de venta. |
| `BookDao.java` | Consulta y modifica el catálogo. |
| `SaleDao.java` | Registra ventas, detalles y actualización de existencias en una transacción. |
| `UserDao.java` | Consulta usuarios para autenticación. |
| `BookService.java` | Aplica reglas del catálogo. |
| `SaleService.java` | Valida ventas, calcula totales y comprueba existencias. |
| `AuthController.java` | Gestiona inicio y cierre de sesión. |
| `BookController.java` | Atiende las operaciones web del catálogo. |
| `SaleController.java` | Atiende el registro y consulta de ventas. |
| `DashboardController.java` | Prepara los indicadores del panel. |
| `LoginInterceptor.java` | Protege las rutas privadas para usuarios autenticados. |

## 7. Pruebas de aceptación: requerimientos vs. funcionalidad
Ejecutar cada caso en la aplicación y cambiar el estado a Aprobado o No aprobado según el resultado observado.

| ID | Requerimiento | Prueba de aceptación | Resultado esperado | Estado |
|---|---|---|---|---|
| PA-01 | Inicio de sesión | Ingresar credenciales válidas. | Se abre el panel principal. | Pendiente |
| PA-02 | Protección de rutas | Cerrar sesión e intentar abrir `/dashboard`. | Se redirige a `/login`. | Pendiente |
| PA-03 | Registrar libro | Capturar ISBN, título, autor, precio y stock válidos. | El libro aparece en el inventario. | Pendiente |
| PA-04 | Validar libro | Intentar guardar precio o stock negativo. | Se rechaza el registro y se informa el error. | Pendiente |
| PA-05 | Consultar inventario | Abrir el listado de libros. | Se muestran los libros almacenados. | Pendiente |
| PA-06 | Buscar libro | Buscar por título o ISBN. | Se muestran coincidencias. | Pendiente |
| PA-07 | Actualizar libro | Modificar datos de un libro existente. | Los cambios quedan guardados. | Pendiente |
| PA-08 | Eliminar libro | Eliminar un libro sin ventas asociadas. | El registro se elimina. | Pendiente |
| PA-09 | Registrar venta | Vender una cantidad disponible. | Se genera un folio y se registra el importe. | Pendiente |
| PA-09A | Venta con varios libros | Agregar dos libros distintos y confirmar una sola operación. | Se registra una venta con los dos detalles y se actualizan ambas existencias. | Pendiente |
| PA-10 | Validar existencias | Intentar vender más unidades que las disponibles. | La venta se rechaza. | Pendiente |
| PA-10A | Validar cantidad acumulada | Repetir un mismo libro en dos renglones cuya suma supera el stock. | La venta se rechaza y no se registra parcialmente. | Pendiente |
| PA-11 | Actualizar inventario | Consultar stock después de una venta. | El stock disminuye según la cantidad vendida. | Pendiente |
| PA-12 | Historial de ventas | Abrir el historial. | Se muestran las ventas registradas. | Pendiente |
| PA-13 | Cerrar sesión | Utilizar la opción de salir. | La sesión se invalida y vuelve al login. | Pendiente |

## 8. Conclusiones
BookStore POS integra catálogo, inventario, ventas y autenticación en una aplicación web organizada por responsabilidades. La refactorización de los controladores mediante inyección de dependencias mejora la mantenibilidad y facilita las pruebas. Las pruebas unitarias permiten comprobar reglas importantes antes de integrar los cambios, mientras que las pruebas de aceptación relacionan los requisitos con el comportamiento observable del sistema.

## 9. Evidencias que debe agregar el equipo
- Capturas de la aplicación en funcionamiento.
- Captura de las pruebas unitarias ejecutadas correctamente.
- Evidencias de los casos de aceptación.
- URL real del repositorio y evidencia del historial de commits.
- URL del video explicativo, si se publica.

## 10. Datos de entrega
- Sitio publicado: [Agregar URL pública real, si existe].
- Repositorio GitHub: [Agregar URL real].
- Video: [Agregar URL y verificar permisos de visualización].
