# Ejercicio 1: Configuración Inicial de la Aplicación

## 1. Objetivo del ejercicio

El objetivo de este ejercicio es comprender e implementar el patrón de diseño **Singleton**, utilizando como ejemplo un administrador centralizado de configuraciones para una aplicación.

Se busca garantizar que exista una única instancia encargada de leer y administrar las propiedades de configuración, permitiendo que distintos componentes de la aplicación accedan a los mismos datos sin necesidad de crear sus propios administradores.

Además, se comprueba que la creación de esa instancia sea segura cuando se trabaja con varios hilos.

## 2. Planteamiento del problema

Una aplicación está formada por diferentes componentes que necesitan consultar información de configuración para funcionar correctamente.

Por ejemplo:

- El componente de base de datos necesita conocer la URL de conexión y el nombre del usuario.
- El componente de correo necesita conocer la dirección del servidor SMTP.
- Otros módulos pueden necesitar consultar el nombre de la aplicación u otras propiedades.

Si cada componente creara su propio administrador de configuración, se podrían presentar algunos inconvenientes:

- El archivo de configuración se leería varias veces.
- Se utilizarían recursos innecesarios de entrada y salida.
- Podrían existir diferentes valores de configuración en distintas partes de la aplicación.
- Sería más difícil mantener y actualizar la configuración de manera centralizada.

Para evitar estos problemas, se implementa el patrón Singleton.

## 3. Solución propuesta: patrón Singleton

El patrón Singleton permite garantizar que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

En este ejercicio, la clase `ConfigurationManager` es la encargada de administrar las propiedades de configuración.

Para implementar este patrón se utilizan los siguientes elementos:

- **Atributo estático privado:** almacena la única instancia de la clase.
- **Constructor privado:** impide que otras clases puedan crear instancias utilizando `new`.
- **Método estático `obtenerInstancia()`:** permite acceder a la instancia única. Si todavía no existe, la crea; de lo contrario, devuelve la que ya estaba creada.
- **Sincronización:** el método `obtenerInstancia()` utiliza `synchronized` para evitar que varios hilos creen instancias diferentes al mismo tiempo.

La instancia se crea cuando se solicita por primera vez, por lo que se utiliza una inicialización diferida.

## 4. Estructura del ejercicio

El ejercicio está compuesto por cuatro clases Java:

### `Ejercicio_1.java`

Es la clase principal y contiene el método `main()`.

Se encarga de ejecutar las diferentes pruebas del ejercicio:

1. Obtiene la instancia del administrador de configuración.
2. Carga el archivo de propiedades.
3. Crea los componentes de base de datos y correo.
4. Comprueba que las distintas referencias apuntan al mismo objeto.
5. Verifica que una segunda llamada a `cargar()` no vuelva a leer el archivo.
6. Consulta una propiedad inexistente, primero sin valor por defecto y después utilizando uno.
7. Ejecuta una prueba con diez hilos para comprobar que todos obtienen la misma instancia.
8. Finaliza mostrando que el constructor privado impide crear objetos desde otras clases.

### `ConfigurationManager.java`

Es la clase que implementa el patrón Singleton y administra las propiedades de configuración.

Sus principales atributos son:

- `instancia`: atributo estático que almacena la única instancia de la clase.
- `propiedades`: objeto de tipo `Properties` que almacena las configuraciones leídas desde el archivo.
- `cargado`: variable que indica si el archivo ya fue cargado.

Sus principales métodos son:

- `obtenerInstancia()`: devuelve la única instancia de `ConfigurationManager`. Si todavía no existe, la crea.
- `cargar(String rutaArchivo)`: carga las propiedades desde el archivo indicado. Si el archivo ya fue cargado, no vuelve a realizar la operación.
- `obtener(String clave)`: devuelve el valor asociado a una propiedad. Si la clave no existe, devuelve `null`.
- `obtener(String clave, String valorPorDefecto)`: permite consultar una propiedad indicando un valor alternativo para el caso de que no exista.
- `verificarCarga()`: comprueba que las propiedades hayan sido cargadas antes de permitir su consulta.
- `crearArchivoPorDefecto(File archivo)`: crea un archivo de configuración con valores iniciales cuando el archivo indicado no existe.

El constructor es privado y prepara el objeto `Properties`, dejando la variable `cargado` inicialmente en `false`.

### `ComponenteBaseDatos.java`

Representa un componente de la aplicación encargado de conectarse a una base de datos.

Su método `conectar()` obtiene la instancia compartida de `ConfigurationManager` y consulta las propiedades:

- `db.url`: dirección de la base de datos.
- `db.user`: nombre del usuario.

Luego muestra en consola los datos que utilizaría para establecer la conexión.

No crea su propio administrador de configuración, sino que utiliza el existente.

### `ComponenteCorreo.java`

Representa el componente encargado del envío de correos electrónicos.

Su método `enviar()` obtiene la misma instancia de `ConfigurationManager` y consulta la propiedad:

- `mail.host`: dirección del servidor de correo.

Si esa propiedad no existe, utiliza `localhost` como valor por defecto.

Al igual que el componente de base de datos, no crea una instancia propia.

## 5. Archivo de configuración

El programa utiliza un archivo llamado `config.properties`, donde se almacenan las propiedades de la aplicación.

Si el archivo no existe, la clase `ConfigurationManager` lo crea automáticamente con los siguientes valores:

```properties
db.url=jdbc:mysql://localhost:3306/miapp
db.user=admin
mail.host=smtp.ejemplo.com
app.nombre=MiAplicacion
```

Este archivo permite mantener los valores de configuración separados del código fuente.

La lectura se realiza mediante la clase `Properties` de Java.

## 6. Funcionamiento del programa

Al ejecutar el método `main()`, se realizan siete pruebas:

**1. Carga inicial de la configuración**

Se solicita por primera vez la instancia de `ConfigurationManager` y se carga el archivo `config.properties`.

Si el archivo no existe, se crea automáticamente con los valores por defecto.

**2. Consulta de parámetros desde distintos componentes**

Se crean los objetos `ComponenteBaseDatos` y `ComponenteCorreo`.

Ambos solicitan la configuración mediante `obtenerInstancia()` y consultan los valores que necesitan.

**3. Verificación de instancia única**

Se obtienen dos referencias diferentes al administrador de configuración.

Se comparan mediante el operador `==` para comprobar si apuntan al mismo objeto en memoria.

El resultado esperado es `true`.

**4. Segunda carga del archivo**

Se vuelve a llamar al método `cargar()`.

Como la configuración ya fue cargada, la operación se ignora y no se vuelve a leer el archivo.

**5. Consulta de una clave inexistente**

Se intenta obtener una propiedad que no existe.

Primero se consulta sin proporcionar un valor por defecto, por lo que el resultado es `null`.

Después se realiza la misma consulta indicando `N/A` como valor alternativo.

**6. Prueba con varios hilos**

Se crean diez hilos que solicitan simultáneamente la instancia de `ConfigurationManager`.

Cada hilo almacena la referencia obtenida en una posición de un arreglo.

Luego se comparan todas las referencias para comprobar que los diez hilos recibieron el mismo objeto.

Esto permite verificar que el método sincronizado `obtenerInstancia()` protege la creación de la instancia única frente a accesos concurrentes.

**7. Constructor privado**

Se muestra un mensaje que recuerda que no es posible crear una instancia de `ConfigurationManager` desde otra clase utilizando el operador `new`, debido a que su constructor es privado.

## 7. Resultado esperado

Al ejecutar el programa, se deben observar los distintos pasos de las pruebas en la consola.

Entre los resultados más importantes se espera comprobar que:

- Los dos componentes pueden consultar la configuración compartida.
- Las referencias obtenidas apuntan al mismo objeto.
- La segunda llamada a `cargar()` no vuelve a leer el archivo.
- Una propiedad inexistente devuelve `null` o el valor por defecto indicado.
- Los diez hilos obtienen la misma instancia.
- El constructor privado impide crear instancias desde otras clases.

La prueba con hilos debe finalizar mostrando:

`Resultado: CORRECTO (todos obtuvieron la misma instancia)`

## 8. Conceptos y conocimientos aplicados

En este ejercicio se trabajan los siguientes conceptos:

- Patrón de diseño Singleton.
- Atributos y métodos estáticos.
- Encapsulamiento.
- Constructor privado.
- Inicialización diferida.
- Sincronización mediante `synchronized`.
- Manejo de archivos.
- Lectura y escritura de propiedades con `Properties`.
- Excepciones mediante `try-catch`.
- Programación concurrente con `Thread`.
- Comparación de referencias mediante el operador `==`.

## 9. Cómo ejecutar el ejercicio en IntelliJ IDEA

1. Abrir la carpeta `2.E1.01` como proyecto Java en IntelliJ IDEA.
2. Verificar que los cuatro archivos `.java` estén dentro de la carpeta `src`.
3. Abrir el archivo `Ejercicio_1.java`.
4. Ejecutar el método `main()` utilizando el botón verde que aparece junto a su declaración.
5. Observar los resultados en la consola.

El archivo `config.properties` se crea automáticamente si no existe. Su ubicación depende del directorio de trabajo configurado para la ejecución del programa.

## 10. Captura de ejecución

A continuación, se muestra la captura del programa ejecutándose en consola:

![Ejecución del Ejercicio 1](Compilado.2.E1.01.png)