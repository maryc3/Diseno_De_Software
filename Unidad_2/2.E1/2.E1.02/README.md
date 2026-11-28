# Ejercicio 2: Gestor de Conexiones a Base de Datos Simple

## 1. Objetivo del ejercicio

El objetivo de este ejercicio es comprender y aplicar el patrón de diseño **Singleton**, utilizando un gestor centralizado para controlar el acceso a una conexión con una base de datos.

Se busca evitar que diferentes módulos de una aplicación creen y administren conexiones independientes, permitiendo que todos utilicen un único objeto encargado de gestionar la conexión.

## 2. Planteamiento del problema

En una aplicación que trabaja con una base de datos, diferentes módulos pueden necesitar realizar operaciones, como consultar información, insertar registros o actualizar datos.

Si cada módulo administra su propia conexión, pueden generarse problemas:

- Se crean varias conexiones innecesariamente.
- Se consumen más recursos del sistema.
- Se dificulta el control del estado de las conexiones.
- Los distintos módulos pueden trabajar con conexiones diferentes.

Para evitar estos inconvenientes, se necesita un gestor centralizado que controle una única conexión y permita que todos los módulos utilicen el mismo objeto.

## 3. Solución propuesta: Patrón Singleton

Para resolver el problema se utiliza el patrón de diseño **Singleton**.

Este patrón permite garantizar que una clase tenga una única instancia y proporciona un método para acceder a ella desde cualquier parte del programa.

En este ejercicio, el patrón se implementa en la clase `GestorConexion`.

Sus características principales son:

- **Atributo estático `instancia`:** almacena la única instancia del gestor.
- **Constructor privado:** impide crear objetos de esta clase utilizando `new` desde otras clases.
- **Método `obtenerInstancia()`:** crea el objeto si todavía no existe y devuelve siempre la misma instancia.

De esta manera, los módulos de clientes y productos pueden utilizar el gestor sin necesidad de crear uno nuevo.

> Importante: en este ejercicio se utiliza una implementación básica de Singleton. El método `obtenerInstancia()` no está sincronizado, por lo que no garantiza la creación de una única instancia si varios hilos intentan acceder simultáneamente por primera vez.

## 4. Estructura del ejercicio

El ejercicio está compuesto por cuatro clases Java, cada una ubicada en su propio archivo dentro de la carpeta `src`.

### 4.1. Ejercicio_2.java

Es la clase principal del programa y contiene el método `main()`, desde donde comienza la ejecución.

Se encarga de:

- Obtener la instancia del gestor de conexiones.
- Abrir la conexión.
- Crear los módulos de clientes y productos.
- Solicitar a los módulos que realicen sus operaciones.
- Comparar dos referencias para comprobar que apuntan al mismo objeto.
- Intentar abrir nuevamente la conexión.
- Consultar el estado de la conexión.
- Cerrar la conexión y comprobar qué sucede cuando un módulo intenta utilizarla después del cierre.

### 4.2. GestorConexion.java

Es la clase encargada de implementar el patrón Singleton y administrar el estado de la conexión.

Contiene los siguientes atributos:

- `instancia`: atributo estático que almacena la única instancia de la clase. Inicialmente tiene el valor `null`.
- `conectada`: atributo booleano que indica si la conexión está abierta (`true`) o cerrada (`false`).

También contiene los siguientes métodos:

- **Constructor privado:** inicializa el atributo `conectada` en `false` e impide que otras clases creen instancias directamente.
- **obtenerInstancia():** comprueba si ya existe una instancia. Si no existe, la crea; de lo contrario, devuelve la que ya está creada.
- **abrirConexion():** abre la conexión si está cerrada. Si ya está abierta, informa que se continúa utilizando la misma.
- **cerrarConexion():** cambia el estado de la conexión a cerrada. Si ya estaba cerrada, informa que no hay ninguna conexión abierta.
- **ejecutarConsulta(String consulta):** simula la ejecución de una consulta SQL. Solo permite realizarla cuando la conexión está abierta.
- **ejecutarActualizacion(String actualizacion):** simula una operación de actualización, como `INSERT`, `UPDATE` o `DELETE`. También verifica que la conexión esté abierta.
- **getEstado():** devuelve el estado de la conexión en forma de texto: `CONECTADA` o `CERRADA`.

### 4.3. ModuloClientes.java

Representa un módulo de la aplicación encargado de trabajar con la información de los clientes.

Su método `mostrarClientes()`:

1. Solicita la instancia del gestor mediante `obtenerInstancia()`.
2. Utiliza el método `ejecutarConsulta()`.
3. Envía una consulta SQL para obtener los registros de la tabla `clientes`.

La consulta utilizada es:

```sql
SELECT * FROM clientes
```

Este módulo no crea su propio gestor, sino que utiliza la instancia compartida.

### 4.4. ModuloProductos.java

Representa otro módulo de la aplicación, encargado de realizar operaciones relacionadas con los productos.

Su método `cambiarPrecio()`:

1. Solicita la instancia del gestor mediante `obtenerInstancia()`.
2. Utiliza el método `ejecutarActualizacion()`.
3. Envía una instrucción SQL para modificar el precio de un producto.

La instrucción utilizada es:

```sql
UPDATE productos SET precio = 1500 WHERE id = 7
```

Al igual que el módulo de clientes, utiliza el mismo gestor centralizado.

## 5. Funcionamiento del programa

La ejecución comienza en el método `main()` de la clase `Ejercicio_2.java`.

El programa realiza las siguientes comprobaciones:

### Paso 1: Abrir la conexión

Se solicita la instancia del gestor utilizando `obtenerInstancia()` y luego se llama al método `abrirConexion()`.

Como la conexión inicialmente está cerrada, el método cambia su estado a `true` e informa que se abrió correctamente.

### Paso 2: Utilizar la misma conexión desde diferentes módulos

Se crean los objetos `ModuloClientes` y `ModuloProductos`.

Cada módulo solicita la instancia del gestor y realiza su operación correspondiente:

- El módulo de clientes ejecuta una consulta.
- El módulo de productos ejecuta una actualización.

Ambos utilizan el mismo objeto `GestorConexion`.

### Paso 3: Verificar que existe una única instancia

Se obtienen dos referencias:

- `gestor1`
- `gestor2`

Luego se comparan mediante el operador `==`.

Este operador permite comprobar si ambas referencias apuntan al mismo objeto en memoria.

Si son iguales, se muestra el mensaje:

```text
gestor1 y gestor2 son el mismo objeto
```

### Paso 4: Intentar abrir nuevamente la conexión

Se llama otra vez al método `abrirConexion()`.

Como la conexión ya se encuentra abierta, no se crea otra conexión. El programa informa que se continúa utilizando la misma.

### Paso 5: Consultar y cerrar la conexión

Primero se consulta el estado mediante `getEstado()`.

Después se llama a `cerrarConexion()`, que cambia el estado de la conexión a `false`.

Se vuelve a consultar el estado para comprobar que ahora está cerrada.

Finalmente, el módulo de clientes intenta realizar otra consulta. Como la conexión está cerrada, el gestor impide la operación y muestra un mensaje de advertencia.

## 6. Simulación de la conexión

Es importante aclarar que este ejercicio no establece una conexión real con una base de datos.

Tampoco ejecuta realmente las instrucciones SQL.

Los métodos `ejecutarConsulta()` y `ejecutarActualizacion()` únicamente muestran mensajes en consola para representar las operaciones.

El propósito es concentrarse en comprender cómo funciona el patrón Singleton y cómo diferentes módulos pueden compartir un único gestor.

## 7. Resultado esperado

Al ejecutar el programa, se espera observar:

1. La apertura de la conexión.
2. La consulta realizada por el módulo de clientes.
3. La actualización realizada por el módulo de productos.
4. La confirmación de que `gestor1` y `gestor2` son el mismo objeto.
5. El aviso de que la conexión ya estaba abierta.
6. El estado de la conexión antes y después de cerrarla.
7. El impedimento de realizar una consulta cuando la conexión está cerrada.
8. El mensaje de finalización del programa.

## 8. Conceptos aplicados

En este ejercicio se trabajan los siguientes conceptos:

- **Singleton:** patrón de diseño que permite tener una única instancia de una clase.
- **Constructor privado:** restringe la creación de objetos desde otras clases.
- **Atributo estático:** permite almacenar una referencia compartida por toda la clase.
- **Encapsulamiento:** permite controlar el acceso al estado interno del gestor.
- **Referencias a objetos:** permiten comprobar cuándo diferentes variables apuntan al mismo objeto.
- **Operador `==`:** compara si dos referencias apuntan al mismo objeto.
- **Modularidad:** permite separar las responsabilidades de cada parte del programa.

## 9. Cómo ejecutar el ejercicio en IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Abrir la carpeta correspondiente al ejercicio `2.E1.02`.
3. Verificar que los cuatro archivos Java estén dentro de la carpeta `src`.
4. Abrir el archivo `Ejercicio_2.java`.
5. Buscar el método `main()`.
6. Presionar el botón verde de ejecución que aparece junto al método.

La ejecución comenzará desde la clase principal y se utilizarán las demás clases según corresponda.

## 10. Captura de ejecución

A continuación, se deja el espacio para incorporar la captura que muestra el resultado del ejercicio ejecutado en consola.

![Compilación y ejecución del Ejercicio 2](Compilado.2.E1.02.png)