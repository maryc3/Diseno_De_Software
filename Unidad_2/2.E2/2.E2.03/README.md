# Ejercicio 2.E2.03 – Catálogo centralizado de libros

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita administrar el catálogo de libros de una biblioteca.

El personal puede agregar nuevos libros y actualizar la cantidad de ejemplares disponibles, mientras que otras personas pueden consultar el catálogo y buscar libros por título o autor.

Para evitar que existan diferentes versiones del catálogo, se utiliza el patrón de diseño **Singleton**, que garantiza que todas las pantallas trabajen sobre una única instancia compartida.

## 2. Objetivo

El objetivo principal es implementar un catálogo centralizado que permita:

- Agregar libros con sus respectivos datos.
- Actualizar la cantidad de ejemplares disponibles.
- Consultar todos los libros registrados.
- Buscar libros por título o autor.
- Validar los datos antes de incorporarlos o modificarlos.
- Proteger la colección para evitar modificaciones externas.
- Garantizar que todas las pantallas utilicen el mismo catálogo.

## 3. Patrón de diseño utilizado: Singleton

Se utiliza el patrón **Singleton** para asegurar que la clase `CatalogoLibros` tenga una única instancia compartida por las diferentes pantallas del sistema.

La clase cuenta con:

- Un atributo privado y estático llamado `instancia`, que almacena el único objeto creado.
- Un constructor privado, que impide crear instancias desde otras clases.
- Un método público y estático llamado `obtenerInstancia()`, que crea el catálogo si todavía no existe y devuelve siempre el mismo objeto.

De esta manera, cuando el personal agrega o modifica un libro, los cambios quedan disponibles para la pantalla de consulta sin necesidad de crear otro catálogo.

## 4. Estructura del proyecto

El proyecto está compuesto por las siguientes clases:

- **CatalogoLibros.java:** administra la colección de libros. Permite agregar, actualizar, buscar y listar libros, además de validar los datos ingresados.

- **Libro.java:** representa cada libro del catálogo. Almacena su código, título, autor y cantidad de ejemplares. También cuenta con un método para mostrar sus datos en formato de texto.

- **PantallaPersonal.java:** representa la pantalla utilizada por el personal de la biblioteca. Permite agregar libros y actualizar la cantidad de ejemplares.

- **PantallaConsulta.java:** representa la pantalla de consulta. Permite mostrar el catálogo completo y buscar libros por título o autor.

- **Ejercicio_13.java:** contiene el método principal `main()`, desde donde se ejecutan las pruebas del sistema.

## 5. Funcionamiento del sistema

Al iniciar el programa, se crean dos objetos: `PantallaPersonal` y `PantallaConsulta`.

Ambas clases obtienen la instancia de `CatalogoLibros` mediante el método `obtenerInstancia()`.

Desde la pantalla del personal se pueden agregar libros indicando:

- Código identificador.
- Título.
- Autor.
- Cantidad de ejemplares.

También se puede actualizar la cantidad de ejemplares de un libro utilizando su código.

Desde la pantalla de consulta se puede visualizar el catálogo completo o realizar búsquedas utilizando una palabra relacionada con el título o el autor.

Las búsquedas no distinguen entre mayúsculas y minúsculas y permiten encontrar coincidencias parciales.

## 6. Validaciones y protección de datos

El sistema incorpora diferentes validaciones para mantener la integridad del catálogo:

- No permite agregar libros con códigos vacíos o nulos.
- No permite registrar códigos que ya existen.
- No permite agregar libros con títulos vacíos o nulos.
- No permite registrar cantidades negativas.
- No permite actualizar ejemplares de libros que no existen.
- No permite actualizar cantidades con valores negativos.

Además, la colección interna se mantiene privada.

Los métodos `listarLibros()` y `buscar()` devuelven listas que no pueden modificarse desde afuera. Esto evita que una pantalla pueda agregar o eliminar libros directamente sin pasar por los controles del catálogo.

La clase `Libro` también utiliza atributos privados y finales, por lo que sus datos no pueden modificarse después de crear cada objeto.

## 7. Pruebas realizadas

Desde la clase `Ejercicio_13` se realizan las siguientes pruebas:

1. **Catálogo inicial:** se consulta el catálogo antes de agregar libros.

2. **Registro de libros:** el personal agrega tres libros: *Rayuela*, *Don Quijote de la Mancha* y *Orgullo y prejuicio*. Luego se consulta el catálogo desde la otra pantalla para comprobar que los nuevos registros están disponibles.

3. **Búsqueda de libros:** se realizan búsquedas utilizando palabras de los títulos y el apellido de un autor, como "orgullo", "Austen" y "quijote".

4. **Actualización de ejemplares:** se modifica la cantidad disponible de *Don Quijote de la Mancha* y se comprueba el cambio desde la pantalla de consulta.

5. **Validación de datos:** se intenta agregar un código repetido, un título vacío y una cantidad negativa. También se intenta actualizar un libro inexistente y asignar una cantidad negativa. Todas estas operaciones son rechazadas.

6. **Protección de la colección:** se intenta eliminar y agregar libros directamente desde la lista obtenida mediante `listarLibros()`. Ambas operaciones son rechazadas.

7. **Verificación del Singleton:** se comparan las referencias utilizadas por las dos pantallas para comprobar que ambas trabajan con el mismo catálogo.

## 8. Resultado esperado

Al ejecutar el programa, se observa que el personal puede agregar libros y actualizar sus ejemplares, mientras que la pantalla de consulta refleja automáticamente los cambios realizados.

También se comprueba que las búsquedas funcionan por título o autor, que los datos inválidos son rechazados y que la colección no puede modificarse directamente desde las pantallas.

Finalmente, se verifica que ambas pantallas utilizan una única instancia de `CatalogoLibros`.

## 9. Conclusión

La implementación del patrón Singleton permite centralizar la administración del catálogo de libros de una biblioteca.

De esta manera, se evita la duplicación de información y se garantiza que las diferentes pantallas trabajen con los mismos datos actualizados.

Además, las validaciones y la protección de la colección ayudan a mantener la integridad de la información almacenada.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.03](Compilado.2.E2.03.png)