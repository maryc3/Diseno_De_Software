# Ejercicio 2.E2.08 — Registro centralizado de movimientos de insumos

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita registrar y controlar los movimientos de insumos de un hospital.

El sistema cuenta con tres sectores: Depósito, Consultorios y Laboratorio. Cada uno puede registrar movimientos de entrada o salida de insumos, pero todos utilizan un mismo registro centralizado.

El objetivo es mantener un historial único de movimientos, consultar las operaciones realizadas y calcular las cantidades disponibles de cada insumo.

Para resolverlo se utiliza el patrón de diseño **Singleton**, que garantiza que todos los sectores compartan una única instancia del registro.

## 2. Objetivo

Implementar un registro centralizado que permita:

- Registrar entradas de insumos realizadas por Depósito.
- Registrar salidas de insumos realizadas por Consultorios y Laboratorio.
- Mantener un historial completo de los movimientos.
- Filtrar movimientos por código de insumo y por sector.
- Calcular el saldo disponible de cada insumo.
- Rechazar movimientos con datos inválidos.
- Evitar que se retiren cantidades superiores al saldo disponible.
- Impedir que otros módulos modifiquen directamente el historial.

## 3. Patrón de diseño utilizado: Singleton

El patrón Singleton permite garantizar que una clase tenga una única instancia y proporciona un punto de acceso global a ella.

En este ejercicio se aplica a la clase `RegistroMovimientos`, para que los tres sectores trabajen sobre el mismo historial.

Para implementar este patrón se utilizan los siguientes elementos:

- **Atributo estático `instancia`:** almacena la única instancia del registro.
- **Constructor privado:** impide que otras clases creen objetos directamente utilizando `new`.
- **Método `obtenerInstancia()`:** crea el objeto si todavía no existe y devuelve siempre la misma instancia.
- **Lista privada `movimientos`:** almacena todos los movimientos registrados.

De esta manera, los movimientos realizados desde cualquiera de los sectores quedan guardados en un único lugar.

## 4. Estructura del proyecto

El proyecto está compuesto por siete clases:

| Clase | Responsabilidad |
|---|---|
| `RegistroMovimientos` | Administra el historial, valida los movimientos, filtra registros y calcula los saldos. |
| `Movimiento` | Representa cada movimiento de un insumo, almacenando sus datos. |
| `TipoMovimiento` | Define los tipos de movimientos posibles: ENTRADA y SALIDA. |
| `SectorDeposito` | Registra las entradas de insumos al hospital. |
| `SectorConsultorios` | Registra las salidas de insumos utilizadas por Consultorios. |
| `SectorLaboratorio` | Registra las salidas de insumos utilizadas por Laboratorio. |
| `Ejercicio_18` | Contiene el método principal y realiza las pruebas del sistema. |

## 5. Funcionamiento de las clases

### RegistroMovimientos

Es la clase principal del ejercicio y se encarga de administrar todos los movimientos de insumos.

Contiene una lista privada llamada `movimientos`, donde se almacenan los registros realizados por los diferentes sectores.

Sus métodos principales son:

- `obtenerInstancia()`: devuelve la única instancia del registro.
- `registrar()`: recibe los datos de un movimiento, valida la información y lo incorpora al historial si cumple las condiciones.
- `obtenerHistorial()`: devuelve una copia no modificable del historial completo.
- `filtrarPorInsumo()`: permite consultar los movimientos correspondientes a un código de insumo.
- `filtrarPorSector()`: permite consultar los movimientos realizados por un sector determinado.
- `calcularSaldo()`: calcula la cantidad disponible de un insumo.
- `getCantidadMovimientos()`: devuelve la cantidad total de movimientos registrados.

Para calcular el saldo, el sistema suma las entradas y resta las salidas correspondientes a cada insumo.

### Movimiento

Representa cada operación realizada sobre un insumo.

Almacena los siguientes datos:

- Código del insumo.
- Tipo de movimiento.
- Cantidad.
- Sector responsable.
- Fecha del movimiento.

También contiene el método `texto()`, que permite mostrar los datos del movimiento en un formato legible, utilizando el formato de fecha día/mes/año.

La clase es `final` y sus atributos son privados y finales, por lo que los datos de cada movimiento no pueden modificarse después de su creación.

### TipoMovimiento

Es una enumeración que define los dos tipos de operaciones permitidas:

- `ENTRADA`: representa el ingreso de insumos.
- `SALIDA`: representa el consumo o retiro de insumos.

Esto permite identificar claramente qué tipo de operación se está registrando.

### SectorDeposito

Representa el sector encargado de recibir y cargar insumos.

Al crearse, obtiene la instancia compartida de `RegistroMovimientos`.

Su método `recibirInsumo()` registra una entrada indicando el código del insumo, la cantidad y la fecha.

### SectorConsultorios

Representa el sector de Consultorios.

Obtiene la misma instancia del registro y utiliza el método `consumirInsumo()` para registrar las salidas de insumos utilizados por este sector.

### SectorLaboratorio

Representa el sector de Laboratorio.

También utiliza la instancia compartida del registro y permite registrar las salidas de insumos mediante el método `consumirInsumo()`.

### Ejercicio_18

Es la clase principal del programa.

Contiene el método `main()`, desde donde se crean los tres sectores y se realizan diferentes pruebas para comprobar el funcionamiento del sistema.

También incluye el método auxiliar `mostrarLista()`, que permite mostrar los movimientos obtenidos al realizar consultas y filtros.

## 6. Desarrollo de las pruebas

Durante la ejecución se realizan las siguientes pruebas:

**1. Carga del saldo inicial**

El sector Depósito registra tres entradas de insumos:

- GAS-01: 100 unidades.
- JER-05: 200 unidades.
- ALC-02: 40 unidades.

Estos movimientos permiten establecer las cantidades iniciales disponibles.

**2. Registro de movimientos de los sectores**

Consultorios y Laboratorio registran diferentes salidas:

- Consultorios consume 30 unidades de GAS-01.
- Consultorios consume 80 unidades de JER-05.
- Laboratorio consume 20 unidades de GAS-01.
- Laboratorio consume 40 unidades de JER-05.
- Laboratorio consume 15 unidades de ALC-02.

Luego, Depósito registra una nueva entrada de 50 unidades de GAS-01.

Todos estos movimientos quedan almacenados en el mismo registro.

**3. Consulta del historial completo**

Se obtiene el historial completo mediante `obtenerHistorial()`.

El sistema recorre la lista y muestra cada movimiento con su número de orden, fecha, tipo, código de insumo, cantidad y sector responsable.

**4. Filtrado de movimientos**

Se realizan dos consultas:

- Movimientos correspondientes al insumo JER-05.
- Movimientos realizados por el sector Consultorios.

Esto permite consultar información específica sin necesidad de recorrer manualmente todo el historial desde la clase principal.

**5. Cálculo del saldo de los insumos**

Se calcula la cantidad disponible de cada insumo, sumando las entradas y restando las salidas.

Los resultados esperados son:

| Insumo | Cálculo | Saldo disponible |
|---|---|---:|
| GAS-01 | 100 - 30 - 20 + 50 | 100 |
| JER-05 | 200 - 80 - 40 | 80 |
| ALC-02 | 40 - 15 | 25 |

**6. Prueba de movimientos inválidos**

Se intenta registrar diferentes movimientos que no cumplen las condiciones del sistema:

- Retirar 30 unidades de ALC-02 cuando solamente quedan 25.
- Retirar 5 unidades de un insumo inexistente (GAS-77).
- Registrar una salida con cantidad igual a 0.
- Registrar una salida con cantidad negativa.
- Registrar una entrada sin código de insumo.

El sistema rechaza todas estas operaciones y muestra los mensajes correspondientes.

También se consulta la cantidad de movimientos antes y después de las pruebas para comprobar que los registros rechazados no se incorporan al historial.

**7. Protección del historial**

Se intenta eliminar y reemplazar elementos de la lista obtenida mediante `obtenerHistorial()`.

Ambas operaciones generan una excepción `UnsupportedOperationException`, que es capturada por el programa.

Esto demuestra que la lista devuelta no puede modificarse desde el código cliente y que el historial original permanece protegido.

**8. Verificación de la instancia única**

Finalmente, se comparan las referencias al registro almacenadas en los tres sectores mediante el operador `==`.

Si las tres referencias apuntan al mismo objeto, el sistema confirma que Depósito, Consultorios y Laboratorio utilizan una única instancia de `RegistroMovimientos`.

## 7. Validaciones implementadas

El sistema incorpora controles para evitar movimientos incorrectos:

| Validación | Condición | Resultado |
|---|---|---|
| Código del insumo | No puede ser nulo ni estar vacío. | Se rechaza el movimiento. |
| Sector | No puede ser nulo ni estar vacío. | Se rechaza el movimiento. |
| Tipo y fecha | Ambos deben estar informados. | Se rechaza el movimiento. |
| Cantidad | Debe ser mayor que cero. | Se rechaza el movimiento. |
| Saldo disponible | Una salida no puede superar la cantidad existente. | Se rechaza la salida. |

Estas validaciones permiten mantener un registro coherente y evitar que las cantidades disponibles sean incorrectas.

## 8. Conceptos de programación utilizados

En el desarrollo se aplican los siguientes conceptos:

- **Singleton:** garantiza que los tres sectores compartan un único registro.
- **Encapsulamiento:** protege la lista de movimientos y los atributos de las clases.
- **Atributos estáticos:** permiten almacenar la instancia compartida.
- **Listas:** se utilizan para almacenar y consultar el historial.
- **Enumeraciones:** permiten representar los tipos de movimientos mediante `ENTRADA` y `SALIDA`.
- **Inmutabilidad:** la clase `Movimiento` no permite modificar sus datos después de su creación.
- **Colecciones no modificables:** protegen el historial frente a modificaciones externas.
- **LocalDate:** permite almacenar y trabajar con las fechas de los movimientos.
- **Validaciones:** controlan los datos antes de registrar cada operación.

## 9. Resultado esperado

Al ejecutar el programa se espera comprobar que:

- Los tres sectores utilizan la misma instancia del registro.
- Las entradas y salidas quedan almacenadas en un historial centralizado.
- Es posible consultar todos los movimientos.
- Se pueden filtrar los registros por insumo y por sector.
- Los saldos se calculan correctamente.
- Los movimientos inválidos son rechazados.
- No se permiten salidas superiores al saldo disponible.
- El historial no puede modificarse desde el código cliente.

De esta manera, se demuestra cómo el patrón Singleton permite centralizar y controlar los movimientos de insumos de diferentes sectores de un hospital.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 2.E2.08](Compilado.2.E2.08.png)