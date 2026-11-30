# Ejercicio 2.E2.04 – Administración centralizada de préstamos de una biblioteca

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita administrar los préstamos y las devoluciones de ejemplares de una biblioteca desde diferentes mostradores de atención.

El problema que se busca resolver es evitar que un mismo ejemplar sea prestado a dos socios al mismo tiempo. Para ello, todos los mostradores deben consultar y modificar un registro centralizado de préstamos activos.

Se utiliza el patrón de diseño **Singleton**, que garantiza que exista una única instancia encargada de administrar los préstamos de toda la biblioteca.

## 2. Objetivo

El objetivo principal es implementar un administrador centralizado que permita:

- Registrar préstamos de ejemplares.
- Evitar que un ejemplar tenga más de un préstamo activo.
- Registrar devoluciones y liberar los ejemplares.
- Consultar los préstamos activos de cada socio.
- Validar los datos antes de registrar una operación.
- Mantener actualizada la información compartida entre los mostradores.
- Garantizar que todos los mostradores utilicen el mismo administrador.

## 3. Patrón de diseño utilizado: Singleton

Se utiliza el patrón **Singleton** para asegurar que la clase `AdministradorPrestamos` tenga una única instancia compartida por todos los mostradores.

La clase cuenta con:

- Un atributo privado y estático llamado `instancia`, que almacena el único objeto creado.
- Un constructor privado, que impide crear instancias desde otras clases.
- Un método público y estático llamado `obtenerInstancia()`, que crea el administrador si todavía no existe y devuelve siempre el mismo objeto.

De esta manera, todos los mostradores trabajan sobre el mismo registro de préstamos activos. Si un mostrador registra un préstamo, los demás pueden consultar esa información inmediatamente.

## 4. Estructura del proyecto

El proyecto está compuesto por las siguientes clases:

- **AdministradorPrestamos.java:** administra los préstamos activos de la biblioteca. Permite registrar préstamos, registrar devoluciones, consultar los préstamos de un socio y obtener la cantidad de préstamos activos.

- **Mostrador.java:** representa cada mostrador de atención. Permite prestar ejemplares, registrar devoluciones y consultar los préstamos activos de los socios. Cada mostrador utiliza la instancia compartida del administrador.

- **Prestamo.java:** representa un préstamo individual. Almacena el identificador del ejemplar, el nombre del socio y la fecha del préstamo. También permite mostrar la fecha en formato `dd/MM/yyyy`.

- **Ejercicio_14.java:** contiene el método principal `main()`, desde donde se crean los mostradores y se ejecutan las pruebas del sistema.

## 5. Funcionamiento del sistema

Al iniciar el programa, se crean dos mostradores: `Mostrador 1` y `Mostrador 2`.

Cada uno obtiene la instancia de `AdministradorPrestamos` mediante el método `obtenerInstancia()`.

Cuando un mostrador registra un préstamo, el administrador verifica que los datos sean válidos y que el ejemplar no tenga otro préstamo activo.

Para almacenar los préstamos se utiliza un `Map`, implementado mediante `LinkedHashMap`. La clave es el identificador del ejemplar y el valor es el objeto `Prestamo` correspondiente.

Esto permite identificar rápidamente si un ejemplar ya está prestado y evita registrar dos préstamos activos para el mismo identificador.

Cuando se registra una devolución, el préstamo se elimina del registro y el ejemplar vuelve a estar disponible.

## 6. Validaciones y protección de datos

El sistema incorpora diferentes validaciones para mantener la integridad de la información:

- No permite registrar préstamos sin identificador de ejemplar.
- No permite registrar préstamos sin el nombre del socio.
- No permite registrar préstamos sin una fecha.
- No permite prestar un ejemplar que ya tenga un préstamo activo.
- No permite registrar devoluciones de ejemplares que no estén prestados.

Además, los préstamos se representan mediante la clase `Prestamo`, cuyos atributos son privados y finales. Esto evita que sus datos puedan modificarse después de crear el objeto.

El método `consultarPrestamosDe()` devuelve una lista que no permite modificaciones externas, protegiendo la información del administrador.

## 7. Pruebas realizadas

Desde la clase `Ejercicio_14` se realizan las siguientes pruebas:

1. **Primer préstamo:** el Mostrador 1 registra el préstamo del ejemplar `RAY-001` al socio Ana.

2. **Préstamo duplicado:** el Mostrador 2 intenta prestar el mismo ejemplar `RAY-001` a Luis. La operación es rechazada porque ya existe un préstamo activo.

3. **Otros préstamos:** el Mostrador 2 registra el préstamo de `RAY-002` a Luis y de `FIC-001` a Ana. Se comprueba que pueden existir préstamos diferentes para distintos ejemplares.

4. **Consulta por socio:** se muestran los préstamos activos de Ana, Luis y Marta desde los mostradores.

5. **Devolución y nuevo préstamo:** se devuelve el ejemplar `RAY-001` y luego se presta nuevamente a Marta. Esto demuestra que una devolución libera el ejemplar para que pueda volver a prestarse.

6. **Operaciones rechazadas:** se intenta devolver un ejemplar que no tiene un préstamo activo y registrar un préstamo con el nombre del socio vacío. También se intenta devolver dos veces el mismo ejemplar. Se comprueba que las operaciones inválidas no alteran incorrectamente el registro.

7. **Verificación del Singleton:** se comparan las referencias de los administradores utilizados por ambos mostradores para comprobar que apuntan al mismo objeto.

## 8. Resultado esperado

Al ejecutar el programa, se observa que los dos mostradores comparten la información de los préstamos.

Cuando un ejemplar ya está prestado, el segundo mostrador no puede volver a prestarlo. Sin embargo, después de registrar su devolución, el ejemplar queda disponible para un nuevo préstamo.

También se pueden consultar los préstamos activos de cada socio y verificar que las operaciones inválidas son rechazadas.

Finalmente, se comprueba que ambos mostradores utilizan una única instancia de `AdministradorPrestamos`.

## 9. Conclusión

La implementación del patrón Singleton permite centralizar la administración de los préstamos de una biblioteca.

De esta manera, todos los mostradores trabajan con la misma información y se evita que un ejemplar sea prestado a más de un socio al mismo tiempo.

El sistema también permite controlar las devoluciones, consultar los préstamos activos y mantener organizada la información de las operaciones realizadas.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.04](Compilado.2.E2.04.png)