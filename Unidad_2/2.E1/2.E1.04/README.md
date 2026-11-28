# Ejercicio 4: Servicio de Caché en Memoria

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_4.java` — clase principal con el método `main`.
- `CacheServicio.java`.
- `ModuloPerfiles.java`.
- `ModuloSesiones.java`.

## Descripción y funcionamiento

Problema:

Una plataforma web consulta muchas veces los mismos perfiles de usuario. Para no pedirlos al servidor cada vez, se guardan en una caché en memoria. Como la memoria es limitada, toda la aplicación debe compartir una única caché.

Solución:

Se usa el patrón Singleton en la clase CacheServicio: existe una única caché y todos los módulos la comparten. Los datos se guardan en un HashMap privado, con una clave única para cada elemento. La caché se crea recién cuando se pide por primera vez con obtenerInstancia().

Qué hace el programa:

- Muestra que la caché no existe hasta que se la pide por primera vez.
- Un módulo (perfiles) guarda dos perfiles en la caché y se comprueba que no se puede guardar una clave repetida.
- Otro módulo (sesiones) recupera los perfiles de la misma caché y avisa cuando un usuario no está.
- Verifica si una clave existe y actualiza datos (solo si la clave ya existe).
- Elimina un elemento y muestra la cantidad que queda.
- Compara dos referencias con == para comprobar que es el mismo objeto y muestra el contenido final.

Explicación de la clase:

+ instancia: atributo estático que guarda la única caché. Empieza en null, por eso se crea solo cuando se la pide (inicialización diferida).
+ datos: HashMap privado donde se guardan los elementos. Como es private y no hay ningún método que lo devuelva, nadie de afuera puede modificarlo directamente.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): crea la caché la primera vez y después devuelve siempre la misma.
+ guardar(): agrega un elemento nuevo. Si la clave ya existe, avisa y no lo pisa.
+ obtener(): devuelve el valor de una clave, o null si no existe.
+ actualizar(): cambia el valor de una clave, pero solo si ya existe.
+ eliminar(): borra un elemento, verificando antes que exista.
+ existe(): indica si una clave está en la caché.
+ claveValida(): validación interna que no deja guardar claves nulas o vacías.
+ synchronized: los métodos están sincronizados para que dos hilos no modifiquen la caché al mismo tiempo.
+ ModuloPerfiles y ModuloSesiones: piden la caché con obtenerInstancia() y la usan, pero nunca la crean.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_4.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
