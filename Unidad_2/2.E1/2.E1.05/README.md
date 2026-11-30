# Ejercicio 2.E1.05 – Administrador de dispositivos de hardware únicos

## 1. Descripción

Este ejercicio implementa el patrón de diseño **Singleton**, que permite garantizar que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

El problema planteado corresponde a un sistema de automatización industrial en el que distintos módulos necesitan comunicarse con un mismo dispositivo de hardware mediante un puerto serial. Para evitar conflictos, se utiliza un único controlador que administra las conexiones y el envío de comandos.

En este ejemplo, la comunicación con el hardware se simula mediante mensajes por consola.

## 2. Objetivo

Implementar el patrón Singleton para asegurar que todos los módulos del sistema utilicen el mismo controlador de hardware, evitando la creación de instancias duplicadas y controlando el acceso al dispositivo.

## 3. Estructura del proyecto

| Clase | Responsabilidad |
|---|---|
| `ControladorHardware` | Administra la conexión, el estado del dispositivo y el envío de comandos. Garantiza que exista una única instancia. |
| `ModuloBrazoRobotico` | Solicita el controlador para enviar el comando de movimiento del brazo robótico. |
| `ModuloCinta` | Utiliza el mismo controlador para enviar el comando de activación de la cinta transportadora. |
| `Main` | Ejecuta las pruebas y demuestra el funcionamiento del patrón Singleton. |

## 4. Funcionamiento

Al ejecutar el programa, se realizan las siguientes operaciones:

1. Se obtiene la instancia del controlador y se consulta su estado inicial, que es `DESCONECTADO`.
2. Se intenta enviar un comando mientras el dispositivo está desconectado. El sistema impide el envío.
3. Se conecta el dispositivo mediante el puerto `COM3` y su estado cambia a `LISTO`.
4. El módulo del brazo robótico envía el comando `MOVER_BRAZO 90`. El dispositivo pasa al estado `OCUPADO`.
5. El módulo de la cinta intenta enviar el comando `ACTIVAR_CINTA` mientras el dispositivo está ocupado. El envío es rechazado.
6. El brazo termina su operación y el dispositivo queda disponible. Entonces, la cinta puede enviar su comando.
7. Se finaliza la ejecución del comando de la cinta y se consulta nuevamente el estado del dispositivo.
8. Se obtienen dos referencias al controlador y se comprueba mediante el operador `==` que ambas corresponden al mismo objeto.
9. Finalmente, se muestra la cantidad total de comandos enviados y se desconecta el dispositivo.

## 5. Patrón de diseño aplicado: Singleton

La clase `ControladorHardware` implementa este patrón mediante los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia de la clase.
- **Constructor privado:** impide que otras clases creen objetos directamente mediante `new`.
- **Método `obtenerInstancia()`:** crea el objeto la primera vez que se solicita y devuelve siempre la misma instancia.
- **Sincronización (`synchronized`):** protege los métodos que administran el controlador frente a posibles accesos simultáneos.

## 6. Control de estados del dispositivo

El controlador administra tres estados posibles:

- `DESCONECTADO`: el dispositivo no tiene conexión.
- `LISTO`: está conectado y disponible para recibir comandos.
- `OCUPADO`: está ejecutando un comando y no puede recibir otro hasta finalizarlo.

Para administrar estos estados se utilizan los métodos `conectar()`, `desconectar()`, `estaDisponible()`, `enviarComando()`, `finalizarComando()` y `leerEstado()`.

## 7. Conceptos aplicados

- Patrón de diseño Singleton.
- Atributos y métodos estáticos.
- Constructor privado.
- Encapsulamiento.
- Control de estados.
- Sincronización de métodos.
- Uso compartido de una única instancia entre distintas clases.
- Validación de disponibilidad antes de ejecutar operaciones.

## 8. Simulación del hardware

El programa no establece una conexión física real con un dispositivo. La comunicación mediante el puerto `COM3` y la ejecución de comandos se representan mediante mensajes en consola, permitiendo observar cómo se administra el acceso al hardware.

## 9. Ejecución

El proyecto puede ejecutarse desde IntelliJ IDEA abriendo la clase `Main` y seleccionando la opción **Run**.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.05](Compilado.2.E1.05.png)