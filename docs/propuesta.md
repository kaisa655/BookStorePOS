# Propuesta del proyecto: BookStore POS

## 1. Descripción y objetivo
BookStore POS es un sistema de punto de venta para una librería. Su objetivo es facilitar el registro y consulta de libros, el control de existencias y el registro de ventas, manteniendo la información en una base de datos.

## 2. Alcance
El sistema permitirá:
- Registrar libros con ISBN, título, autor, precio y existencias.
- Consultar el inventario y buscar por título o ISBN.
- Actualizar y eliminar registros de libros.
- Registrar ventas de uno o varios libros.
- Calcular el total de la venta y descontar las existencias.
- Consultar el historial de ventas.

Fuera del alcance inicial: pagos bancarios reales, facturación fiscal, venta en línea y administración de sucursales.

## 3. Requerimientos funcionales
| ID | Requerimiento |
|---|---|
| RF-01 | El sistema permitirá registrar libros con ISBN, título, autor, precio y stock. |
| RF-02 | El sistema mostrará el inventario de libros registrados. |
| RF-03 | El sistema permitirá buscar libros por título o ISBN. |
| RF-04 | El sistema permitirá actualizar la información de un libro. |
| RF-05 | El sistema permitirá eliminar un libro. |
| RF-06 | El sistema permitirá registrar una venta con uno o varios libros. |
| RF-07 | El sistema calculará el subtotal de cada artículo y el total de la venta. |
| RF-08 | El sistema impedirá vender cantidades superiores a las existencias disponibles. |
| RF-09 | Al confirmar una venta, el sistema guardará la venta y sus detalles en la base de datos. |
| RF-10 | El sistema actualizará las existencias después de una venta confirmada. |
| RF-11 | El sistema mostrará el historial de ventas. |

## 4. Requerimientos no funcionales
| ID | Requerimiento |
|---|---|
| RNF-01 | El sistema estará desarrollado en Java 17 o superior. |
| RNF-02 | La información se almacenará en SQLite y se accederá mediante JDBC. |
| RNF-03 | El código se organizará por capas: modelo, acceso a datos, servicios e interfaz. |
| RNF-04 | Se utilizarán nombres descriptivos y convenciones Java: PascalCase para clases y camelCase para métodos y variables. |
| RNF-05 | Se utilizarán consultas preparadas para reducir riesgos de inyección SQL. |
| RNF-06 | El sistema validará datos para evitar precios y existencias negativos. |
| RNF-07 | Las operaciones de persistencia cerrarán sus recursos mediante try-with-resources. |
| RNF-08 | Las funciones principales tendrán pruebas unitarias automatizadas. |
| RNF-09 | El proyecto utilizará Maven y Git para facilitar construcción y control de versiones. |

## 5. Actores
- **Empleado/Cajero:** registra libros, consulta inventario y realiza ventas.
- **Administrador:** administra el catálogo y consulta ventas. En esta primera versión ambos perfiles utilizan el mismo menú; la separación de permisos queda como mejora futura.

## 6. Diagrama de casos de uso
```mermaid
flowchart LR
    E[Empleado / Cajero]
    A[Administrador]
    S((Consultar inventario))
    B((Buscar libros))
    V((Registrar venta))
    H((Consultar historial))
    R((Registrar libro))
    U((Actualizar libro))
    D((Eliminar libro))
    E --> S
    E --> B
    E --> V
    E --> H
    A --> S
    A --> B
    A --> R
    A --> U
    A --> D
    A --> H
```

## 7. Base de datos
- `books`: catálogo de libros.
- `sales`: encabezado de cada venta.
- `sale_details`: libros, cantidades, precios y subtotales de cada venta.

Relaciones: una venta tiene varios detalles; cada detalle corresponde a un libro.

## 8. Tecnologías
Java 17, Maven, SQLite, JDBC, JUnit 5 y Git/GitHub.

## 9. Roles y responsabilidades
Completar con los nombres reales del equipo:
| Integrante | Rol sugerido | Responsabilidades |
|---|---|---|
| Integrante 1: [Nombre] | Coordinación y análisis | Requerimientos, seguimiento y documento integrador. |
| Integrante 2: [Nombre] | Desarrollo de catálogo | Clases de libros y operaciones CRUD. |
| Integrante 3: [Nombre] | Desarrollo de ventas | Cálculos, validaciones y registro de ventas. |
| Integrante 4: [Nombre] | Base de datos y pruebas | Esquema SQLite, JDBC, pruebas y revisión de integración. |

Si el equipo tiene menos o más integrantes, ajustar la distribución. Todos deben conocer el sistema y participar en el video.

## 10. Cronograma propuesto
Las fechas deben ajustarse al calendario real del curso.
| Fase | Actividad | Fecha |
|---|---|---|
| 1 | Análisis de requerimientos y casos de uso | Semana 1 |
| 2 | Diseño de base de datos y arquitectura | Semana 1 |
| 3 | Desarrollo del catálogo e inventario | Semana 2 |
| 4 | Desarrollo del módulo de ventas | Semana 3 |
| 5 | Integración y conexión con SQLite | Semana 3 |
| 6 | Pruebas unitarias y corrección de errores | Semana 4 |
| 7 | Pruebas de aceptación y documentación | Semana 4 |
| 8 | Preparación de demostración y entrega | Semana 5 |

## 11. Criterios de aceptación iniciales
El proyecto se considerará funcional cuando permita registrar y consultar libros, realizar una venta válida, actualizar las existencias, rechazar ventas sin stock suficiente y conservar las operaciones al reiniciar la aplicación.
