# Ejercicio 5: Administrador de Dispositivos de Hardware Únicos

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_5.java` — clase principal con el método `main`.
- `ControladorHardware.java`.
- `ModuloBrazoRobotico.java`.
- `ModuloCinta.java`.

## Descripción y funcionamiento

Problema:

En un sistema de automatización industrial, el software se comunica con un único puerto serial conectado a un dispositivo robótico. Si dos componentes envían comandos al mismo tiempo a ese puerto, pueden producirse fallas graves en el hardware.

Solución:

Se usa el patrón Singleton en la clase ControladorHardware: existe un único controlador y todos los módulos del sistema usan ese mismo objeto para hablar con el dispositivo. Como no hay un hardware real, el puerto y los comandos se simulan con mensajes por pantalla. Antes de enviar un comando se valida que el dispositivo esté disponible.

Qué hace el programa:

- Obtiene el controlador y muestra su estado inicial (DESCONECTADO).
- Intenta enviar un comando con el dispositivo desconectado y comprueba que no se envía.
- Conecta el dispositivo y el estado pasa a LISTO.
- El módulo del brazo robótico envía un comando y el dispositivo queda OCUPADO.
- El módulo de la cinta intenta enviar otro comando mientras el dispositivo está ocupado y no se le permite.
- Cuando el comando termina, el dispositivo queda libre y la cinta puede enviar el suyo.
- Compara dos referencias con == para comprobar que es el mismo objeto y muestra cuántos comandos se enviaron.

Explicación de la clase:

+ instancia: atributo estático que guarda el único controlador. Empieza en null.
+ final: la clase es final para que nadie pueda heredar de ella y crear otra versión del controlador.
+ Constructor privado: impide crear objetos con new desde otras clases, por eso no se puede duplicar el controlador.
+ obtenerInstancia(): crea el controlador la primera vez y después devuelve siempre la misma referencia a todos los módulos.
+ conectado y ocupado: indican si el dispositivo está conectado y si está ejecutando un comando.
+ conectar() y desconectar(): cambian el estado de la conexión.
+ estaDisponible(): valida que el dispositivo esté conectado y no esté ocupado.
+ enviarComando(): simula el envío de un comando, pero solo si el dispositivo está disponible. Devuelve true si se envió y false si no.
+ finalizarComando(): simula que el dispositivo terminó y queda libre para el siguiente comando.
+ leerEstado(): devuelve el estado actual: DESCONECTADO, LISTO u OCUPADO.
+ synchronized: los métodos están sincronizados para que dos hilos no manejen el dispositivo al mismo tiempo.
+ ModuloBrazoRobotico y ModuloCinta: piden el controlador con obtenerInstancia(), validan con estaDisponible() y recién ahí envían el comando.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_5.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
