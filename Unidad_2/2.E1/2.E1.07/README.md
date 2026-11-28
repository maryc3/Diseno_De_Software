# Ejercicio 7: Cola de Impresión Centralizada

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_7.java` — clase principal con el método `main`.
- `Documento.java`.
- `ColaImpresion.java`.
- `Terminal.java`.

## Descripción y funcionamiento

Problema:

Una oficina comparte una impresora de red. Varias terminales envían documentos al mismo tiempo y el sistema tiene que imprimirlos en el orden en que llegaron, sin perder documentos y sin imprimir ninguno dos veces.

Solución:

Se usa el patrón Singleton en la clase ColaImpresion: existe una única cola de impresión y todas las terminales envían sus documentos a ese mismo objeto. La cola (una Queue de tipo LinkedList) está dentro de la clase y solo se puede modificar con los métodos encolar() e imprimirSiguiente(), que son synchronized para evitar problemas cuando varios hilos trabajan a la vez. Como no hay una impresora real, la impresión se simula con mensajes por pantalla.

Qué hace el programa:

- Encola dos documentos con su nombre de archivo y su autor.
- Imprime el siguiente documento y comprueba que sale el primero que llegó (FIFO) y que se elimina de la cola.
- Tres terminales (hilos) envían tres documentos cada una al mismo tiempo, y se comprueba que todos entran a la cola con un número correlativo.
- Imprime todos los documentos pendientes en orden de llegada.
- Intenta imprimir con la cola vacía y muestra un aviso.
- Compara dos referencias con == para comprobar que es el mismo objeto y verifica que la cantidad de documentos encolados es igual a la de impresos (no se perdió ninguno).

Explicación de la clase:

+ instancia: atributo estático que guarda la única cola de impresión. Empieza en null.
+ cola: Queue privada donde se guardan los documentos. Funciona como una fila: el primero que entra es el primero que sale.
+ Constructor privado: impide crear objetos con new desde otras clases, por eso no puede haber dos colas.
+ obtenerInstancia(): crea la cola de impresión la primera vez y después devuelve siempre la misma.
+ Documento: clase con los datos de cada trabajo (número, nombre del archivo y autor).
+ encolar(): le asigna un número al documento y lo agrega al final de la cola.
+ imprimirSiguiente(): saca el primer documento de la cola con poll(), simula la impresión y lo elimina. Si la cola está vacía, avisa.
+ imprimirTodos(): repite imprimirSiguiente() hasta que la cola queda vacía.
+ getCantidadPendientes(), getTotalEncolados() y getTotalImpresos(): permiten consultar los contadores.
+ synchronized: evita las condiciones de carrera. Solo un hilo a la vez puede entrar a encolar() o imprimirSiguiente(), así no se pierden ni se duplican documentos y los números salen en orden.
+ Terminal: clase que extiende Thread y simula una terminal de usuario que envía varios documentos. Pide la cola con obtenerInstancia() y nunca la crea.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_7.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
