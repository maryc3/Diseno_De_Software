# Ejercicio 2.E2.09 — Gestor centralizado de impresión concurrente

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita administrar los trabajos de impresión enviados desde diferentes sectores de una institución.

Los sectores de Recepción, Facturación y Archivo pueden enviar documentos para imprimir. Todos utilizan un único gestor de impresión, que recibe los trabajos, los organiza en una cola y los procesa en el orden correspondiente.

El sistema debe funcionar correctamente incluso cuando varios hilos envían documentos al mismo tiempo.

Para resolverlo se utiliza el patrón de diseño **Singleton**, junto con mecanismos de sincronización y una cola de tipo FIFO.

## 2. Objetivo

Implementar un gestor centralizado que permita:

- Recibir documentos desde diferentes sectores.
- Asignar un identificador único a cada trabajo de impresión.
- Organizar los documentos en una cola.
- Procesar los trabajos respetando el orden de llegada.
- Evitar problemas cuando varios hilos realizan solicitudes simultáneamente.
- Mantener un historial de documentos procesados.
- Generar un informe con la cantidad de documentos y páginas impresas por sector.
- Rechazar documentos con datos inválidos.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton garantiza que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

En este ejercicio se aplica a la clase `GestorImpresion`, para que todos los sectores compartan el mismo gestor.

Para implementar este patrón se utilizan los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia de la clase.
- **Constructor privado:** impide que otras clases creen objetos directamente utilizando `new`.
- **Método `obtenerInstancia()`:** devuelve siempre el mismo objeto.
- **Inicialización anticipada:** la instancia se crea al cargar la clase, mediante un atributo `static final`.

De esta manera, los diez hilos y el programa principal utilizan el mismo gestor de impresión.

## 4. Estructura del proyecto

El proyecto está compuesto por cuatro clases:

| Clase | Responsabilidad |
|---|---|
| `GestorImpresion` | Administra la cola, asigna identificadores, procesa documentos y genera informes. |
| `TrabajoImpresion` | Representa cada documento enviado para imprimir. |
| `HiloSector` | Representa un hilo que envía documentos desde un sector al gestor centralizado. |
| `Ejercicio_19` | Contiene el método principal y realiza las pruebas del sistema. |

## 5. Funcionamiento de las clases

### GestorImpresion

Es la clase principal del ejercicio y se encarga de administrar todos los trabajos de impresión.

Contiene los siguientes atributos:

- `instancia`: almacena la única instancia del gestor.
- `cola`: almacena los documentos pendientes de impresión.
- `procesados`: guarda los trabajos que ya fueron procesados.
- `contadorIds`: permite asignar identificadores únicos y consecutivos.

Sus métodos principales son:

- `obtenerInstancia()`: devuelve la única instancia del gestor.
- `encolar()`: valida los datos, asigna un identificador y agrega el documento al final de la cola.
- `procesarSiguiente()`: retira el primer documento de la cola y lo registra como procesado.
- `procesarTodos()`: procesa todos los documentos pendientes.
- `getCantidadPendientes()`: devuelve la cantidad de trabajos que todavía están en la cola.
- `obtenerProcesados()`: devuelve una copia no modificable de los trabajos procesados.
- `emitirInforme()`: muestra un resumen de los documentos y páginas impresas, organizado por sector.

Los métodos que modifican o consultan las estructuras compartidas utilizan `synchronized` para controlar el acceso concurrente.

### TrabajoImpresion

Representa cada documento enviado al gestor.

Almacena los siguientes datos:

- Identificador del trabajo.
- Nombre del documento.
- Sector que lo envió.
- Cantidad de páginas.

La clase es `final` y sus atributos son privados y finales, por lo que los datos de cada trabajo no pueden modificarse después de su creación.

También cuenta con métodos getters para consultar la información de cada documento.

### HiloSector

Representa un hilo encargado de enviar documentos desde un sector.

Extiende la clase `Thread` y almacena:

- Número del hilo.
- Nombre del sector.
- Cantidad de documentos que debe enviar.
- Referencia al gestor de impresión utilizado.

En el método `run()` obtiene la instancia compartida de `GestorImpresion` y envía los documentos mediante el método `encolar()`.

Los nombres de los documentos se generan automáticamente y la cantidad de páginas se calcula a partir del número del hilo y del documento.

### Ejercicio_19

Es la clase principal del programa.

Contiene el método `main()`, desde donde se crean y ejecutan los hilos, se comprueba el funcionamiento del gestor y se realizan las pruebas de impresión.

También utiliza `join()` para esperar a que todos los hilos terminen de enviar sus documentos antes de comenzar el procesamiento.

## 6. Desarrollo de las pruebas

Durante la ejecución se realizan las siguientes pruebas:

**1. Envío simultáneo de documentos**

Se crean diez hilos que representan solicitudes de impresión desde diferentes sectores:

- Recepción.
- Facturación.
- Archivo.

Cada hilo envía cuatro documentos al gestor.

Por lo tanto, se espera recibir un total de 40 documentos.

Los hilos se inician mediante `start()` y el programa utiliza `join()` para esperar a que todos finalicen sus tareas.

**2. Verificación de la instancia única**

Una vez finalizado el envío de documentos, se obtiene la instancia del gestor desde el programa principal.

Luego se compara esa referencia con la que utiliza cada uno de los diez hilos.

La comparación se realiza mediante el operador `!=`.

Si todas las referencias coinciden, se confirma que los diez hilos y el programa principal utilizaron el mismo gestor de impresión.

**3. Procesamiento de documentos**

Se utiliza el método `procesarTodos()` para procesar los documentos pendientes.

Los trabajos se retiran de la cola uno por uno, respetando el orden FIFO (*First In, First Out*).

Esto significa que el primer documento que ingresa es el primero en procesarse.

La impresión se simula mediante mensajes en consola.

**4. Verificación de documentos procesados**

Una vez finalizado el procesamiento, se obtiene la lista de trabajos procesados.

El programa comprueba:

- Que se hayan procesado 40 documentos.
- Que no queden documentos pendientes.
- Que los identificadores sean consecutivos desde el 1 hasta el 40.

Si se cumplen estas condiciones, se muestra un mensaje indicando que los documentos se procesaron correctamente, sin pérdidas, repeticiones ni desorden en la secuencia de identificadores.

**5. Generación del informe**

Se utiliza el método `emitirInforme()` para mostrar un resumen de los trabajos procesados.

El informe incluye:

- Cantidad total de documentos procesados.
- Cantidad total de páginas impresas.
- Cantidad de documentos por sector.
- Cantidad de páginas impresas por sector.

Los sectores se muestran ordenados alfabéticamente.

**6. Prueba de documentos inválidos y cola vacía**

Finalmente, se intenta agregar documentos con diferentes datos incorrectos:

- Un documento sin nombre.
- Un documento con cero páginas.
- Un documento sin sector.

El sistema rechaza estas solicitudes y devuelve `-1`.

Luego se consulta la cantidad de documentos pendientes y se intenta procesar otro trabajo.

Como la cola está vacía, el sistema informa que no hay documentos para imprimir.

## 7. Validaciones y controles implementados

El sistema incorpora diferentes validaciones para evitar trabajos incorrectos:

| Dato | Condición | Resultado |
|---|---|---|
| Nombre del documento | No puede ser nulo ni estar vacío. | Se rechaza el trabajo. |
| Sector | No puede ser nulo ni estar vacío. | Se rechaza el trabajo. |
| Cantidad de páginas | Debe ser mayor que cero. | Se rechaza el trabajo. |

Además, se utilizan mecanismos para proteger las operaciones compartidas:

- Los métodos que acceden a la cola y al historial utilizan `synchronized`.
- La asignación del identificador y la incorporación del documento se realizan dentro de la misma operación sincronizada.
- El procesamiento de documentos también se realiza de forma sincronizada.
- El historial se devuelve mediante una copia no modificable.

Estos controles permiten evitar inconsistencias cuando varios hilos acceden al gestor.

## 8. Conceptos de programación utilizados

En el desarrollo se aplican los siguientes conceptos:

- **Singleton:** garantiza que todos los hilos compartan un único gestor.
- **Concurrencia:** permite que varios hilos envíen documentos simultáneamente.
- **Sincronización (`synchronized`):** controla el acceso a los recursos compartidos.
- **Hilos (`Thread`):** representan las solicitudes realizadas desde diferentes sectores.
- **Colas FIFO:** organizan los documentos según su orden de llegada.
- **Listas:** almacenan los trabajos que ya fueron procesados.
- **Encapsulamiento:** protege los atributos internos de las clases.
- **Inmutabilidad:** evita que los datos de un trabajo de impresión se modifiquen después de su creación.
- **`start()` y `join()`:** permiten iniciar los hilos y esperar a que finalicen.

## 9. Resultado esperado

Al ejecutar el programa se espera comprobar que:

- Diez hilos envían documentos al mismo gestor.
- Cada hilo envía cuatro documentos.
- Se reciben 40 documentos en total.
- Todos los hilos utilizan la misma instancia.
- Los documentos se procesan respetando el orden de la cola.
- Los identificadores son consecutivos desde el 1 hasta el 40.
- No se pierden ni se repiten trabajos.
- El historial contiene todos los documentos procesados.
- El informe muestra los documentos y las páginas impresas por sector.
- Los documentos inválidos son rechazados.
- El sistema informa cuando intenta procesar una cola vacía.

De esta manera, se demuestra cómo el patrón Singleton, junto con las colas y la sincronización, permite administrar trabajos de impresión enviados concurrentemente desde diferentes sectores.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.09](Compilado.2.E2.09.png)