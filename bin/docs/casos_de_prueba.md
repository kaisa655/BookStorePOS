# Casos de pruebas unitarias — BookStore POS

Las pruebas se ejecutan con JUnit 5 y Mockito mediante `mvn test`. Los DAO se simulan para que las pruebas de servicios no dependan de una base SQLite real.

## Módulo de ventas (`SaleServiceTest`)

| ID | Caso | Entrada / condición | Resultado esperado |
|---|---|---|---|
| PU-01 | Calcular una venta | 1 libro de $100.00 | Total $100.00 |
| PU-02 | Calcular varios libros | 2 × $100.00 y 1 × $59.90 | Total $259.90 |
| PU-03 | Redondear importe | 3 × $3.336 | Total $10.01 |
| PU-04 | Rechazar venta vacía | Lista sin conceptos | `IllegalArgumentException` |
| PU-05 | Rechazar venta nula | Lista `null` | `IllegalArgumentException` |
| PU-06 | Rechazar concepto nulo | Un elemento `null` | `IllegalArgumentException` |
| PU-07 | Rechazar identificador inválido | ID igual a cero | `IllegalArgumentException` |
| PU-08 | Rechazar cantidad inválida | Cantidad cero o negativa | `IllegalArgumentException` |
| PU-09 | Rechazar precio inválido | Precio negativo o no finito | `IllegalArgumentException` |
| PU-10 | Libro inexistente | DAO no encuentra el ID | Se rechaza y no se guarda la venta |
| PU-11 | Existencias insuficientes | Solicitar más unidades que el stock | Se rechaza y no se guarda la venta |
| PU-12 | Venta válida | Libro con stock suficiente | Se invoca el DAO y se devuelve el folio |
| PU-13 | Venta con varios libros | Dos libros diferentes en una misma lista | Se calcula el total y se registra una sola venta con ambos detalles |
| PU-14 | Libro repetido en varias filas | La suma de cantidades supera el stock | Se rechaza la venta antes de llamar al DAO |

## Módulo de catálogo (`BookServiceTest`)

| ID | Caso | Entrada / condición | Resultado esperado |
|---|---|---|---|
| PU-15 | Libro nulo | `null` | `IllegalArgumentException` |
| PU-16 | Datos obligatorios | ISBN vacío | `IllegalArgumentException` |
| PU-17 | Precio negativo | Precio -1 | `IllegalArgumentException` |
| PU-18 | Existencias negativas | Stock -1 | `IllegalArgumentException` |
| PU-19 | ID inválido al eliminar | ID igual a cero | `IllegalArgumentException` |

## Ejecución y evidencia

Desde la carpeta que contiene `pom.xml`:

```bash
mvn clean test
```

Guardar una captura de la consola donde Maven indique `BUILD SUCCESS` y el resumen de pruebas ejecutadas. La captura debe corresponder a una ejecución real del equipo.
