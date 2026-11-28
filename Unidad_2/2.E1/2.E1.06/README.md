# Ejercicio 6: Gestor de Temas y Apariencia Visual

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_6.java` — clase principal con el método `main`.
- `GestorTemas.java`.
- `VistaPrincipal.java`.
- `VistaPerfil.java`.
- `VistaConfiguracion.java`.

## Descripción y funcionamiento

Problema:

Una aplicación permite cambiar entre el tema claro y el tema oscuro. Todas las vistas de la aplicación tienen que mostrar los mismos colores y actualizarse cuando el usuario cambia la preferencia.

Solución:

Se usa el patrón Singleton en la clase GestorTemas: existe un único gestor que guarda el tema actual y sus colores. Todas las vistas le piden los datos a ese mismo objeto, por eso el estado visual no se divide entre vistas y cuando el usuario cambia el tema, todas muestran los colores nuevos.

Qué hace el programa:

- Muestra el tema inicial (Claro) y los colores que usa cada vista.
- Desde la vista de Configuración se cambia a tema Oscuro y se comprueba que las tres vistas muestran los colores nuevos.
- Alterna entre claro y oscuro con alternarTema().
- Intenta poner un tema que no existe (Azul) y comprueba que no se acepta.
- Compara dos referencias con == para comprobar que es el mismo objeto y muestra cuántos cambios de tema se hicieron.

Explicación de la clase:

+ instancia: atributo estático que guarda el único gestor. Empieza en null.
+ temaActual, colorFondo y colorTexto: atributos privados que guardan el estado visual. No se pueden modificar desde afuera.
+ Constructor privado: impide crear objetos con new desde otras clases. Al crearse deja el tema en Claro.
+ obtenerInstancia(): crea el gestor la primera vez y después devuelve siempre el mismo.
+ cambiarTema(): cambia el tema, pero solo acepta "Claro" u "Oscuro". Cualquier otro valor se rechaza.
+ alternarTema(): pasa de claro a oscuro, o de oscuro a claro.
+ getTemaActual(), getColorFondo() y getColorTexto(): permiten consultar el estado desde cualquier vista.
+ aplicarColores(): método privado y único lugar donde se modifican los colores, por eso solo se pueden cambiar con métodos controlados de la clase.
+ synchronized: los métodos están sincronizados para que dos hilos no cambien el tema al mismo tiempo.
+ VistaPrincipal, VistaPerfil y VistaConfiguracion: piden el gestor con obtenerInstancia() y consultan los colores, pero nunca lo crean.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_6.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
