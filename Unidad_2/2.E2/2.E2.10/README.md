# Ejercicio 20: Administrador Concurrente de Turnos de Consultorio

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_20.java` — clase principal con el método `main`.
- `Turno.java`.
- `AdministradorTurnos.java`.
- `PuestoRecepcion.java`.
- `PuestoAutoservicio.java`.
- `HiloPaciente.java`.

## Descripción y funcionamiento

Problema:
Un hospital permite pedir turnos desde la recepción y desde un puesto de autoservicio. Si los dos consultan la disponibilidad de un profesional al mismo tiempo, pueden asignar el mismo horario a dos pacientes.

Solución:
Se usa el patrón Singleton en la clase AdministradorTurnos: existe un único administrador y los dos puestos lo comparten, por eso los dos ven siempre la misma agenda. La instancia se crea al cargar la clase (static final), así que su creación es segura ante concurrencia. Los métodos que consultan y modifican la agenda son synchronized: la comprobación de que el horario está libre y la asignación del turno se hacen juntas, como una sola operación (operación atómica). Así, aunque muchos hilos pidan el mismo horario a la vez, solo uno lo consigue. Todos los pacientes son ficticios y la simulación se hace dentro de un único proceso.

Qué hace el programa:
- Carga la agenda de dos profesionales con sus horarios disponibles para una fecha.
- Recepción y autoservicio consultan la agenda inicial y ven lo mismo.
- Lanza 24 hilos que intentan reservar el mismo turno (el de las 09:00) al mismo tiempo, y comprueba que solo una solicitud lo consigue y las otras 23 se rechazan por horario ocupado. También comprueba que los 24 hilos usaron el mismo administrador.
- Los dos puestos consultan de nuevo la agenda y ven el turno ocupado.
- Recepción y autoservicio reservan otros horarios, y el autoservicio no puede reservar un horario que ya tomó recepción.
- Cancela un turno reservado (el horario queda libre) y después intenta cancelar un turno que no existe y uno que está libre, comprobando que la agenda no cambia.
- Intenta reservar con un paciente vacío y en un horario que no está en la agenda, y se rechaza.
- Compara con == para comprobar que recepción y autoservicio usan el mismo administrador.

Explicación de la clase:

+ instancia: atributo estático y final que guarda el único administrador. Se crea una sola vez al cargar la clase.
+ agenda: mapa privado (LinkedHashMap) con todos los horarios. La clave identifica un horario de un profesional en una fecha, y el valor es el turno.
+ Turno: clase inmutable con el profesional, la fecha, el horario y el paciente. Si el paciente es null, el horario está libre.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): devuelve siempre el mismo administrador.
+ cargarAgenda(): agrega los horarios disponibles de un profesional en una fecha, a partir de una hora de inicio y con una duración por turno.
+ reservar(): es synchronized. Rechaza los datos vacíos (DATOS_INVALIDOS), los horarios que no están en la agenda (NO_EXISTE) y los horarios ya ocupados (OCUPADO). Si el horario está libre, lo asigna al paciente (RESERVADO).
+ cancelar(): es synchronized. Si el horario tiene un turno reservado, lo deja libre y devuelve true. Si no existe o ya está libre, devuelve false y no modifica la agenda.
+ obtenerAgenda(): devuelve los horarios de un profesional en una fecha, libres y ocupados, en una lista que no se puede modificar.
+ getCantidadLibres(): cuenta los horarios libres de toda la agenda.
+ PuestoRecepcion y PuestoAutoservicio: los dos componentes. Guardan la referencia que devuelve obtenerInstancia(), reservan y cancelan turnos y muestran la agenda. Tienen un método getAdministrador() para poder comprobar con == que usan el mismo objeto.
+ HiloPaciente: clase que extiende Thread y simula un paciente que intenta reservar un turno. Guarda el resultado y la referencia al administrador para que el main pueda comprobarlos.
+ Qué paciente consigue el turno disputado puede cambiar en cada ejecución, porque depende de qué hilo llega primero. Lo que no cambia es que siempre es uno solo.

Lo que muestra en consola: 

| N.º | Ejercicio | Patrón | Estado |
|---|---|---|---|
| 11 | _pendiente_ | | ⏳ |
| 12 | _pendiente_ | | ⏳ |
| 13 | _pendiente_ | | ⏳ |
| 14 | _pendiente_ | | ⏳ |
| 15 | _pendiente_ | | ⏳ |
| 16 | _pendiente_ | | ⏳ |
| 17 | _pendiente_ | | ⏳ |
| 18 | _pendiente_ | | ⏳ |
| 19 | _pendiente_ | | ⏳ |
| 20 | _pendiente_ | | ⏳ |

[← Volver al índice general](../README.md)

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_20.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
