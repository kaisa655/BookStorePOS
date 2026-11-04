# Documento integrador — BookStore POS

> Completar los datos entre corchetes, agregar evidencias (capturas, resultados de pruebas y URL real del repositorio) y marcar únicamente las prácticas comprobadas.

## Portada
- Universidad: [Nombre]
- Asignatura: Construcción de Software
- Proyecto: BookStore POS
- Integrantes: [Nombres]
- Docente: [Nombre]
- Fecha: [Fecha]

## 1. Introducción
BookStore POS es un sistema de punto de venta desarrollado en Java para apoyar las operaciones básicas de una librería. Permite administrar un catálogo de libros, controlar existencias, registrar ventas y consultar operaciones almacenadas en una base de datos SQLite.

## 2. Objetivo
Desarrollar una aplicación de punto de venta organizada y mantenible que permita gestionar libros e inventario, registrar ventas y conservar la información mediante una base de datos.

## 3. Descripción de la arquitectura y repositorio
El sistema se divide en capas:
- `model`: representa las entidades del sistema.
- `dao`: contiene las consultas SQL y operaciones de persistencia.
- `service`: aplica validaciones y reglas del negocio.
- `database`: administra la conexión y creación del esquema SQLite.
- `ui`: contiene el menú de interacción por consola.
- `src/test`: contiene pruebas automatizadas.
- `docs`: contiene la propuesta, este documento y los casos de prueba.

**URL del repositorio GitHub:** [Agregar URL después de publicarlo]

## 4. Checklist de prácticas de construcción de software

### 4.1 Lista de prácticas abordadas en Tema 1.3
| Núm. | Actividad | Descripción |
|---|---|---|
| 1 | Verificación de prerrequisitos | Asegurar que diseño y requisitos estén claros antes de codificar. |
| 2 | Codificación | Uso de lenguaje de programación, estándares de nombres y comentarios. |
| 3 | Refactorización | Mejorar constantemente la estructura del código. |
| 4 | Pruebas unitarias | Crear scripts para validar unidades de lógica. |
| 5 | Integración | Unir módulos y comprobar que funcionen en conjunto. |

### 4.2 Checklist de aplicación en el proyecto
Marcar Sí solo cuando se haya realizado y exista evidencia.

| Práctica aplicada | Sí | No | Evidencia / observaciones |
|---|:---:|:---:|---|
| Se revisaron y documentaron los requerimientos antes de codificar. | ☐ | ☐ | Documento de requerimientos |
| Se definió la estructura de clases y paquetes. | ☐ | ☐ | Árbol del repositorio |
| Se aplicaron convenciones de nombres de Java. | ☐ | ☐ | Código fuente |
| Se agregaron comentarios y documentación interna. | ☐ | ☐ | Clases y métodos |
| Se mejoró la estructura del código mediante refactorización. | ☐ | ☐ | Commits antes/después |
| Se evitaron duplicaciones innecesarias. | ☐ | ☐ | Revisión de código |
| Se diseñaron pruebas unitarias para lógica principal. | ☐ | ☐ | `SaleServiceTest.java` |
| Se automatizaron las pruebas con JUnit 5. | ☐ | ☐ | Resultado `mvn test` |
| Se integraron catálogo, inventario y ventas. | ☐ | ☐ | Demostración integrada |
| Se conectó Java con SQLite mediante JDBC. | ☐ | ☐ | `Database.java` y DAO |
| Se verificó el funcionamiento de la aplicación completa. | ☐ | ☐ | Casos de aceptación |

### 4.3 Comentario sobre las prácticas
Durante la construcción de BookStore POS se consideró la verificación de requisitos, la codificación con convenciones de Java, la mejora de la estructura mediante refactorización, la automatización de pruebas unitarias y la integración de los módulos con la base de datos. La tabla anterior deberá actualizarse con los resultados y evidencias reales del equipo.

## 5. Pruebas unitarias

Se utiliza JUnit 5 para probar el método `SaleService.calculateTotal`, que calcula el importe de una venta y valida los datos de entrada.

| ID | Caso | Entrada | Resultado esperado |
|---|---|---|---|
| PU-01 | Calcular venta de varios libros | 2 × $100.00 y 1 × $59.90 | $259.90 |
| PU-02 | Rechazar venta vacía | Lista sin artículos | Excepción `IllegalArgumentException` |
| PU-03 | Rechazar cantidad cero | Cantidad 0 | Excepción `IllegalArgumentException` |
| PU-04 | Rechazar precio negativo | Precio -$10.00 | Excepción `IllegalArgumentException` |

**Ejecución:** `mvn test`

Agregar captura del resultado de Maven y conservar el reporte de pruebas.

## 6. Código fuente y control de versiones
- Lenguaje: Java 17.
- Gestor de dependencias: Maven.
- Base de datos: SQLite.
- Acceso a datos: JDBC.
- Pruebas: JUnit 5.
- Repositorio: [URL real de GitHub].

### Descripción de archivos principales
| Archivo | Responsabilidad |
|---|---|
| `Main.java` | Inicializa la aplicación y conecta los componentes. |
| `Database.java` | Crea la conexión y las tablas de SQLite. |
| `Book.java` | Modelo de libro. |
| `BookDao.java` | Operaciones CRUD y búsqueda de libros. |
| `SaleDao.java` | Guarda ventas y detalles. |
| `BookService.java` | Valida operaciones del catálogo. |
| `SaleService.java` | Calcula ventas y valida existencias. |
| `ConsoleMenu.java` | Menú de interacción. |
| `SaleServiceTest.java` | Pruebas unitarias del cálculo de ventas. |

## 7. Pruebas de aceptación: requerimientos vs funcionalidad
| ID | Requerimiento | Prueba de aceptación | Resultado esperado | Estado |
|---|---|---|---|---|
| PA-01 | RF-01 Registrar libro | Capturar ISBN, título, autor, precio y stock válidos. | El libro queda guardado y aparece en inventario. | Pendiente de ejecución |
| PA-02 | RF-02 Consultar inventario | Seleccionar mostrar inventario. | Se muestran los libros registrados. | Pendiente de ejecución |
| PA-03 | RF-03 Buscar libro | Buscar por título o ISBN existente. | Se muestran coincidencias. | Pendiente de ejecución |
| PA-04 | RF-04 Actualizar libro | Cambiar precio o existencias de un ID válido. | Los datos quedan actualizados. | Pendiente de ejecución |
| PA-05 | RF-05 Eliminar libro | Eliminar un ID existente que no tenga detalles de venta asociados. | El registro se elimina. | Pendiente de ejecución |
| PA-06 | RF-06 y RF-07 Registrar venta | Agregar uno o más libros y confirmar. | Se registra el folio y el total correcto. | Pendiente de ejecución |
| PA-07 | RF-08 Validar existencias | Intentar vender más unidades que el stock. | La venta se rechaza. | Pendiente de ejecución |
| PA-08 | RF-09 y RF-10 Persistencia e inventario | Confirmar venta y consultar el inventario. | Venta guardada y stock descontado. | Pendiente de ejecución |
| PA-09 | RF-11 Historial | Abrir historial de ventas. | Se muestran folio, fecha y total. | Pendiente de ejecución |

## 8. Conclusiones
El desarrollo de BookStore POS permite aplicar conceptos de construcción de software mediante una solución organizada en Java. La separación por capas facilita el mantenimiento, JDBC permite la comunicación con la base de datos y JUnit 5 ayuda a verificar la lógica principal. La integración de catálogo, inventario y ventas permite cubrir las operaciones esenciales de una librería.

## 9. Evidencias pendientes de incorporar
- Capturas del programa en ejecución.
- Captura de la base de datos con registros.
- Resultado de las pruebas unitarias.
- URL del repositorio GitHub.
- Evidencias de commits y trabajo colaborativo.
- URL del video explicativo, si se publica.
