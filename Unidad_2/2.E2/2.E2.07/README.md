# Ejercicio 2.E2.07 — Generador centralizado de números para terminales

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita generar números consecutivos para diferentes terminales de atención.

El objetivo es que todas las terminales utilicen un único generador, evitando que cada una tenga su propio contador y que se produzcan números repetidos.

Para resolverlo se utiliza el patrón de diseño **Singleton**, que garantiza que exista una única instancia del generador compartida por todas las terminales.

## 2. Objetivo

Implementar un generador centralizado que permita:

- Entregar números consecutivos comenzando desde el 1.
- Permitir que diferentes terminales soliciten números.
- Registrar qué terminal recibió cada número.
- Consultar el último número emitido sin modificar el contador.
- Mantener un historial de todos los números entregados.
- Comprobar que no existan números repetidos ni saltos en la secuencia.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite garantizar que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

En este ejercicio se aplica a la clase `GeneradorNumeros`, para que todas las terminales compartan el mismo contador.

Para implementar este patrón se utilizan los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia del generador.
- **Constructor privado:** impide que otras clases creen objetos directamente utilizando `new`.
- **Método `obtenerInstancia()`:** crea el objeto si todavía no existe y devuelve siempre la misma instancia.
- **Contador privado:** almacena el último número emitido y evita que las terminales puedan modificarlo directamente.

De esta manera, independientemente de qué terminal solicite un número, el generador continúa utilizando una única secuencia.

## 4. Estructura del proyecto

El proyecto está compuesto por cuatro clases:

| Clase | Responsabilidad |
|---|---|
| `GeneradorNumeros` | Administra el contador, genera números consecutivos y mantiene el historial. |
| `Terminal` | Representa una terminal que solicita números al generador centralizado. |
| `NumeroEmitido` | Almacena el número entregado y el nombre de la terminal que lo recibió. |
| `Ejercicio_17` | Contiene el método principal y realiza las pruebas del sistema. |

## 5. Funcionamiento de las clases

### GeneradorNumeros

Es la clase principal del ejercicio y se encarga de administrar la generación de números.

Contiene los siguientes atributos:

- `instancia`: almacena la única instancia de la clase.
- `ultimoNumero`: guarda el último número generado.
- `historial`: almacena los números emitidos y las terminales que los solicitaron.

Sus métodos principales son:

- `obtenerInstancia()`: devuelve la única instancia del generador.
- `generarNumero(String terminal)`: incrementa el contador, registra el número junto con el nombre de la terminal y lo devuelve.
- `getUltimoNumero()`: permite consultar el último número emitido sin incrementar el contador.
- `getCantidadEmitidos()`: devuelve la cantidad de números generados.
- `obtenerHistorial()`: devuelve una copia del historial que no puede modificarse desde afuera.

### Terminal

Representa cada puesto de atención que utiliza el generador.

Al crear una terminal, esta obtiene la instancia compartida de `GeneradorNumeros`.

Cuenta con los siguientes métodos:

- `solicitarNumero()`: solicita un número y muestra en consola cuál recibió.
- `solicitarNumeroEnSilencio()`: solicita un número sin mostrar un mensaje en pantalla.
- `getGenerador()`: permite consultar la referencia al generador utilizado.
- `getNombre()`: devuelve el nombre de la terminal.

### NumeroEmitido

Es una clase que representa cada número entregado.

Almacena dos datos:

- `numero`: el número que fue generado.
- `terminal`: el nombre de la terminal que lo solicitó.

Sus atributos son privados y finales, por lo que no pueden modificarse después de crear el objeto.

### Ejercicio_17

Es la clase principal del programa.

Contiene el método `main()`, desde donde se crean las terminales y se realizan las pruebas para verificar el funcionamiento del generador.

También incluye un método auxiliar llamado `contarNumeros()`, que permite calcular cuántos números recibió cada terminal.

## 6. Desarrollo de las pruebas

Durante la ejecución se realizan las siguientes pruebas:

**1. Estado inicial**

Se crean tres terminales: Terminal 1, Terminal 2 y Terminal 3.

Luego se obtiene el generador centralizado y se consulta el último número emitido. Como todavía no se realizaron solicitudes, el valor inicial es 0.

**2. Solicitud de números**

Cada terminal solicita un número al generador.

Los números entregados son:

- Terminal 1: número 1.
- Terminal 2: número 2.
- Terminal 3: número 3.

Esto demuestra que las tres terminales comparten el mismo contador.

**3. Consulta del último número**

Se consulta dos veces el último número emitido.

El resultado continúa siendo 3, porque consultar el contador no genera un número nuevo.

También se muestra la cantidad de números emitidos hasta ese momento.

**4. Solicitudes alternadas**

Las tres terminales continúan solicitando números de manera alternada hasta llegar al número 21.

Las solicitudes se realizan mediante un ciclo que distribuye los pedidos entre las terminales.

**5. Consulta del historial**

Se obtiene el historial completo de números emitidos.

Para cada registro se muestra el número entregado y el nombre de la terminal que lo recibió.

**6. Verificación de números consecutivos**

Se recorre el historial para comprobar que cada número coincida con su posición correspondiente en la secuencia.

Si todos los números son consecutivos, el sistema muestra un mensaje indicando que no existen números repetidos ni salteados.

También se calcula cuántos números recibió cada terminal.

**7. Verificación de la instancia única**

Finalmente, se comparan las referencias al generador almacenadas en las tres terminales mediante el operador `==`.

Si las tres referencias apuntan al mismo objeto, se confirma que todas utilizan una única instancia.

## 7. Validaciones y controles implementados

El sistema incorpora diferentes mecanismos para mantener el funcionamiento correcto:

- El constructor privado impide crear generadores desde otras clases.
- El contador es privado, por lo que las terminales no pueden modificarlo directamente.
- Cada solicitud incrementa el contador una sola vez.
- El historial registra el número y la terminal correspondiente.
- La consulta del último número no modifica el contador.
- El historial se devuelve como una copia no modificable, evitando que otras clases alteren los registros originales.

## 8. Conceptos de programación utilizados

En el desarrollo se aplican los siguientes conceptos:

- **Singleton:** garantiza que todas las terminales compartan un único generador.
- **Encapsulamiento:** protege los atributos internos de la clase.
- **Atributos estáticos:** permiten almacenar la instancia compartida.
- **Listas:** se utilizan para guardar el historial de números emitidos.
- **Inmutabilidad:** la clase `NumeroEmitido` no permite modificar sus datos después de su creación.
- **Copias no modificables:** protegen el historial original frente a modificaciones externas.
- **Ciclos y condiciones:** permiten distribuir solicitudes y verificar la secuencia de números.

## 9. Resultado esperado

Al ejecutar el programa se espera comprobar que:

- Las tres terminales utilizan el mismo generador.
- La numeración comienza desde el 1.
- Se generan 21 números consecutivos.
- No existen números repetidos ni salteados.
- Cada número queda asociado a la terminal que lo solicitó.
- El historial contiene todos los registros.
- Es posible consultar el último número sin incrementar el contador.
- Las terminales no pueden modificar directamente el contador.

De esta manera, se demuestra cómo el patrón Singleton permite centralizar la generación de números y mantener una secuencia única compartida por diferentes terminales.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.07](Compilado.2.E2.07.png)