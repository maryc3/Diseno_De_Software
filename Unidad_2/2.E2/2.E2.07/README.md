# Ejercicio 17: Generador Central de Números de Atención

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_17.java` — clase principal con el método `main`.
- `NumeroEmitido.java`.
- `GeneradorNumeros.java`.
- `Terminal.java`.

## Descripción y funcionamiento

Problema:
En la recepción de un hospital hay tres terminales que entregan números de atención para trámites administrativos. Si cada terminal tiene su propio contador, se entregan números repetidos y se producen confusiones en la atención.

Solución:
Se usa el patrón Singleton en la clase GeneradorNumeros: existe un único generador con un único contador y las tres terminales lo comparten. Cada vez que una terminal pide un número, el generador suma uno al contador y lo entrega, y guarda qué terminal lo pidió. El contador es privado, por eso las terminales no pueden modificarlo: solo pueden pedir el siguiente número. Los números empiezan en 1 y son consecutivos, sin repetirse.

Qué hace el programa:
- Muestra el estado inicial: el último número emitido es 0.
- Cada una de las tres terminales pide un número (1, 2 y 3).
- Consulta el último número emitido varias veces y comprueba que el contador no se incrementa.
- Las terminales piden números alternadamente hasta llegar a 21 solicitudes.
- Muestra el historial completo con cada número y la terminal que lo entregó.
- Verifica que los 21 números son consecutivos y que no se repite ninguno, y cuenta cuántos entregó cada terminal (7 cada una).
- Compara con == para comprobar que las tres terminales usan el mismo generador.

Explicación de la clase:
+ instancia: atributo estático que guarda el único generador. Empieza en null.
+ ultimoNumero: contador privado que guarda el último número entregado. Empieza en 0.
+ historial: lista privada con todos los números entregados y la terminal que los pidió.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): crea el generador la primera vez y después devuelve siempre el mismo objeto.
+ NumeroEmitido: clase inmutable con el número y la terminal. Sus atributos son final.
+ generarNumero(): suma uno al contador, guarda el número con su terminal en el historial y lo devuelve. Es la única forma de avanzar el contador.
+ getUltimoNumero(): devuelve el último número emitido sin incrementar el contador.
+ obtenerHistorial(): devuelve una copia del historial que no se puede modificar, para que desde afuera no se pueda alterar.
+ Terminal: representa una terminal de la recepción. Guarda la referencia que devuelve obtenerInstancia() y, cuando se le pide un número, llama a generarNumero() con su nombre. Tiene un método getGenerador() para poder comprobar con == que las tres usan el mismo objeto.
+ Las tres terminales se ejecutan en el mismo proceso y piden los números una después de otra, por eso no hizo falta sincronizar con hilos.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_17.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
