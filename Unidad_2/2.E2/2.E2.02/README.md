# Ejercicio 2.E2.02 – Registro centralizado de actividades de una biblioteca

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita registrar y consultar las actividades realizadas por los distintos sectores de una biblioteca.

Los sectores de Préstamos, Devoluciones y Atención a socios necesitan guardar sus operaciones en un único historial, para poder consultar posteriormente qué actividades se realizaron, en qué sector y en qué momento.

Para resolver esta necesidad, se utiliza el patrón de diseño **Singleton**, que garantiza que exista una única instancia de la clase encargada de administrar el registro de actividades.

## 2. Objetivo

El objetivo principal es implementar un registro centralizado que permita:

- Registrar actividades de diferentes sectores.
- Guardar automáticamente la fecha y hora de cada actividad.
- Consultar el historial completo de operaciones.
- Filtrar las actividades según el sector que las realizó.
- Proteger la información almacenada para evitar modificaciones externas.
- Garantizar que todos los sectores utilicen el mismo registro.

## 3. Patrón de diseño utilizado: Singleton

Se utiliza el patrón **Singleton** para asegurar que la clase `RegistroActividades` tenga una única instancia compartida por todos los sectores de la biblioteca.

La clase cuenta con:

- Un atributo privado y estático llamado `instancia`, que almacena el único objeto creado.
- Un constructor privado, que impide crear instancias desde otras clases.
- Un método público y estático llamado `obtenerInstancia()`, que crea el objeto si todavía no existe y devuelve siempre la misma instancia.

De esta manera, los distintos sectores pueden registrar sus actividades sin crear historiales independientes.

## 4. Estructura del proyecto

El proyecto está compuesto por las siguientes clases:

- **Actividad.java:** representa una actividad registrada. Almacena la fecha, la hora, el sector y la descripción de la operación. También permite mostrar esos datos en un formato legible.

- **RegistroActividades.java:** contiene la instancia única y administra el historial. Permite registrar actividades, consultar el historial completo, filtrar por sector y obtener la cantidad total de eventos.

- **SectorPrestamos.java:** representa el sector de préstamos. Registra las operaciones relacionadas con el préstamo de libros a los socios.

- **SectorDevoluciones.java:** representa el sector de devoluciones. Registra las operaciones relacionadas con la devolución de libros.

- **SectorAtencionSocios.java:** representa el sector de atención a socios. Registra inscripciones y consultas del catálogo.

- **Ejercicio_12.java:** contiene el método principal `main()`, desde donde se ejecutan las pruebas del sistema y se verifican sus funcionalidades.

## 5. Funcionamiento del sistema

Cuando se crea un objeto de cualquiera de los tres sectores, su constructor solicita la instancia de `RegistroActividades` mediante el método `obtenerInstancia()`.

Luego, cada sector utiliza el método `registrar()` para guardar sus operaciones.

Cada actividad almacena automáticamente la fecha y hora actuales mediante `LocalDateTime.now()`, junto con el nombre del sector y una descripción.

El registro permite consultar todas las actividades en el orden en que fueron incorporadas y también filtrarlas por sector.

## 6. Validaciones y protección de datos

El sistema incorpora diferentes mecanismos para mantener la integridad de la información:

- No permite registrar actividades si el nombre del sector está vacío o es nulo.
- No permite registrar actividades si la descripción está vacía o es nula.
- El historial interno se mantiene privado.
- El método `obtenerHistorial()` devuelve una copia del historial que no puede modificarse desde afuera.
- El método `filtrarPorSector()` también devuelve una lista que no permite modificaciones externas.

Estas medidas evitan que otros componentes puedan alterar directamente los registros almacenados.

## 7. Pruebas realizadas

Desde la clase `Ejercicio_12` se realizan las siguientes pruebas:

1. **Registro de actividades:** los tres sectores registran diferentes operaciones, como préstamos, devoluciones, inscripciones y consultas del catálogo.

2. **Consulta del historial completo:** se muestran todas las actividades registradas, respetando el orden de incorporación.

3. **Filtrado por sector:** se consultan por separado las actividades de Préstamos, Devoluciones, Atención a socios y Administración.

4. **Cantidad de eventos:** se muestra el total de actividades registradas.

5. **Protección del historial:** se intenta eliminar una actividad y vaciar la lista obtenida mediante `obtenerHistorial()`. Ambas operaciones son rechazadas. También se comprueba que los registros inválidos no modifican la cantidad de eventos.

6. **Verificación del Singleton:** se comparan dos referencias obtenidas mediante `obtenerInstancia()` y las referencias utilizadas por los tres sectores. Se comprueba que todas apuntan al mismo objeto.

## 8. Resultado esperado

Al ejecutar el programa, se observa que los distintos sectores pueden registrar sus operaciones en un único historial compartido.

El sistema muestra las actividades con su fecha, hora, sector y descripción. También permite consultar los registros por sector y conocer la cantidad total de eventos.

Por último, las pruebas demuestran que el historial está protegido contra modificaciones externas y que todos los sectores utilizan la misma instancia de `RegistroActividades`.

## 9. Conclusión

La implementación del patrón Singleton permite centralizar el registro de actividades de una biblioteca, evitando que cada sector mantenga su propio historial.

De esta manera, se obtiene una administración organizada de las operaciones, facilitando su consulta y manteniendo protegida la información registrada.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.02](Compilado.2.E2.02.png)