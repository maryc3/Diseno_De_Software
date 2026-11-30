# Ejercicio 2.E1.08: Pasarela de pago única

## 1. Descripción del problema

Un sistema de comercio electrónico necesita procesar pagos desde diferentes servicios, como la realización de pedidos y la renovación de suscripciones.

Para evitar inconsistencias, todos los servicios deben utilizar una única pasarela de pago. Además, el sistema debe permitir realizar pruebas sin efectuar pagos reales.

## 2. Objetivo

Implementar el patrón de diseño **Singleton** para garantizar que exista una única instancia de la pasarela de pago.

También se busca permitir que diferentes servicios compartan esa misma instancia y utilizar una pasarela falsa para probar el funcionamiento sin modificar los pagos procesados por la pasarela principal.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite que una clase tenga una única instancia y proporciona un método para acceder a ella.

En este ejercicio se aplica en la clase `PasarelaPagoReal`, que centraliza el procesamiento de los pagos.

Para implementarlo se utiliza:

- Una variable estática llamada `instancia`, que almacena el único objeto.
- Un constructor privado, que impide crear instancias desde otras clases.
- El método `obtenerInstancia()`, que crea la pasarela la primera vez que se solicita y luego devuelve siempre el mismo objeto.

El método `obtenerInstancia()` utiliza `synchronized` para controlar el acceso cuando varios hilos intentan obtener la instancia al mismo tiempo.

## 4. Estructura del proyecto

Los archivos del ejercicio se encuentran dentro de la carpeta `src`:

- **Main.java:** contiene el método principal y realiza las pruebas del funcionamiento.
- **PasarelaPago.java:** define la interfaz que establece el método `pagar()`.
- **PasarelaPagoReal.java:** implementa la pasarela principal y el patrón Singleton.
- **PasarelaFalsa.java:** implementa una pasarela de prueba que simula los pagos.
- **ServicioPedidos.java:** utiliza la pasarela para procesar los pagos de los pedidos.
- **ServicioSuscripciones.java:** utiliza la pasarela para renovar las suscripciones.

## 5. Interfaz PasarelaPago

La interfaz `PasarelaPago` define el método:

- `pagar(String cliente, int monto)`: recibe el nombre del cliente y el monto del pago, y devuelve un valor booleano que indica si el pago fue aprobado o rechazado.

Tanto `PasarelaPagoReal` como `PasarelaFalsa` implementan esta interfaz.

Esto permite que los servicios trabajen con una abstracción, sin depender exclusivamente de una implementación concreta de la pasarela.

## 6. Funcionamiento de la pasarela de pago real

La clase `PasarelaPagoReal` administra los pagos y mantiene un contador llamado `cantidadPagos`.

Sus principales métodos son:

- `obtenerInstancia()`: devuelve la única instancia de la pasarela.
- `pagar()`: procesa el pago, rechaza los montos menores o iguales a cero y registra los pagos aprobados.
- `getCantidadPagos()`: devuelve la cantidad de pagos aprobados.

Los métodos que acceden o modifican el estado compartido utilizan `synchronized` para evitar conflictos durante el acceso concurrente.

La clase simula el procesamiento de pagos mediante mensajes en consola. No se conecta con una plataforma bancaria ni realiza transacciones reales.

## 7. Servicios que utilizan la pasarela

Los servicios reciben una instancia de `PasarelaPago` mediante sus constructores.

Esto permite compartir la misma pasarela entre diferentes partes del sistema.

- **ServicioPedidos:** utiliza el método `realizarPedido()` para procesar el pago de un pedido. Si el pago es aprobado, confirma el pedido; de lo contrario, lo cancela.
- **ServicioSuscripciones:** utiliza el método `renovar()` para procesar el pago de una suscripción. Si el pago es aprobado, confirma la renovación; de lo contrario, informa que no pudo realizarse.

Ambos servicios utilizan la misma instancia de la pasarela principal, sin necesidad de crear una nueva.

## 8. Pruebas realizadas

El programa principal realiza las siguientes pruebas:

1. Obtiene la instancia única de `PasarelaPagoReal`.
2. Entrega esa misma instancia a `ServicioPedidos` y `ServicioSuscripciones` mediante sus constructores.
3. Procesa dos pagos de pedidos y una renovación de suscripción.
4. Obtiene dos referencias a la pasarela y las compara mediante `==` para comprobar que ambas corresponden al mismo objeto.
5. Consulta la cantidad de pagos aprobados.
6. Intenta realizar un pago con un monto negativo para comprobar que sea rechazado.
7. Crea una instancia de `PasarelaFalsa` y la utiliza en un servicio de prueba.
8. Verifica que la pasarela falsa haya recibido correctamente el monto enviado.
9. Comprueba que los pagos procesados por la pasarela real no hayan cambiado después de utilizar la pasarela falsa.

## 9. Ejecución del programa

Para ejecutar el ejercicio desde IntelliJ IDEA:

1. Abrir la carpeta del ejercicio como proyecto.
2. Verificar que los archivos Java se encuentren dentro de la carpeta `src`.
3. Abrir el archivo `Main.java`.
4. Ejecutar el método `main` utilizando el botón verde de ejecución.

El resultado de las pruebas se muestra en la consola de IntelliJ IDEA.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.08](Compilado.2.E1.08.png)