# Ejercicio 19: Cola Compartida de Impresión Administrativa

## Archivos del ejercicio

Los archivos Java están separados: cada clase de nivel superior se encuentra en su propio archivo dentro de `src/`. Se conservaron los nombres de las clases y el código del ejercicio original.

- `Ejercicio_19.java` — clase principal con el método `main`.
- `TrabajoImpresion.java`.
- `GestorImpresion.java`.
- `HiloSector.java`.

## Descripción y funcionamiento

Problema:
Los sectores de recepción, facturación y archivo de un hospital usan una impresora administrativa compartida. Si envían documentos al mismo tiempo y cada uno usa su propio gestor, se pierden o se duplican trabajos.

Solución:
Se usa el patrón Singleton en la clase GestorImpresion: existe un único gestor y todos los sectores le envían sus documentos. En este ejercicio hay que diferenciar dos tipos de seguridad ante concurrencia. La primera es la creación de la instancia: se resuelve creando el gestor una sola vez, cuando se carga la clase (atributo static final), así dos hilos nunca pueden crear dos gestores. La segunda es la operación sobre la cola: se resuelve con synchronized en los métodos que usan la cola, porque aunque la instancia sea única, si dos hilos modifican la cola a la vez pueden perderse o duplicarse documentos. Cada documento recibe un identificador único y se procesan en el orden en que entraron a la cola. La impresión se simula con mensajes por pantalla.

Qué hace el programa:
- Lanza 10 hilos al mismo tiempo (los sectores recepción, facturación y archivo), y cada uno envía 4 documentos: 40 documentos en total.
- Comprueba que los 10 hilos y el main usaron el mismo gestor.
- Procesa todos los documentos en el orden de la cola, simulando la impresión con mensajes.
- Verifica que se procesaron los 40 documentos, que no quedó ninguno pendiente y que salieron en orden del 1 al 40, sin perder ni repetir ninguno.
- Emite un informe con el total de documentos y páginas, y el detalle por sector.
- Intenta encolar documentos sin nombre, con cero páginas y sin sector, y comprueba que se rechazan. También intenta imprimir con la cola vacía.

Explicación de la clase:
+ instancia: atributo estático y final que guarda el único gestor. Se crea al cargar la clase, por eso la creación es segura aunque muchos hilos la pidan a la vez.
+ cola: Queue privada (LinkedList) donde esperan los documentos. El primero que entra es el primero que sale.
+ procesados: lista privada con los documentos que ya se imprimieron, usada para el informe.
+ contadorIds: contador privado que se usa para darle un identificador único a cada documento.
+ Constructor privado: impide crear objetos con new desde otras clases.
+ obtenerInstancia(): devuelve siempre el mismo gestor. No necesita synchronized porque la instancia ya está creada.
+ TrabajoImpresion: clase inmutable con el identificador, el nombre, el sector y la cantidad de páginas del documento.
+ encolar(): es synchronized. Rechaza los datos vacíos o con páginas menores o iguales a cero. Si es válido, le asigna el siguiente identificador y lo agrega al final de la cola. Como el identificador y la posición en la cola se asignan juntos, el orden de los identificadores es el mismo que el de la cola.
+ procesarSiguiente(): es synchronized. Saca el primer documento con poll(), simula la impresión con un mensaje y lo guarda como procesado. Si la cola está vacía, avisa. Como cada documento se saca de la cola una sola vez, se procesa exactamente una vez.
+ procesarTodos(): repite procesarSiguiente() hasta que la cola queda vacía.
+ obtenerProcesados(): devuelve una copia de los trabajos procesados que no se puede modificar.
+ emitirInforme(): muestra el total de documentos y de páginas, y el detalle por sector.
+ HiloSector: clase que extiende Thread y simula un sector que envía documentos. Pide el gestor con obtenerInstancia() y encola sus documentos. Guarda la referencia para que el main pueda comprobar que todos usaron el mismo gestor.
+ Qué sector tiene sus documentos primero en la cola puede cambiar en cada ejecución, porque depende de qué hilo llega primero. Lo que no cambia es que siempre se procesan los 40, en orden y una sola vez cada uno.

Lo que muestra en consola: /

## Cómo ejecutarlo en IntelliJ IDEA

1. Abrí la carpeta de este ejercicio o creá/abrí un proyecto Java.
2. Marcá la carpeta `src` como **Sources Root** si IntelliJ no la reconoce automáticamente.
3. Abrí `Ejercicio_19.java`.
4. Ejecutá el método `main` con el botón verde que aparece junto a la declaración de `main`.

> Cada ejercicio es independiente. No mezcles los archivos `src` de ejercicios distintos en un mismo paquete, porque varios utilizan nombres de clases iguales (por ejemplo, `Terminal`).
