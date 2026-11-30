# Ejercicio 2.E2.01: Configuración centralizada de una biblioteca

## 1. Descripción del problema

Una biblioteca cuenta con diferentes módulos, como préstamos y consultas, que necesitan acceder a la misma configuración del sistema.

Entre los datos que deben compartir se encuentran el nombre de la biblioteca, la cantidad máxima de libros que puede retirar cada socio y el plazo de devolución.

El problema consiste en evitar que cada módulo tenga una configuración diferente, ya que cualquier modificación debe reflejarse en todo el sistema.

## 2. Objetivo

Implementar el patrón de diseño **Singleton** para garantizar que exista una única instancia de configuración compartida por todos los módulos de la biblioteca.

También se busca permitir la modificación de los valores de configuración, validar los datos ingresados y utilizar esa información para controlar los préstamos.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite que una clase tenga una única instancia y proporciona un método para acceder a ella.

En este ejercicio se aplica en la clase `ConfiguracionBiblioteca`, encargada de almacenar los parámetros generales de la biblioteca.

Para implementarlo se utiliza:

- Una variable estática llamada `instancia`, que almacena el único objeto.
- Un constructor privado, que impide crear instancias desde otras clases.
- El método `obtenerInstancia()`, que crea el objeto la primera vez que se solicita y luego devuelve siempre el mismo.

De esta manera, los módulos de préstamos y consultas comparten una única configuración.

## 4. Estructura del proyecto

Los archivos del ejercicio se encuentran dentro de la carpeta `src`:

- **Ejercicio_11.java:** contiene el método principal y realiza las pruebas del funcionamiento.
- **ConfiguracionBiblioteca.java:** almacena la configuración general e implementa el patrón Singleton.
- **ModuloPrestamos.java:** utiliza la configuración para mostrar sus valores y controlar los préstamos.
- **ModuloConsultas.java:** permite consultar y mostrar la configuración de la biblioteca.

## 5. Datos de configuración

La clase `ConfiguracionBiblioteca` almacena tres atributos privados:

- `nombreBiblioteca`: nombre de la biblioteca. Inicialmente es "Biblioteca San Martin".
- `maximoLibrosPorSocio`: cantidad máxima de libros que puede tener un socio. Su valor inicial es 3.
- `plazoDevolucionDias`: cantidad de días disponibles para devolver los libros. Su valor inicial es 15.

Para acceder a estos datos se utilizan métodos getters y setters.

Los getters permiten consultar los valores, mientras que los setters permiten modificarlos aplicando las validaciones correspondientes.

## 6. Validación de los datos

La clase `ConfiguracionBiblioteca` controla que los valores ingresados sean válidos:

- El nombre de la biblioteca no puede ser nulo ni estar vacío.
- El máximo de libros por socio debe ser mayor que cero.
- El plazo de devolución debe ser mayor que cero.

Cuando se intenta ingresar un valor inválido, el sistema rechaza la modificación, muestra un mensaje en consola y conserva el valor anterior.

Esto evita que la configuración almacene datos incorrectos.

## 7. Funcionamiento de los módulos

Los módulos de préstamos y consultas obtienen la configuración mediante el método `obtenerInstancia()` en sus constructores.

**ModuloPrestamos**

Permite mostrar la configuración y registrar préstamos.

El método `registrarPrestamo()` verifica si el socio tiene menos libros que el máximo permitido.

- Si cumple la condición, el préstamo es aprobado y se informa el plazo de devolución.
- Si alcanzó el máximo permitido, el préstamo es rechazado.

**ModuloConsultas**

Permite consultar y mostrar los valores actuales de la configuración de la biblioteca.

Ambos módulos utilizan el mismo objeto, por lo que cualquier modificación realizada se refleja automáticamente en los dos.

## 8. Pruebas realizadas

El programa principal realiza las siguientes pruebas:

1. Crea los módulos de préstamos y consultas y muestra la configuración inicial desde ambos.
2. Modifica el nombre de la biblioteca, el máximo de libros por socio y el plazo de devolución.
3. Comprueba que los dos módulos muestran los nuevos valores.
4. Intenta ingresar valores inválidos para verificar que las modificaciones sean rechazadas.
5. Consulta nuevamente la configuración para comprobar que se conservaron los valores anteriores.
6. Registra un préstamo para Maribel y otro para Guadalupe, verificando la aplicación del límite de libros.
7. Obtiene las referencias de configuración de ambos módulos y las compara mediante `==`.
8. Comprueba que las referencias coincidan con el objeto devuelto por `obtenerInstancia()`.
9. Muestra los identificadores de las referencias mediante `System.identityHashCode()` para observar que corresponden al mismo objeto.

## 9. Ejecución del programa

Para ejecutar el ejercicio desde IntelliJ IDEA:

1. Abrir la carpeta del ejercicio como proyecto.
2. Verificar que los archivos Java se encuentren dentro de la carpeta `src`.
3. Abrir el archivo `Ejercicio_11.java`.
4. Ejecutar el método `main` utilizando el botón verde de ejecución.

El resultado de las pruebas se muestra en la consola de IntelliJ IDEA.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.01](Compilado.2.E2.01.png)