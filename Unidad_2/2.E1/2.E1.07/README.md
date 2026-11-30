# Ejercicio 2.E1.07: Cola de impresión centralizada

## 1. Descripción del problema

Una oficina comparte una impresora de red a la que se conectan varias terminales. Cada terminal puede enviar documentos para imprimir, incluso al mismo tiempo.

El sistema necesita organizar los documentos en una única cola, respetar el orden de llegada y evitar que se pierda o se imprima dos veces algún documento.

## 2. Objetivo

Implementar una cola de impresión centralizada utilizando el patrón de diseño **Singleton**.

Se busca garantizar que todas las terminales trabajen con una única instancia de la cola y que los documentos se procesen de manera ordenada y segura, incluso cuando varios hilos intentan agregar documentos simultáneamente.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite que una clase tenga una única instancia y proporciona un método para acceder a ella.

En este ejercicio se aplica en la clase `ColaImpresion`, que administra todos los documentos enviados por las terminales.

Para implementarlo se utiliza:

- Una variable estática llamada `instancia`, que almacena la única instancia.
- Un constructor privado, que impide crear objetos desde otras clases.
- El método `obtenerInstancia()`, que crea el objeto la primera vez y luego devuelve siempre el mismo.

De esta manera, todas las terminales utilizan la misma cola de impresión.

## 4. Estructura del proyecto

Los archivos del ejercicio se encuentran dentro de la carpeta `src`:

- **Main.java:** contiene el método principal y realiza las pruebas del funcionamiento.
- **ColaImpresion.java:** administra la cola, agrega documentos y simula su impresión. Implementa el patrón Singleton.
- **Documento.java:** representa cada documento, almacenando su número, nombre de archivo y autor.
- **Terminal.java:** representa una terminal que envía documentos. Extiende la clase `Thread` para permitir el trabajo concurrente.

## 5. Funcionamiento de la cola de impresión

La clase `ColaImpresion` utiliza una estructura `Queue`, implementada mediante `LinkedList`, para almacenar los documentos.

La cola funciona con el principio **FIFO (First In, First Out)**: el primer documento que ingresa es el primero en salir.

Sus principales métodos son:

- `encolar()`: crea un documento, le asigna un número correlativo y lo agrega al final de la cola.
- `imprimirSiguiente()`: retira e imprime el primer documento. Si no hay documentos pendientes, muestra un mensaje.
- `imprimirTodos()`: procesa todos los documentos que quedan en la cola.
- `getCantidadPendientes()`: devuelve la cantidad de documentos que todavía esperan ser impresos.
- `getTotalEncolados()`: devuelve la cantidad total de documentos agregados.
- `getTotalImpresos()`: devuelve la cantidad total de documentos impresos.

La impresión se simula mediante mensajes en consola, por lo que no se necesita una impresora física.

## 6. Manejo de múltiples terminales e hilos

La clase `Terminal` extiende `Thread`, lo que permite simular varias terminales enviando documentos al mismo tiempo.

Cada terminal recibe un autor y una cantidad de documentos para enviar. Cuando comienza su ejecución, obtiene la instancia de `ColaImpresion` y utiliza el método `encolar()` para agregar sus documentos.

En la clase `Main` se crean tres terminales, cada una con tres documentos para enviar.

Como los hilos pueden ejecutarse en distintos momentos, el orden en que cada terminal consigue agregar sus documentos puede variar. Sin embargo, la cola conserva el orden efectivo en el que los documentos ingresan.

## 7. Sincronización

Para evitar conflictos cuando varios hilos utilizan la cola simultáneamente, se emplea la palabra clave `synchronized`.

Los métodos que modifican o consultan el estado de la cola utilizan sincronización para evitar que varios hilos accedan a ellos al mismo tiempo.

Esto permite proteger los datos compartidos, mantener la numeración de los documentos y evitar modificaciones simultáneas que puedan provocar inconsistencias.

También se utiliza `join()` en la clase `Main` para esperar a que las tres terminales terminen de enviar sus documentos antes de continuar con la impresión.

## 8. Pruebas realizadas

El programa principal realiza las siguientes pruebas:

1. Crea la instancia de la cola de impresión y agrega dos documentos.
2. Consulta la cantidad de documentos pendientes.
3. Imprime el siguiente documento y verifica que se retire de la cola.
4. Inicia tres terminales que envían tres documentos cada una.
5. Espera a que todas las terminales terminen su ejecución.
6. Imprime todos los documentos pendientes respetando el orden de llegada.
7. Intenta imprimir nuevamente con la cola vacía para comprobar que se muestre el mensaje correspondiente.
8. Obtiene dos referencias a la cola y las compara mediante `==` para comprobar que ambas corresponden al mismo objeto.
9. Compara la cantidad total de documentos encolados con la cantidad de documentos impresos para verificar que no se haya perdido ninguno.

## 9. Ejecución del programa

Para ejecutar el ejercicio desde IntelliJ IDEA:

1. Abrir la carpeta del ejercicio como proyecto.
2. Verificar que los archivos Java se encuentren dentro de la carpeta `src`.
3. Abrir el archivo `Main.java`.
4. Ejecutar el método `main` utilizando el botón verde de ejecución.

El resultado se muestra en la consola de IntelliJ IDEA.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.07](Compilado.2.E1.07.png)