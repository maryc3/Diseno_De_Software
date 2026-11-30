# Ejercicio 2.E1.09: Colector de métricas del sistema

## 1. Descripción del problema

Una aplicación necesita recopilar información sobre su funcionamiento, como la cantidad de inicios de sesión, pedidos realizados y tiempos de respuesta.

Diferentes módulos del sistema deben poder registrar estas métricas en un único lugar. Además, el colector debe soportar el acceso simultáneo de varios hilos, evitar la pérdida de información y controlar la cantidad de métricas almacenadas.

## 2. Objetivo

Implementar el patrón de diseño **Singleton** para garantizar que exista un único colector de métricas compartido por todos los módulos de la aplicación.

También se busca registrar contadores y tiempos de latencia, generar un resumen de la información recopilada y permitir el acceso concurrente de diferentes hilos de manera segura.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite que una clase tenga una única instancia y proporciona un método para acceder a ella.

En este ejercicio se aplica en la clase `ColectorMetricas`, encargada de centralizar todas las métricas del sistema.

Para implementarlo se utiliza:

- Una variable estática llamada `instancia`, que almacena el único objeto.
- Un constructor privado, que impide crear instancias desde otras clases.
- El método `obtenerInstancia()`, que devuelve siempre la misma instancia.

En este caso, la instancia se crea al cargar la clase mediante una variable `static final`. De esta manera, se garantiza que exista un único colector disponible para todos los módulos.

## 4. Estructura del proyecto

Los archivos del ejercicio se encuentran dentro de la carpeta `src`:

- **Main.java:** contiene el método principal y realiza las pruebas del funcionamiento.
- **ColectorMetricas.java:** administra las métricas, implementa el patrón Singleton y controla el límite de registros.
- **MetricaLatencia.java:** registra los tiempos de las operaciones y calcula sus estadísticas.
- **ModuloLogin.java:** registra la cantidad de inicios de sesión y sus tiempos de latencia.
- **ModuloPedidos.java:** registra la cantidad de pedidos y sus tiempos de latencia.
- **Interceptor.java:** representa un hilo que registra métricas de peticiones HTTP de manera concurrente.

## 5. Tipos de métricas registradas

El colector permite almacenar dos tipos de métricas:

**Contadores**

Registran cuántas veces ocurre un determinado evento. Por ejemplo:

- Cantidad de inicios de sesión.
- Cantidad de pedidos.
- Cantidad de peticiones HTTP.

Para almacenar estos valores se utiliza `AtomicLong`, que permite incrementar los contadores de forma segura cuando varios hilos trabajan simultáneamente.

**Métricas de latencia**

Registran el tiempo que tarda una operación en ejecutarse, expresado en milisegundos.

La clase `MetricaLatencia` almacena:

- Cantidad de operaciones registradas.
- Tiempo total acumulado.
- Tiempo mínimo.
- Tiempo máximo.
- Tiempo promedio.

Estos valores permiten obtener un resumen del rendimiento de las operaciones.

## 6. Manejo de concurrencia

El ejercicio utiliza diferentes mecanismos para permitir que varios hilos registren información sin provocar inconsistencias.

Entre ellos se encuentran:

- `ConcurrentHashMap`: permite almacenar y consultar métricas de manera segura cuando varios hilos acceden al mismo tiempo.
- `AtomicLong`: permite incrementar los contadores de forma segura.
- `synchronized`: protege las operaciones de registro de latencias y el control de creación y eliminación de métricas.
- `join()`: permite esperar a que los hilos terminen su ejecución antes de continuar con las pruebas.

De esta manera, el colector puede recibir información simultáneamente sin bloquear todas sus operaciones.

## 7. Control de capacidad y exportación

La clase `ColectorMetricas` establece un límite máximo de **6 métricas distintas**, definido mediante la constante `LIMITE_METRICAS`.

Cuando se intenta registrar una métrica nueva y el límite ya fue alcanzado, el colector la descarta y muestra un mensaje en consola.

Las métricas que ya existen pueden seguir actualizándose normalmente.

Además, cuenta con los siguientes métodos:

- `incrementarContador()`: incrementa un contador o lo crea si todavía no existe.
- `registrarLatencia()`: registra el tiempo de una operación.
- `exportarResumen()`: genera un resumen con todos los contadores y las latencias almacenadas.
- `limpiarMetricas()`: elimina las métricas registradas para liberar espacio.
- `getContador()`: devuelve el valor de un contador.
- `getCantidadMetricas()`: devuelve la cantidad de métricas almacenadas.

El resumen se organiza alfabéticamente mediante `TreeMap`, facilitando la lectura de los resultados.

## 8. Pruebas realizadas

El programa principal realiza las siguientes pruebas:

1. Obtiene la instancia única del colector.
2. Utiliza los módulos de login y pedidos para registrar contadores y tiempos de latencia.
3. Consulta la cantidad de métricas registradas.
4. Exporta un resumen con la información recopilada.
5. Crea cuatro interceptores que trabajan simultáneamente, cada uno registrando 1000 peticiones HTTP.
6. Comprueba que se hayan registrado las 4000 peticiones esperadas, sin perder información.
7. Intenta agregar nuevas métricas para comprobar el funcionamiento del límite de capacidad.
8. Verifica que las métricas existentes sigan funcionando cuando se alcanza el límite.
9. Limpia todas las métricas y comprueba que se puedan registrar nuevas.
10. Obtiene dos referencias al colector y las compara mediante `==` para verificar que ambas corresponden al mismo objeto.

## 9. Ejecución del programa

Para ejecutar el ejercicio desde IntelliJ IDEA:

1. Abrir la carpeta del ejercicio como proyecto.
2. Verificar que los archivos Java se encuentren dentro de la carpeta `src`.
3. Abrir el archivo `Main.java`.
4. Ejecutar el método `main` utilizando el botón verde de ejecución.

El resultado de las pruebas se muestra en la consola de IntelliJ IDEA.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.09](Compilado.2.E1.09.png)