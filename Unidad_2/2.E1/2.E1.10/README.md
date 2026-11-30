# Ejercicio 2.E1.10: Auditor de seguridad centralizado

## 1. Descripción del problema

Un sistema necesita registrar las acciones importantes realizadas por sus operadores, como transferencias y cambios de privilegios.

Estos registros deben almacenarse en un único lugar, mantener un orden cronológico y evitar modificaciones o eliminaciones no autorizadas.

Además, el sistema debe permitir que varios operadores registren eventos simultáneamente sin perder información ni generar registros duplicados.

## 2. Objetivo

Implementar el patrón de diseño **Singleton** para garantizar que exista una única instancia del auditor de seguridad.

Se busca centralizar el registro de eventos, proteger la información almacenada, mantener una numeración consecutiva y verificar la integridad de la traza de auditoría.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite que una clase tenga una única instancia y proporciona un método para acceder a ella.

En este ejercicio se aplica en la clase `AuditorSeguridad`, encargada de registrar y administrar los eventos del sistema.

Para implementarlo se utiliza:

- Una variable estática llamada `instancia`, que almacena el único objeto.
- Un constructor privado, que impide crear instancias desde otras clases.
- El método `obtenerInstancia()`, que devuelve siempre el mismo objeto.

La instancia se crea al cargar la clase mediante una variable `static final`, lo que permite garantizar su inicialización única y segura.

Además, el constructor incluye una protección adicional contra los intentos de crear otra instancia mediante reflexión.

## 4. Estructura del proyecto

Los archivos del ejercicio se encuentran dentro de la carpeta `src`:

- **Main.java:** contiene el método principal y realiza las pruebas del funcionamiento.
- **AuditorSeguridad.java:** administra la instancia única, registra los eventos y controla la integridad de la información.
- **RegistroAuditoria.java:** representa cada evento registrado, almacenando su número, sesión, operador, acción y fecha.
- **ModuloTransferencias.java:** registra las operaciones de transferencia realizadas por los operadores.
- **ModuloPrivilegios.java:** registra los cambios de privilegios de los usuarios.
- **OperadorHilo.java:** representa operadores que registran eventos de manera concurrente mediante hilos.

## 5. Registro de eventos

La clase `AuditorSeguridad` mantiene una lista llamada `traza`, donde se almacenan todos los eventos registrados.

Cada registro contiene:

- Número consecutivo.
- Identificador de sesión.
- Nombre del operador.
- Acción realizada.
- Fecha y hora del evento.

El método `registrarEvento()` agrega un nuevo registro al final de la lista. También asigna automáticamente su número y fecha de registro.

La numeración comienza en 1 y aumenta con cada nuevo evento.

La clase `RegistroAuditoria` utiliza el método `descripcion()` para mostrar la información de cada registro en un formato organizado.

## 6. Protección de la información y concurrencia

Para proteger los registros cuando varios hilos acceden al auditor, se utiliza `ReentrantReadWriteLock`.

Este mecanismo permite:

- **Bloqueo de escritura:** solamente un hilo puede registrar un evento a la vez. Esto protege la numeración consecutiva y el orden cronológico.
- **Bloqueo de lectura:** varios hilos pueden consultar la información simultáneamente.

También se protege la traza mediante el método `obtenerTraza()`, que devuelve una copia de la lista sin posibilidad de modificarla desde afuera.

De esta manera, los módulos pueden consultar los registros, pero no pueden agregar ni eliminar elementos directamente.

## 7. Verificación de integridad

La clase `AuditorSeguridad` incluye el método `verificarIntegridad()`, que comprueba que:

- Los números de los registros sean consecutivos, comenzando desde 1.
- Ninguna fecha sea anterior a la del registro que aparece inmediatamente antes.

Si ambas condiciones se cumplen, el método devuelve `true`. De lo contrario, devuelve `false`.

Esto permite comprobar que la información almacenada mantenga una secuencia coherente.

## 8. Pruebas realizadas

El programa principal realiza las siguientes pruebas:

1. Obtiene la instancia única del auditor.
2. Utiliza los módulos de transferencias y privilegios para registrar acciones críticas.
3. Consulta la cantidad de registros y muestra la traza completa.
4. Intenta eliminar y agregar elementos directamente desde la lista obtenida, comprobando que no sea posible modificarla.
5. Crea cuatro operadores que trabajan simultáneamente, cada uno registrando 250 eventos.
6. Espera a que todos los hilos terminen su ejecución.
7. Comprueba que existan los 1003 registros esperados y verifica su integridad.
8. Obtiene dos referencias al auditor y las compara mediante `==` para comprobar que ambas corresponden al mismo objeto.
9. Intenta crear una segunda instancia utilizando reflexión para comprobar que el constructor impida la duplicación.

## 9. Ejecución del programa

Para ejecutar el ejercicio desde IntelliJ IDEA:

1. Abrir la carpeta del ejercicio como proyecto.
2. Verificar que los archivos Java se encuentren dentro de la carpeta `src`.
3. Abrir el archivo `Main.java`.
4. Ejecutar el método `main` utilizando el botón verde de ejecución.

El resultado de las pruebas se muestra en la consola de IntelliJ IDEA.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E1.10](Compilado.2.E1.10.png)