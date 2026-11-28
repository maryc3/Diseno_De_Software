# Ejercicio 13: Catálogo Compartido de Libros

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_13.java` — clase principal con el método `main`.
- `Libro.java`.
- `CatalogoLibros.java`.
- `PantallaPersonal.java`.
- `PantallaConsulta.java`.

## Descripción y funcionamiento

Problema:

Una biblioteca tiene dos pantallas: una para el personal y otra para consultar el catálogo. Cada pantalla mantiene su propia lista de libros, por eso los títulos que carga el personal no aparecen enseguida en la pantalla de consulta.

Solución:

Se usa el patrón Singleton en la clase CatalogoLibros: existe un único catálogo y las dos pantallas lo comparten. Cuando el personal agrega un libro o cambia la cantidad de ejemplares, la pantalla de consulta lo ve al instante, sin volver a cargar nada, porque las dos usan el mismo objeto. La lista de libros es privada y solo se modifica con métodos que validan los datos.

Qué hace el programa:

- Muestra el catálogo inicial (vacío) desde la pantalla de consulta.
- El personal agrega tres libros y la pantalla de consulta los muestra enseguida, sin volver a cargar los datos.
- Busca libros por título o por autor, incluyendo una búsqueda sin resultados.
- El personal actualiza la cantidad de ejemplares de un libro y la consulta ve la cantidad nueva.
- Intenta agregar un código repetido, un título vacío y una cantidad negativa, y también actualizar con una cantidad negativa o un código que no existe. Todo se rechaza y el catálogo no cambia.
- Intenta borrar y agregar libros desde la lista que devuelve la consulta y comprueba que no se puede.
- Compara con == para comprobar que las dos pantallas usan el mismo catálogo.

Explicación de la clase:

+ instancia: atributo estático que guarda el único catálogo. Empieza en null.
+ libros: lista privada (ArrayList) donde se guardan los libros. Nadie de afuera puede tocarla directamente.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): crea el catálogo la primera vez y después devuelve siempre el mismo objeto.
+ Libro: clase inmutable con código, título, autor y cantidad. Sus atributos son final; para cambiar la cantidad hay que usar el catálogo.
+ agregarLibro(): agrega un libro y rechaza los códigos repetidos o vacíos, los títulos vacíos y las cantidades negativas.
+ actualizarCantidad(): cambia los ejemplares de un libro según su código. Rechaza las cantidades negativas y los códigos que no existen.
+ buscar(): devuelve los libros cuyo título o autor contienen el texto buscado, sin distinguir mayúsculas de minúsculas.
+ listarLibros(): devuelve una copia de la lista que no se puede modificar (Collections.unmodifiableList), por eso la colección original queda encapsulada.
+ buscarPosicion(): método privado que busca un libro por su código para controlar que no se repita.
+ PantallaPersonal y PantallaConsulta: guardan la referencia que devuelve obtenerInstancia(). El personal agrega y actualiza libros, y la consulta los muestra y los busca. Tienen un método getCatalogo() para poder comprobar con == que usan el mismo objeto.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_13.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
