# Ejercicio 3: Registro de Eventos (Logger) Básico

## 1. Objetivo del ejercicio

El objetivo de este ejercicio es comprender y aplicar el patrón de diseño **Singleton** mediante la implementación de un sistema de registro de eventos, conocido como Logger.

Se busca centralizar el registro de mensajes de una aplicación para que todos sus módulos utilicen un único objeto encargado de guardar información sobre eventos, advertencias y errores.

## 2. Planteamiento del problema

En una aplicación pueden ocurrir diferentes eventos que necesitan registrarse, como por ejemplo:

- El inicio de la aplicación.
- El inicio de sesión de un usuario.
- La realización de un pago.
- Una operación que requiere una advertencia.
- Un error durante la ejecución.

Si cada módulo de la aplicación tuviera su propio sistema de registro, podrían generarse problemas al intentar escribir simultáneamente en un mismo archivo.

Además, sería más difícil mantener un registro organizado y centralizado de todos los acontecimientos.

Por este motivo, se necesita un único objeto encargado de recibir los mensajes de los diferentes módulos y almacenarlos en un archivo de texto.

## 3. Solución propuesta: Patrón Singleton

Para resolver el problema se utiliza el patrón de diseño **Singleton**.

Este patrón garantiza que una clase tenga una única instancia y proporciona un método para acceder a ella desde cualquier parte del programa.

En este ejercicio, el patrón se implementa en la clase `Logger`.

Sus características principales son:

- **Atributo estático `instancia`:** almacena la única instancia del Logger.
- **Constructor privado:** impide que otras clases creen objetos directamente utilizando `new`.
- **Método `obtenerInstancia()`:** crea el objeto cuando se solicita por primera vez y devuelve siempre la misma instancia en las siguientes llamadas.

De esta manera, tanto el módulo de usuarios como el módulo de pagos pueden registrar sus mensajes utilizando el mismo Logger.

## 4. Estructura del ejercicio

El ejercicio está compuesto por cuatro clases Java, cada una ubicada en su propio archivo dentro de la carpeta `src`.

### 4.1. Ejercicio_3.java

Es la clase principal del programa y contiene el método `main()`, desde donde comienza la ejecución.

Se encarga de:

- Eliminar el archivo `registro.log` anterior, si existe, para comenzar con un registro limpio.
- Obtener la instancia del Logger.
- Registrar un mensaje informativo sobre el inicio de la aplicación.
- Crear los módulos de usuarios y pagos.
- Solicitar a los módulos que registren diferentes eventos.
- Obtener dos referencias del Logger y compararlas para comprobar que apuntan al mismo objeto.
- Registrar un último mensaje indicando que la aplicación finalizó.
- Leer el contenido del archivo `registro.log` y mostrarlo por consola.

También contiene el método `mostrarArchivo()`, encargado de leer el archivo línea por línea y mostrar su contenido.

### 4.2. Logger.java

Es la clase encargada de implementar el patrón Singleton y administrar el registro de eventos.

Contiene los siguientes atributos:

- **instancia:** atributo estático que almacena la única instancia de la clase. Inicialmente tiene el valor `null`.
- **archivoLog:** almacena el nombre del archivo donde se guardan los mensajes. En este ejercicio se utiliza `registro.log`.

También contiene los siguientes métodos:

- **Constructor privado:** inicializa el nombre del archivo de registro e impide que otras clases creen instancias directamente.
- **obtenerInstancia():** comprueba si ya existe una instancia. Si no existe, la crea; de lo contrario, devuelve la que ya está creada.
- **info(String mensaje):** registra un mensaje de tipo informativo (`INFO`).
- **warning(String mensaje):** registra una advertencia (`WARNING`).
- **error(String mensaje):** registra un mensaje de error (`ERROR`).
- **registrar(String nivel, String mensaje):** construye el mensaje completo, agrega la fecha y hora, lo muestra por consola y lo guarda en el archivo.

El método `registrar()` utiliza `synchronized` para evitar que dos hilos ejecuten simultáneamente la escritura en el archivo.

Para generar la fecha y hora se utilizan las clases `LocalDateTime` y `DateTimeFormatter`.

Además, utiliza `FileWriter` en modo de agregado (`true`), lo que permite incorporar nuevos mensajes al final del archivo sin borrar los anteriores.

### 4.3. ModuloUsuarios.java

Representa un módulo de la aplicación encargado de gestionar acciones relacionadas con los usuarios.

Contiene el método `iniciarSesion(String usuario)`, que recibe el nombre de un usuario y registra un mensaje informando que inició sesión.

Para hacerlo:

1. Solicita la instancia del Logger mediante `obtenerInstancia()`.
2. Llama al método `info()`.
3. Envía un mensaje con el nombre del usuario que inició sesión.

### 4.4. ModuloPagos.java

Representa un módulo encargado de gestionar operaciones relacionadas con los pagos.

Contiene el método `realizarPago(int monto)`, que recibe un importe y determina qué tipo de mensaje debe registrar.

Su funcionamiento es el siguiente:

- Si el monto es mayor a 10000, registra una advertencia utilizando `warning()`.
- Si el monto es mayor a 0 y menor o igual a 10000, registra un mensaje informativo utilizando `info()`.
- Si el monto es menor o igual a 0, registra un error utilizando `error()`.

Al igual que el módulo de usuarios, solicita la instancia compartida del Logger mediante `obtenerInstancia()`.

## 5. Archivo de registro: registro.log

El programa utiliza un archivo de texto llamado `registro.log` para almacenar los eventos registrados.

Cada mensaje se guarda con el siguiente formato:

```text
[fecha y hora] [nivel] mensaje
```

Los niveles utilizados son:

- **INFO:** identifica mensajes informativos sobre el funcionamiento de la aplicación.
- **WARNING:** indica situaciones que requieren atención.
- **ERROR:** identifica situaciones incorrectas o errores producidos durante las operaciones.

La fecha y hora se generan automáticamente cada vez que se registra un mensaje.

## 6. Funcionamiento del programa

La ejecución comienza en el método `main()` de la clase `Ejercicio_3.java`.

El programa realiza las siguientes comprobaciones:

### Paso 1: Preparar el archivo de registro

Se crea un objeto `File` que representa el archivo `registro.log`.

Luego se utiliza el método `delete()` para eliminar el archivo anterior, si existe.

Esto permite comenzar la ejecución con un registro limpio.

### Paso 2: Registrar un mensaje desde el Main

Se obtiene la instancia del Logger mediante `obtenerInstancia()`.

Luego se utiliza el método `info()` para registrar el mensaje de inicio de la aplicación.

### Paso 3: Registrar eventos desde diferentes módulos

Se crean los objetos `ModuloUsuarios` y `ModuloPagos`.

A continuación, se realizan diferentes operaciones:

- El módulo de usuarios registra el inicio de sesión.
- El módulo de pagos registra un pago de $5000.
- Se registra una advertencia por un pago de $15000.
- Se registra un error por un monto inválido de -200.

Cada módulo utiliza la misma instancia del Logger para guardar sus mensajes.

### Paso 4: Verificar que existe una única instancia

Se obtienen dos referencias del Logger:

- `logger1`
- `logger2`

Luego se comparan mediante el operador `==` para comprobar si ambas apuntan al mismo objeto en memoria.

### Paso 5: Registrar la finalización de la aplicación

Se utiliza nuevamente el método `info()` para registrar el mensaje de finalización.

### Paso 6: Mostrar el contenido del archivo

Finalmente, se llama al método `mostrarArchivo()`.

Este método abre el archivo `registro.log`, lee su contenido línea por línea y muestra todos los mensajes almacenados por pantalla.

De esta manera, se puede comprobar que los mensajes enviados desde los diferentes módulos quedaron guardados correctamente.

## 7. Resultado esperado

Al ejecutar el programa, se espera observar:

1. La preparación del archivo de registro.
2. El mensaje de inicio de la aplicación.
3. El registro del inicio de sesión del usuario.
4. El registro de un pago realizado correctamente.
5. Una advertencia por un pago de monto elevado.
6. Un error por un monto inválido.
7. La confirmación de que las referencias del Logger apuntan al mismo objeto.
8. El mensaje de finalización de la aplicación.
9. El contenido del archivo `registro.log`.

Los mensajes aparecen en consola y también quedan almacenados en el archivo de registro.

## 8. Conceptos aplicados

En este ejercicio se trabajan los siguientes conceptos:

- **Singleton:** patrón de diseño que permite garantizar una única instancia de una clase.
- **Constructor privado:** impide la creación directa de objetos desde otras clases.
- **Atributo estático:** permite almacenar una referencia compartida por toda la clase.
- **Encapsulamiento:** permite controlar el acceso a los atributos y métodos de la clase.
- **Sincronización (`synchronized`):** controla el acceso concurrente a determinados métodos.
- **Manejo de archivos:** permite escribir y leer información almacenada en un archivo de texto.
- **Registro de eventos (Logger):** permite almacenar información sobre las actividades de una aplicación.
- **Manejo de fecha y hora:** permite identificar cuándo ocurrió cada evento.

## 9. Cómo ejecutar el ejercicio en IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Abrir la carpeta correspondiente al ejercicio `2.E1.03`.
3. Verificar que los archivos Java estén dentro de la carpeta `src`.
4. Abrir el archivo `Ejercicio_3.java`.
5. Buscar el método `main()`.
6. Presionar el botón verde de ejecución que aparece junto al método.

La ejecución comenzará desde la clase principal y se utilizarán las demás clases según corresponda.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3](Compilado.2.E1.03.png)