# Ejercicio 12: Registro Centralizado de Actividades de la Biblioteca

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_12.java` — clase principal con el método `main`.
- `Actividad.java`.
- `RegistroActividades.java`.
- `SectorPrestamos.java`.
- `SectorDevoluciones.java`.
- `SectorAtencionSocios.java`.

## Descripción y funcionamiento

Problema:

Los sectores de préstamos, devoluciones y atención a socios de la biblioteca registran sus actividades por separado. Eso hace difícil reconstruir qué operaciones se hicieron y en qué orden. Se necesita un único registro compartido mientras la aplicación está en ejecución.

Solución:

Se usa el patrón Singleton en la clase RegistroActividades: existe un único registro y los tres sectores le envían sus actividades. Cada actividad se guarda con la fecha, la hora, el sector y la descripción, en el orden en que se incorporó. La lista donde se guardan es privada y las consultas devuelven copias que no se pueden modificar, por eso no se puede alterar el historial desde afuera.

Qué hace el programa:

- Los tres sectores (préstamos, devoluciones y atención a socios) registran actividades en el mismo registro.
- Muestra el historial completo en el orden en que se incorporaron las actividades.
- Filtra las actividades por sector, incluyendo un sector que no tiene actividades.
- Muestra la cantidad total de eventos registrados.
- Intenta borrar y vaciar el historial desde la consulta y comprueba que no se puede. También intenta registrar actividades con el sector o la descripción vacíos y comprueba que se rechazan.
- Compara con == para comprobar que es el mismo objeto y que los tres sectores usan el mismo registro.

Explicación de la clase:

+ instancia: atributo estático que guarda el único registro. Empieza en null.
+ actividades: lista privada (ArrayList) donde se guardan las actividades en el orden en que llegan.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): crea el registro la primera vez y después devuelve siempre el mismo objeto.
+ Actividad: clase inmutable con la fecha y hora, el sector y la descripción. Sus atributos son final, así que una actividad guardada no se puede modificar.
+ registrar(): agrega una actividad al final del historial con la fecha y la hora actuales. Rechaza el sector o la descripción vacíos.
+ obtenerHistorial(): devuelve una copia del historial que no se puede modificar (Collections.unmodifiableList), por eso la lista original queda protegida.
+ filtrarPorSector(): recorre las actividades y devuelve solo las del sector pedido.
+ getCantidadEventos(): devuelve cuántas actividades hay registradas.
+ SectorPrestamos, SectorDevoluciones y SectorAtencionSocios: guardan la referencia que devuelve obtenerInstancia() y registran sus actividades. Tienen un método getRegistro() para poder comprobar con == que los tres usan el mismo objeto.
+ La clase no es solo static: el registro es un objeto con su propio estado (la lista de actividades), y solo el método obtenerInstancia() y el atributo instancia son estáticos.

Lo que muestra en consola:

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_12.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
