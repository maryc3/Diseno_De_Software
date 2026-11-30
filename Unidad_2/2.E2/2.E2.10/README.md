# Ejercicio 2.E2.10 — Sistema centralizado de reservas de turnos médicos

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita administrar las agendas de diferentes profesionales médicos y gestionar las reservas de turnos de los pacientes.

El sistema cuenta con dos puntos de atención: Recepción y Autoservicio. Ambos pueden consultar las agendas, reservar turnos y cancelar reservas.

El objetivo principal es garantizar que cada horario pueda ser reservado por un solo paciente, incluso cuando varias personas intentan reservarlo simultáneamente.

Para resolverlo se utiliza el patrón de diseño **Singleton**, junto con mecanismos de sincronización para controlar el acceso concurrente a la agenda.

## 2. Objetivo

Implementar un administrador centralizado de turnos que permita:

- Cargar las agendas de diferentes profesionales.
- Definir los horarios disponibles para una fecha determinada.
- Consultar los turnos libres y ocupados.
- Reservar turnos para pacientes.
- Evitar que dos pacientes reserven el mismo horario.
- Cancelar reservas y liberar horarios.
- Compartir la misma agenda entre Recepción y Autoservicio.
- Controlar las solicitudes simultáneas mediante hilos.
- Rechazar datos inválidos y horarios inexistentes.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton garantiza que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

En este ejercicio se aplica a la clase `AdministradorTurnos`, para que todos los componentes del sistema trabajen sobre la misma agenda.

Para implementar este patrón se utilizan los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia del administrador.
- **Constructor privado:** impide que otras clases creen objetos directamente utilizando `new`.
- **Método `obtenerInstancia()`:** devuelve siempre el mismo objeto.
- **Inicialización anticipada:** la instancia se crea al cargar la clase mediante un atributo `static final`.

De esta manera, Recepción, Autoservicio y los hilos de pacientes utilizan el mismo administrador de turnos.

## 4. Estructura del proyecto

El proyecto está compuesto por seis clases:

| Clase | Responsabilidad |
|---|---|
| `AdministradorTurnos` | Administra las agendas, las reservas, las cancelaciones y la disponibilidad de los horarios. |
| `Turno` | Representa un turno médico con sus datos y el paciente asignado. |
| `PuestoRecepcion` | Permite consultar agendas, reservar turnos y cancelar reservas desde Recepción. |
| `PuestoAutoservicio` | Permite realizar las mismas operaciones desde un puesto de autoservicio. |
| `HiloPaciente` | Representa a un paciente que intenta reservar un turno de manera concurrente. |
| `Ejercicio_20` | Contiene el método principal y realiza las pruebas del sistema. |

## 5. Funcionamiento de las clases

### AdministradorTurnos

Es la clase principal del ejercicio y se encarga de administrar todas las agendas y reservas.

Contiene un mapa privado llamado `agenda`, donde se almacenan los turnos disponibles y ocupados.

Cada turno se identifica mediante una clave formada por:

- Nombre del profesional.
- Fecha.
- Horario.

Sus métodos principales son:

- `obtenerInstancia()`: devuelve la única instancia del administrador.
- `cargarAgenda()`: genera los horarios disponibles para un profesional en una fecha determinada.
- `reservar()`: verifica los datos, comprueba que el horario exista y que esté libre, y registra al paciente.
- `cancelar()`: libera un horario que se encuentra reservado.
- `obtenerAgenda()`: devuelve los turnos de un profesional para una fecha determinada.
- `getCantidadLibres()`: cuenta la cantidad total de horarios disponibles.

Los métodos que acceden o modifican la agenda utilizan `synchronized` para controlar el acceso concurrente.

En particular, la reserva se realiza como una única operación sincronizada: mientras un hilo verifica y asigna un horario, ningún otro puede realizar esa misma operación al mismo tiempo.

### Turno

Representa cada turno médico disponible dentro de una agenda.

Almacena los siguientes datos:

- Profesional.
- Fecha.
- Horario.
- Paciente asignado.

La clase es `final` y sus atributos son privados y finales, por lo que los datos de cada objeto no pueden modificarse después de su creación.

También contiene el método `estaLibre()`, que permite comprobar si el turno está disponible.

Si el paciente es `null`, el horario se encuentra libre. En caso contrario, está ocupado.

### PuestoRecepcion

Representa el punto de atención presencial del hospital.

Al crearse, obtiene la instancia compartida de `AdministradorTurnos`.

Permite:

- Mostrar la agenda de un profesional.
- Reservar turnos para pacientes.
- Cancelar reservas existentes.
- Consultar el resultado de cada operación.

### PuestoAutoservicio

Representa el punto de atención mediante autoservicio.

También utiliza la misma instancia de `AdministradorTurnos` y permite realizar las mismas operaciones que Recepción.

Esto garantiza que las reservas realizadas desde cualquiera de los dos componentes se reflejen en la misma agenda.

### HiloPaciente

Representa a un paciente que intenta reservar un turno de manera concurrente.

Extiende la clase `Thread` y almacena:

- Nombre del paciente.
- Profesional solicitado.
- Fecha.
- Horario.
- Resultado de la reserva.
- Referencia al administrador utilizado.

En el método `run()` obtiene la instancia compartida del administrador y ejecuta la solicitud de reserva.

El resultado puede ser `RESERVADO`, `OCUPADO`, `NO_EXISTE` o `DATOS_INVALIDOS`.

### Ejercicio_20

Es la clase principal del programa.

Contiene el método `main()`, desde donde se cargan las agendas, se crean los componentes de atención y se realizan las pruebas de reservas, cancelaciones y concurrencia.

También se utiliza `join()` para esperar a que todos los hilos terminen antes de comprobar los resultados.

## 6. Desarrollo de las pruebas

Durante la ejecución se realizan las siguientes pruebas:

**1. Carga de las agendas**

Se cargan las agendas de dos profesionales para el día 25 de noviembre de 2026:

- Dra. Gómez: seis horarios desde las 09:00, con intervalos de 30 minutos.
- Dr. Ruiz: cuatro horarios desde las 10:00, con intervalos de 30 minutos.

Esto genera los horarios disponibles para cada profesional.

**2. Consulta inicial de las agendas**

Recepción y Autoservicio consultan la agenda de la Dra. Gómez.

Ambos componentes muestran los mismos horarios disponibles, demostrando que utilizan la misma información centralizada.

**3. Prueba de reservas concurrentes**

Se crean 24 hilos que representan a diferentes pacientes.

Todos intentan reservar el mismo turno:

- Profesional: Dra. Gómez.
- Fecha: 25/11/2026.
- Horario: 09:00.

Los hilos se inician mediante `start()` y el programa utiliza `join()` para esperar a que todos finalicen.

El resultado esperado es:

- Una reserva exitosa.
- Veintitrés solicitudes rechazadas porque el horario ya se encuentra ocupado.

El paciente que consigue el turno es el primero que logra completar la operación de reserva. No se establece previamente un ganador determinado.

Esta prueba demuestra que la sincronización evita que dos pacientes obtengan el mismo horario.

**4. Verificación de la instancia única**

Se comparan las referencias al administrador utilizadas por los 24 hilos con la instancia obtenida desde el programa principal.

Si todas coinciden, se confirma que los hilos y el método principal utilizan el mismo administrador.

Luego, Recepción y Autoservicio vuelven a consultar la agenda para comprobar que el turno de las 09:00 aparece ocupado.

**5. Reservas desde Recepción y Autoservicio**

Se realizan nuevas solicitudes desde ambos componentes:

- Recepción reserva las 09:30 para el Paciente 51.
- Autoservicio intenta reservar las 09:30 para el Paciente 52, pero el horario ya está ocupado.
- Autoservicio reserva las 10:00 para el Paciente 52.
- Recepción reserva las 10:00 de la agenda del Dr. Ruiz para el Paciente 53.

Luego se consulta nuevamente la agenda de la Dra. Gómez para observar los cambios.

**6. Pruebas de cancelación**

Se consulta la cantidad de horarios libres antes de realizar las cancelaciones.

Después se cancela el turno de la Dra. Gómez correspondiente a las 09:00.

El horario vuelve a quedar disponible y aumenta la cantidad de turnos libres.

También se intenta cancelar:

- Un horario inexistente, correspondiente a las 15:00.
- Un horario que existe, pero que no tiene una reserva activa, correspondiente a las 10:30.

Estas operaciones no modifican la agenda.

**7. Pruebas de datos inválidos y horarios inexistentes**

Finalmente, se realizan dos solicitudes incorrectas:

- Una reserva con el nombre del paciente vacío.
- Una reserva para las 20:00, horario que no fue cargado en la agenda.

El sistema rechaza ambas operaciones.

Luego se consulta la cantidad de turnos libres para comprobar que no hubo modificaciones.

**8. Verificación de la instancia compartida**

Como última prueba, se comparan las referencias al administrador utilizadas por Recepción y Autoservicio mediante el operador `==`.

Si ambas referencias apuntan al mismo objeto, se confirma que los dos componentes trabajan sobre una única instancia.

## 7. Validaciones y controles implementados

El sistema incorpora diferentes controles para evitar reservas incorrectas:

| Validación | Condición | Resultado |
|---|---|---|
| Paciente | No puede ser nulo ni estar vacío. | Devuelve `DATOS_INVALIDOS`. |
| Profesional | No puede ser nulo. | Devuelve `DATOS_INVALIDOS`. |
| Fecha | No puede ser nula. | Devuelve `DATOS_INVALIDOS`. |
| Horario | No puede ser nulo. | Devuelve `DATOS_INVALIDOS`. |
| Existencia del turno | El horario debe estar cargado en la agenda. | Devuelve `NO_EXISTE`. |
| Disponibilidad | El turno no debe estar reservado. | Devuelve `OCUPADO`. |

Cuando una reserva se realiza correctamente, el método devuelve `RESERVADO`.

Además, se utilizan mecanismos de sincronización para evitar que varios hilos modifiquen simultáneamente la agenda y asignen un mismo turno a diferentes pacientes.

## 8. Conceptos de programación utilizados

En el desarrollo se aplican los siguientes conceptos:

- **Singleton:** garantiza que todos los componentes compartan un único administrador.
- **Concurrencia:** permite simular solicitudes simultáneas de diferentes pacientes.
- **Sincronización (`synchronized`):** controla el acceso a la agenda y evita reservas duplicadas.
- **Hilos (`Thread`):** representan las solicitudes concurrentes de los pacientes.
- **Mapas (`Map`):** permiten almacenar y localizar los turnos mediante claves.
- **Colecciones no modificables:** protegen las agendas devueltas frente a modificaciones externas.
- **Encapsulamiento:** protege los atributos internos de las clases.
- **Inmutabilidad:** evita modificar los datos de un turno después de su creación.
- **LocalDate y LocalTime:** permiten representar fechas y horarios.
- **`start()` y `join()`:** permiten iniciar los hilos y esperar a que finalicen.

## 9. Resultado esperado

Al ejecutar el programa se espera comprobar que:

- Se cargan correctamente las agendas de los dos profesionales.
- Recepción y Autoservicio consultan la misma información.
- Los 24 hilos utilizan una única instancia del administrador.
- Solo un paciente consigue reservar el horario disputado.
- Las otras 23 solicitudes son rechazadas por horario ocupado.
- Las reservas realizadas desde ambos componentes se reflejan en la misma agenda.
- Las cancelaciones liberan correctamente los horarios.
- Los intentos de cancelar turnos inexistentes o libres no modifican la agenda.
- Los datos inválidos y horarios no cargados son rechazados.
- La sincronización evita que un mismo turno sea asignado a más de un paciente.

De esta manera, se demuestra cómo el patrón Singleton y la sincronización permiten administrar agendas médicas compartidas y controlar reservas concurrentes de manera segura.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.10](Compilado.2.E2.10.png)