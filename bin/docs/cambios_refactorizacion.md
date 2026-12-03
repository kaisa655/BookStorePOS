# Cambios de refactorización para ADA 7

## Objetivo
Alinear el código de BookStore POS con la entrega ADA 7, reforzando mantenibilidad, documentación interna y pruebas automatizadas sin retirar las funciones principales de la aplicación web.

## Cambios realizados

1. **Inyección de dependencias:** `BookDao`, `SaleDao` y `UserDao` se registran como repositorios Spring. `BookService` y `SaleService` se registran como servicios Spring. Los controladores reciben sus dependencias mediante constructores.
2. **Separación de responsabilidades:** los controladores se concentran en solicitudes HTTP y respuestas de vistas; los servicios validan reglas de negocio; los DAO conservan el acceso JDBC.
3. **Validación de ventas:** `SaleService` comprueba que la lista no esté vacía, que sus elementos no sean nulos, que los IDs sean positivos, que las cantidades sean mayores que cero y que los precios sean finitos y no negativos.
4. **Precisión monetaria:** el cálculo del total usa `BigDecimal` y redondeo `HALF_UP` a dos decimales.
5. **Validación del catálogo:** `BookService` rechaza libros nulos, campos obligatorios vacíos, precios inválidos y existencias negativas.
6. **Controladores:** se eliminaron construcciones manuales de DAO/servicios y se reemplazaron capturas genéricas por excepciones esperadas en las operaciones del catálogo y autenticación.
7. **Limpieza del proyecto:** se retiraron `Main.java` y `ui/ConsoleMenu.java`, que correspondían a la interfaz de consola anterior. El punto de entrada de la aplicación web es `BookStoreApplication.java`.
8. **Pruebas unitarias:** se amplió `SaleServiceTest` y se creó `BookServiceTest`. Mockito simula los DAO para aislar las reglas de negocio.
9. **Venta de varios libros:** `SaleController` recibe listas de identificadores y cantidades; el formulario permite agregar o quitar renglones. `SaleService` acumula las cantidades por libro antes de validar el stock, evitando que el mismo libro se venda repetidamente en distintas filas por encima de las existencias.
10. **Pruebas ampliadas:** se agregaron pruebas para una venta con libros diferentes y para el caso en que la suma de renglones repetidos supera el inventario.
11. **Documentación:** se actualizaron README, documento integrador, entrega ADA 7 y casos de prueba para reflejar la venta de varios libros.

## Archivos principales modificados

- `src/main/java/com/bookstore/dao/BookDao.java`
- `src/main/java/com/bookstore/dao/SaleDao.java`
- `src/main/java/com/bookstore/dao/UserDao.java`
- `src/main/java/com/bookstore/service/BookService.java`
- `src/main/java/com/bookstore/service/SaleService.java`
- `src/main/java/com/bookstore/web/AuthController.java`
- `src/main/java/com/bookstore/web/BookController.java`
- `src/main/java/com/bookstore/web/SaleController.java`
- `src/main/java/com/bookstore/web/DashboardController.java`
- `src/test/java/com/bookstore/service/SaleServiceTest.java`
- `src/main/resources/templates/sale-form.html`
- `docs/ada7_entrega.md`
- `docs/casos_de_prueba.md`
- `src/test/java/com/bookstore/service/BookServiceTest.java`

## Verificación pendiente en el equipo

En esta sesión no fue posible ejecutar Maven porque el entorno de trabajo no tiene instalado el comando `mvn`. Antes de entregar, ejecutar desde la carpeta del proyecto:

```bash
mvn clean test
mvn spring-boot:run
```

Comprobar también en el navegador el inicio de sesión, CRUD de libros, registro de ventas, validación de stock, historial y cierre de sesión. Guardar capturas reales de esas comprobaciones para el documento integrador.
