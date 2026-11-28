# Ejercicio 18: Registro Compartido de Movimientos de Insumos

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_18.java` — clase principal con el método `main`.
- `TipoMovimiento.java`.
- `Movimiento.java`.
- `RegistroMovimientos.java`.
- `SectorDeposito.java`.
- `SectorConsultorios.java`.
- `SectorLaboratorio.java`.

## Descripción y funcionamiento

Problema:
Los sectores de depósito, consultorios y laboratorio registran por separado los movimientos de insumos. La administración necesita un historial unificado para saber qué entradas y salidas hubo y qué sector fue el responsable de cada una.

Solución:
Se usa el patrón Singleton en la clase RegistroMovimientos: existe un único registro y los tres sectores le envían sus movimientos. Cada movimiento guarda el código del insumo, el tipo (entrada o salida), la cantidad, el sector y la fecha. El saldo de cada insumo no se guarda aparte: se calcula sumando las entradas y restando las salidas, por eso el saldo inicial se carga con un movimiento de entrada. Los movimientos son inmutables y las consultas devuelven copias que no se pueden modificar, así que lo registrado no se puede editar ni eliminar.

Qué hace el programa:
- El depósito carga el saldo inicial de tres insumos con movimientos de entrada.
- Los tres sectores registran más movimientos: salidas de consultorios y laboratorio, y una nueva entrada del depósito.
- Muestra el historial completo.
- Filtra los movimientos por insumo y por sector.
- Calcula el saldo de cada insumo (GAS-01: 100, JER-05: 80 y ALC-02: 25).
- Intenta registrar una salida mayor al saldo, una salida de un insumo sin entradas, cantidades en cero o negativas y un código vacío. Todo se rechaza y los saldos no cambian.
- Intenta borrar y reemplazar un movimiento desde el historial y comprueba que no se puede.
- Compara con == para comprobar que los tres sectores usan el mismo registro.

Explicación de la clase:
+ instancia: atributo estático que guarda el único registro. Empieza en null.
+ movimientos: lista privada donde se guardan los movimientos en el orden en que se registran.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): crea el registro la primera vez y después devuelve siempre el mismo objeto.
+ TipoMovimiento: enum con los dos tipos de movimiento que se admiten, ENTRADA y SALIDA.
+ Movimiento: clase inmutable con el código del insumo, el tipo, la cantidad, el sector y la fecha. Sus atributos son final y no tiene métodos para modificarlos.
+ registrar(): agrega un movimiento. Rechaza los datos vacíos, las cantidades menores o iguales a cero y las salidas que superan el saldo disponible.
+ obtenerHistorial(): devuelve una copia del historial que no se puede modificar (Collections.unmodifiableList), por eso desde afuera no se puede editar ni borrar nada.
+ filtrarPorInsumo() y filtrarPorSector(): recorren los movimientos y devuelven solo los del insumo o el sector pedido.
+ calcularSaldo(): suma las cantidades de las entradas y resta las de las salidas de un insumo. Si el insumo nunca tuvo entradas, el saldo es cero.
+ SectorDeposito, SectorConsultorios y SectorLaboratorio: guardan la referencia que devuelve obtenerInstancia() y registran sus movimientos. Tienen un método getRegistro() para poder comprobar con " == " que los tres usan el mismo objeto.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_18.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
