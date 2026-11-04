# Casos de prueba — BookStore POS

## Pruebas unitarias automatizadas
Se encuentran en `src/test/java/com/bookstore/service/SaleServiceTest.java`.

| ID | Método | Escenario | Resultado esperado |
|---|---|---|---|
| PU-01 | `calculateTotal` | Dos libros: 2 × 100 y 1 × 59.90 | Total 259.90 |
| PU-02 | `calculateTotal` | Lista vacía | Excepción |
| PU-03 | `calculateTotal` | Cantidad igual a cero | Excepción |
| PU-04 | `calculateTotal` | Precio negativo | Excepción |

## Pruebas manuales de aceptación
1. Registrar un libro con ISBN único y datos válidos.
2. Intentar registrar un libro con ISBN duplicado; la base de datos debe rechazarlo.
3. Consultar el inventario y buscar un libro por título.
4. Actualizar precio y existencias.
5. Registrar una venta de una o varias unidades.
6. Intentar vender más unidades de las disponibles; la operación debe rechazarse.
7. Consultar el historial y verificar el total.
8. Cerrar y volver a abrir el programa; los datos deben permanecer guardados.

Registrar para cada prueba: fecha, persona que ejecutó, datos usados, resultado obtenido, estado (aprobada/reprobada) y captura de evidencia.
