# Ejercicio 2.E2.05 – Sistema centralizado de reservas con acceso concurrente

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema de reservas para una sala con capacidad limitada a 10 lugares.

Diferentes puestos de atención pueden recibir solicitudes de reserva al mismo tiempo. El problema que se busca resolver es evitar que se asignen más lugares de los disponibles o que un mismo socio tenga varias reservas activas.

Para solucionar esta situación, se utiliza el patrón de diseño **Singleton**, junto con mecanismos de sincronización que permiten administrar correctamente las solicitudes concurrentes.

## 2. Objetivo

El objetivo principal es implementar un gestor centralizado de reservas que permita:

- Administrar una capacidad máxima de 10 lugares.
- Recibir solicitudes de diferentes puestos de atención.
- Evitar que se supere la capacidad de la sala.
- Impedir que un socio tenga más de una reserva activa.
- Permitir cancelar reservas.
- Calcular la cantidad de lugares disponibles.
- Garantizar que todos los puestos utilicen el mismo gestor.
- Evitar problemas cuando varias solicitudes llegan simultáneamente.

## 3. Patrón de diseño utilizado: Singleton

Se utiliza el patrón **Singleton** para asegurar que la clase `GestorReservas` tenga una única instancia compartida por todos los puestos de atención.

La clase cuenta con:

- Un atributo privado y estático llamado `instancia`, que almacena el único objeto creado.
- Un constructor privado, que impide crear instancias desde otras clases.
- Un método público y estático llamado `obtenerInstancia()`, que crea el gestor si todavía no existe y devuelve siempre el mismo objeto.

El método `obtenerInstancia()` utiliza la palabra clave `synchronized` para evitar que dos hilos creen instancias diferentes al mismo tiempo.

De esta manera, todas las solicitudes se administran desde un único lugar.

## 4. Estructura del proyecto

El proyecto está compuesto por las siguientes clases:

- **GestorReservas.java:** administra las reservas activas. Controla la capacidad de la sala, registra y cancela reservas, calcula los lugares disponibles y devuelve la lista de socios con reservas activas.

- **PuestoAtencion.java:** representa un puesto de atención. Hereda de la clase `Thread`, por lo que cada puesto puede ejecutar una solicitud de reserva en un hilo independiente.

- **Ejercicio_15.java:** contiene el método principal `main()`, desde donde se crean los puestos de atención y se realizan las pruebas de funcionamiento del sistema.

## 5. Funcionamiento del sistema

La sala tiene una capacidad máxima de 10 lugares, definida mediante la constante `CAPACIDAD`.

Al iniciar el programa, se crean 35 puestos de atención, cada uno asociado a un socio diferente.

Los puestos comienzan a ejecutar sus solicitudes mediante el método `start()`. Cada hilo obtiene la instancia compartida de `GestorReservas` y solicita una reserva.

El gestor verifica las condiciones antes de aceptar cada solicitud:

- Que el nombre del socio sea válido.
- Que el socio no tenga una reserva activa.
- Que todavía existan lugares disponibles.

Si se cumplen todas las condiciones, la reserva se registra. De lo contrario, se devuelve el motivo del rechazo.

Para esperar a que todos los puestos terminen sus operaciones, el programa utiliza `join()`.

## 6. Sincronización y validaciones

El sistema utiliza `synchronized` para proteger las operaciones que pueden ser ejecutadas simultáneamente por diferentes hilos.

En particular:

- `obtenerInstancia()` evita la creación simultánea de más de un gestor.
- `reservar()` realiza la validación y el registro de la reserva como una única operación, evitando que dos hilos ocupen el mismo último lugar.
- `cancelar()` protege la eliminación de reservas.
- Los métodos que consultan la cantidad de reservas, los lugares disponibles y la lista de reservas también están sincronizados.

El sistema contempla los siguientes resultados al intentar reservar:

- **ACEPTADA:** la reserva fue registrada correctamente.
- **DUPLICADA:** el socio ya tiene una reserva activa.
- **SIN_LUGARES:** se alcanzó la capacidad máxima de la sala.
- **SOCIO_INVALIDO:** el nombre del socio es nulo o está vacío.

Además, las reservas se almacenan en un `HashSet`, que evita que un mismo socio aparezca más de una vez.

El método `getReservasActivas()` devuelve una copia ordenada de la lista, protegida contra modificaciones externas.

## 7. Pruebas realizadas

Desde la clase `Ejercicio_15` se realizan las siguientes pruebas:

1. **Solicitudes simultáneas:** se crean 35 puestos de atención y se ejecutan sus solicitudes al mismo tiempo. Se comprueba que solamente se acepten 10 reservas y que las restantes sean rechazadas por falta de lugares.

2. **Verificación de capacidad:** se comprueba que la cantidad de reservas activas nunca supere los 10 lugares y que los lugares disponibles no sean negativos.

3. **Verificación del Singleton:** se comprueba que los 35 puestos y el programa principal utilicen la misma instancia de `GestorReservas`.

4. **Reserva duplicada:** se intenta registrar una segunda reserva para un socio que ya tiene una activa. La operación es rechazada.

5. **Sala completa:** se intenta realizar una nueva reserva cuando no quedan lugares disponibles. El sistema la rechaza.

6. **Cancelaciones:** se cancela una reserva existente y se comprueba que el lugar vuelve a estar disponible. Luego se utiliza ese lugar para registrar una nueva reserva.

7. **Cancelación inexistente:** se intenta cancelar una reserva que no existe y se comprueba que la cantidad de lugares disponibles no cambia.

8. **Consulta de reservas:** se muestra la cantidad de reservas activas y la lista de socios que todavía tienen un lugar reservado.

## 8. Resultado esperado

Al ejecutar el programa, los 35 puestos realizan solicitudes de reserva de manera concurrente.

Como la sala tiene una capacidad máxima de 10 lugares, solamente se aceptan 10 reservas y las demás son rechazadas por falta de disponibilidad.

También se comprueba que no se pueden registrar reservas duplicadas, que las cancelaciones liberan lugares y que todos los puestos trabajan con el mismo gestor.

El resultado demuestra que la sincronización permite controlar correctamente el acceso concurrente y mantener la capacidad de la sala.

## 9. Conclusión

La implementación del patrón Singleton permite centralizar la administración de las reservas, mientras que el uso de `synchronized` evita inconsistencias cuando diferentes hilos intentan realizar operaciones al mismo tiempo.

De esta manera, el sistema garantiza que no se supere la capacidad máxima de la sala, evita reservas duplicadas y permite administrar las cancelaciones correctamente.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.05](Compilado.2.E2.05.png)