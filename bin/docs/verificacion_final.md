# Verificación local antes de entregar

La versión incluye el código, la documentación y las pruebas automatizadas. La compilación y las pruebas deben ejecutarse en el equipo donde está instalado Maven; no se debe marcar `BUILD SUCCESS` ni cambiar los casos de aceptación a Aprobado sin observar el resultado real.

## Comandos en Windows PowerShell

Ejecutar desde la carpeta del proyecto, donde se encuentra `pom.xml`:

```powershell
C:\apache-maven-3.10.0\bin\mvn.cmd clean test
C:\apache-maven-3.10.0\bin\mvn.cmd spring-boot:run
```

Abrir `http://localhost:8080` en el navegador. Para la demostración inicial:

- Usuario: `admin`
- Contraseña: `Admin123!`

## Comprobación manual mínima

1. Iniciar sesión y comprobar que el panel se muestra.
2. Registrar un libro y verificar que aparece en el catálogo.
3. Editar y buscar el libro.
4. Abrir el punto de venta y agregar dos libros distintos en una misma venta.
5. Confirmar la venta y comprobar en el inventario que ambas existencias disminuyeron.
6. Intentar vender más unidades que las disponibles y comprobar que se rechaza.
7. Repetir el mismo libro en dos renglones con una cantidad acumulada mayor al stock y comprobar que también se rechaza.
8. Consultar el historial de ventas.
9. Cerrar sesión e intentar acceder a `/dashboard`; debe solicitar autenticación.

## Evidencias que debe conservar el equipo

- Captura de la consola con `BUILD SUCCESS` y el resumen de pruebas.
- Capturas de las pruebas de aceptación ejecutadas.
- URL del repositorio actualizado y commits de la versión final.
- URL pública, únicamente si se realizó el despliegue y se verificó desde una ventana privada.
- Enlace del video y comprobación de permisos de visualización.

Los estados del documento integrador permanecen como Pendiente hasta que el equipo ejecute y documente cada prueba. No se inventan capturas, enlaces ni resultados de despliegue.
