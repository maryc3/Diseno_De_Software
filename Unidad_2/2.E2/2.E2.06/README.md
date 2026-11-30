# Ejercicio 2.E2.06 — Configuración centralizada de un hospital

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita administrar la configuración general de un hospital desde un único objeto compartido por diferentes módulos.

La configuración incluye el nombre del hospital, el horario de apertura y cierre, y la duración de los turnos médicos.

El objetivo es evitar que cada módulo tenga su propia configuración, asegurando que todos trabajen con los mismos parámetros.

Para resolverlo se utiliza el patrón de diseño **Singleton**, mediante una inicialización diferida (*Lazy Initialization*).

## 2. Objetivo

Implementar una clase que permita crear una única instancia de la configuración del hospital, solamente cuando algún módulo la necesite por primera vez.

También se busca comprobar que los cambios realizados en la configuración se reflejen en todos los módulos y que los valores inválidos sean rechazados.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton garantiza que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

En este ejercicio se utiliza la variante de inicialización diferida. Esto significa que la instancia no se crea al iniciar el programa, sino cuando se solicita por primera vez.

Para implementar este patrón se utilizan los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia de la configuración. Inicialmente tiene el valor `null`.
- **Constructor privado:** impide que otras clases creen objetos directamente utilizando `new`.
- **Método `obtenerInstancia()`:** verifica si la instancia existe. Si todavía no fue creada, la construye; de lo contrario, devuelve la existente.
- **Contador de instancias:** permite comprobar cuántas veces se ejecutó el constructor.

De esta manera, Recepción y Consultorios pueden acceder a la misma configuración sin crear objetos independientes.

## 4. Estructura del proyecto

El proyecto está compuesto por cuatro clases:

| Clase | Responsabilidad |
|---|---|
| `ConfiguracionHospital` | Administra los parámetros generales del hospital y controla la única instancia. |
| `Recepcion` | Consulta y muestra la configuración, además de calcular cuántos turnos pueden realizarse por día. |
| `Consultorios` | Consulta y muestra los parámetros generales del hospital. |
| `Ejercicio_16` | Contiene el método principal y realiza las pruebas del funcionamiento del sistema. |

## 5. Funcionamiento de las clases

### ConfiguracionHospital

Es la clase principal del ejercicio. Se encarga de almacenar y administrar los datos generales del hospital:

- Nombre del hospital.
- Hora de apertura.
- Hora de cierre.
- Duración de cada turno en minutos.

Inicialmente, la configuración tiene los siguientes valores:

- Nombre: Hospital General.
- Apertura: 08:00.
- Cierre: 18:00.
- Duración del turno: 30 minutos.

El método `obtenerInstancia()` crea el objeto solamente si todavía no existe.

Además, cuenta con métodos para modificar los parámetros, aplicando validaciones:

- El nombre no puede estar vacío.
- El horario de cierre debe ser posterior al de apertura.
- La duración del turno debe ser mayor que cero.

Si se intenta ingresar un valor inválido, el sistema muestra un mensaje y conserva el valor anterior.

### Recepcion

Representa el módulo de recepción del hospital.

Obtiene la configuración compartida mediante `obtenerInstancia()` y permite:

- Consultar los parámetros actuales.
- Mostrar el nombre y los horarios del hospital.
- Calcular cuántos turnos médicos pueden realizarse durante el día.

El cálculo se realiza utilizando la diferencia entre la hora de apertura y la hora de cierre, dividida por la duración de cada turno.

### Consultorios

Representa el módulo de consultorios.

También accede a la misma instancia de `ConfiguracionHospital`, por lo que muestra exactamente los mismos parámetros que el módulo de recepción.

### Ejercicio_16

Es la clase principal del programa.

Contiene el método `main()`, desde donde se crean los módulos y se realizan diferentes pruebas para comprobar el funcionamiento del patrón Singleton.

## 6. Desarrollo de las pruebas

Durante la ejecución se realizan las siguientes pruebas:

**1. Creación de los módulos**

Se crean los objetos de Recepción y Consultorios, pero todavía no se solicita la configuración.

Se consulta el contador de instancias para comprobar que todavía no se creó ningún objeto de `ConfiguracionHospital`.

**2. Primera consulta**

El módulo de recepción solicita la configuración por primera vez.

En ese momento se crea la única instancia y se inicializan los valores predeterminados.

**3. Consultas posteriores**

El módulo de consultorios y nuevamente recepción solicitan la configuración.

El sistema devuelve el mismo objeto, sin crear nuevas instancias.

También se comparan las referencias mediante el operador `==` para comprobar que ambos módulos utilizan el mismo objeto.

**4. Modificación de parámetros**

Se modifican los datos generales del hospital:

- Nombre: Hospital Municipal San Martín.
- Apertura: 07:00.
- Cierre: 20:00.
- Duración del turno: 20 minutos.

Luego, ambos módulos muestran los nuevos valores.

Además, recepción calcula la cantidad de turnos que pueden realizarse durante el día. Con estos parámetros, el resultado es de 39 turnos.

**5. Ingreso de valores inválidos**

Se prueban diferentes valores que no cumplen las validaciones:

- Duración del turno igual a 0.
- Duración del turno negativa.
- Horario de cierre anterior al de apertura.
- Horario de apertura y cierre iguales.
- Nombre del hospital vacío.

El sistema rechaza estas modificaciones y conserva la configuración válida anterior.

**6. Constructor privado**

Finalmente, se muestra que el constructor de `ConfiguracionHospital` es privado, por lo que no se puede crear directamente una instancia desde otra clase utilizando `new`.

## 7. Validaciones implementadas

El sistema incorpora controles para evitar configuraciones incorrectas.

| Parámetro | Condición | Resultado ante un valor inválido |
|---|---|---|
| Nombre del hospital | No puede ser nulo ni estar vacío. | Conserva el nombre anterior. |
| Horario | El cierre debe ser posterior a la apertura. | Conserva el horario anterior. |
| Duración del turno | Debe ser mayor que cero. | Conserva la duración anterior. |

Estas validaciones permiten mantener una configuración coherente para todos los módulos.

## 8. Conceptos de programación utilizados

En el desarrollo se aplican los siguientes conceptos:

- **Singleton:** garantiza que exista una única instancia de la configuración.
- **Inicialización diferida:** crea el objeto solamente cuando se solicita por primera vez.
- **Encapsulamiento:** los atributos son privados y se accede a ellos mediante métodos públicos.
- **Atributos estáticos:** permiten almacenar la instancia y el contador de instancias a nivel de clase.
- **Validaciones:** controlan que los datos ingresados sean correctos.
- **LocalTime:** permite representar y trabajar con horarios sin almacenar fechas.

## 9. Resultado esperado

Al ejecutar el programa se espera comprobar que:

- Inicialmente no existe ninguna instancia de la configuración.
- La primera consulta crea el objeto.
- Las consultas posteriores reutilizan la misma instancia.
- Recepción y Consultorios muestran los mismos parámetros.
- Los cambios realizados se reflejan en ambos módulos.
- Los valores inválidos son rechazados.
- El contador de instancias permanece en 1 durante toda la ejecución.

De esta manera, se demuestra el funcionamiento del patrón Singleton con inicialización diferida aplicado a un sistema de administración hospitalaria.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.06](Compilado.2.E2.06.png)