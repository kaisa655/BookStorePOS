# BookStore POS

Sistema de punto de venta para una librería, desarrollado en Java 17 con Maven, JDBC y SQLite.

## Requisitos
- JDK 17 o superior
- Apache Maven 3.8 o superior
- IDE opcional: IntelliJ IDEA, Eclipse o Visual Studio Code con Extension Pack for Java

## Ejecutar
Desde la carpeta raíz del proyecto:

```bash
mvn clean test
mvn compile exec:java
```

La base de datos `bookstore.db` se crea automáticamente en la carpeta `database/` al iniciar el programa.

## Funciones
- Registrar libros.
- Listar y buscar libros por título o ISBN.
- Actualizar datos y existencias.
- Eliminar libros.
- Registrar ventas de varios libros.
- Descontar existencias al confirmar una venta.
- Consultar historial de ventas.

## Organización
- `model`: entidades del dominio.
- `dao`: acceso a datos mediante JDBC.
- `service`: reglas de negocio y validaciones.
- `database`: conexión y creación de tablas.
- `ui`: menú de consola.
- `src/test`: pruebas unitarias con JUnit 5.
- `docs`: propuesta y documento integrador.

## Nota académica
Los roles y fechas del cronograma en `docs/documento_integrador.md` deben ajustarse a los nombres reales del equipo y al calendario indicado por el profesor. El checklist debe marcarse únicamente cuando exista evidencia de que la práctica se aplicó.
