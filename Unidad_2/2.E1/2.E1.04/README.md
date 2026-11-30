# Ejercicio 2.E1.04 – Servicio de Caché en Memoria

## 1. Descripción

Este ejercicio implementa el patrón de diseño **Singleton**, que permite garantizar que una clase tenga una única instancia y que todos los módulos de una aplicación puedan acceder al mismo objeto.

El problema planteado consiste en una plataforma web que necesita almacenar temporalmente perfiles de usuarios para evitar consultar repetidamente al servidor. Para ello, se utiliza una caché en memoria compartida por los distintos módulos del sistema.

## 2. Objetivo

Implementar una caché en memoria mediante el patrón Singleton, permitiendo guardar, consultar, actualizar y eliminar datos, asegurando que todos los módulos trabajen sobre la misma instancia.

## 3. Estructura del proyecto

| Clase | Responsabilidad |
|---|---|
| `CacheServicio` | Administra la caché, almacena los datos y garantiza que exista una única instancia. |
| `ModuloPerfiles` | Se encarga de guardar los perfiles de los usuarios en la caché. |
| `ModuloSesiones` | Consulta la caché para recuperar los perfiles al iniciar una sesión. |
| `Main` | Ejecuta las pruebas y demuestra el funcionamiento del patrón Singleton. |

## 4. Funcionamiento

Al ejecutar el programa, se realizan las siguientes operaciones:

1. Se solicita por primera vez la instancia de `CacheServicio`, lo que provoca la creación de la caché en memoria.
2. El módulo de perfiles guarda dos usuarios con sus respectivos datos.
3. Se intenta guardar nuevamente un usuario con una clave que ya existe. El sistema rechaza la operación para evitar sobrescribir los datos.
4. El módulo de sesiones consulta la misma caché y recupera el perfil de un usuario. También intenta buscar uno que no está registrado.
5. Se verifica la existencia de distintas claves mediante el método `existe()`.
6. Se actualizan los datos de un usuario existente y se intenta actualizar otro que no está registrado.
7. Se elimina un usuario y luego se intenta eliminarlo nuevamente para comprobar la validación.
8. Finalmente, se obtienen dos referencias a la caché y se comprueba mediante el operador `==` que ambas corresponden al mismo objeto.

## 5. Patrón de diseño aplicado: Singleton

La clase `CacheServicio` implementa el patrón Singleton mediante los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia de la clase. Inicialmente tiene el valor `null`.
- **Constructor privado:** impide que otras clases puedan crear instancias directamente utilizando `new`.
- **Método `obtenerInstancia()`:** crea la caché la primera vez que se solicita y devuelve siempre la misma instancia en las siguientes llamadas.
- **Inicialización diferida:** la caché se crea únicamente cuando algún módulo la necesita por primera vez.
- **Sincronización (`synchronized`):** protege los métodos de acceso y modificación de los datos frente a posibles operaciones simultáneas.

## 6. Operaciones de la caché

La clase `CacheServicio` utiliza un `HashMap` para almacenar los datos mediante una clave y un valor.

Entre sus principales métodos se encuentran:

- `guardar()`: agrega un nuevo elemento, siempre que la clave sea válida y no exista previamente.
- `obtener()`: recupera el valor asociado a una clave.
- `actualizar()`: modifica los datos de una clave existente.
- `eliminar()`: elimina un elemento de la caché.
- `existe()`: comprueba si una clave está registrada.
- `cantidadElementos()`: devuelve la cantidad de elementos almacenados.
- `mostrarContenido()`: muestra los datos que contiene la caché.

Además, el método privado `claveValida()` evita almacenar claves nulas o vacías.

## 7. Conceptos aplicados

- Patrón de diseño Singleton.
- Atributos y métodos estáticos.
- Constructor privado.
- Inicialización diferida.
- Encapsulamiento.
- Colecciones mediante `HashMap`.
- Operaciones de almacenamiento y consulta de datos.
- Sincronización de métodos.

## 8. Ejecución

El proyecto puede ejecutarse desde IntelliJ IDEA abriendo la clase `Main` y seleccionando la opción **Run**.

## 9. Resultado esperado

Al finalizar la ejecución, se puede observar cómo los distintos módulos comparten la misma caché, realizan operaciones sobre los datos almacenados y comprueban que no se crean instancias duplicadas.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.04](Compilado.2.E1.04.png)