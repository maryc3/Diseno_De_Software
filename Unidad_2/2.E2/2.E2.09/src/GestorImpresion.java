import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class GestorImpresion {
// unica instancia de la clase. Se crea una sola vez, cuando se carga la clase.
private static final GestorImpresion instancia = new GestorImpresion();

private Queue<TrabajoImpresion> cola;
private List<TrabajoImpresion> procesados;
private int contadorIds;
// constructor privado: no se puede usar "new" desde otras clases
private GestorImpresion() {
cola = new LinkedList<TrabajoImpresion>();
procesados = new ArrayList<TrabajoImpresion>();
contadorIds = 0;
}
// devuelve siempre el mismo objeto (no hace falta synchronized: la instancia ya está creada)
public static GestorImpresion obtenerInstancia() {
return instancia;
}
// agrega un documento al final de la cola y le asigna un identificador único.
// es synchronized: el número y la posición en la cola se asignan juntos.
public synchronized int encolar(String nombre, String sector, int paginas) {
if (nombre == null || nombre.trim().equals("")) {
System.out.println("[Gestor] Documento rechazado: falta el nombre");
return -1;
}
if (sector == null || sector.trim().equals("")) {
System.out.println("[Gestor] Documento rechazado: falta el sector");
return -1;
}
if (paginas <= 0) {
System.out.println("[Gestor] Documento rechazado: la cantidad de páginas debe ser positiva (" + paginas + ")");
return -1;
}
contadorIds++;
cola.add(new TrabajoImpresion(contadorIds, nombre, sector, paginas));
return contadorIds;
}

// saca el primer documento de la cola, simula la impresión y lo guarda como procesado
public synchronized void procesarSiguiente() {
TrabajoImpresion trabajo = cola.poll();
if (trabajo == null) {
System.out.println("[Impresora] No hay documentos para imprimir");
return;
}
System.out.println("[Impresora] Imprimiendo #" + trabajo.getId() + " " + trabajo.getNombre()
+ " (" + trabajo.getSector() + ", " + trabajo.getPaginas() + " páginas)");
procesados.add(trabajo);
}
// procesa todos los documentos que hay en la cola, uno por uno
public synchronized void procesarTodos() {
while (!cola.isEmpty()) {
procesarSiguiente();
}
}
public synchronized int getCantidadPendientes() {
return cola.size();
}
// devuelve una copia de los trabajos procesados que no se puede modificar
public synchronized List<TrabajoImpresion> obtenerProcesados() {
List<TrabajoImpresion> copia = new ArrayList<TrabajoImpresion>(procesados);
return Collections.unmodifiableList(copia);
}
// muestra un informe con los trabajos procesados: total y detalle por sector
public synchronized void emitirInforme() {
int totalPaginas = 0;
List<String> sectores = new ArrayList<String>();
for (int i = 0; i < procesados.size(); i++) {
totalPaginas = totalPaginas + procesados.get(i).getPaginas();
if (!sectores.contains(procesados.get(i).getSector())) {
sectores.add(procesados.get(i).getSector());
}
}
Collections.sort(sectores);

System.out.println("Documentos procesados: " + procesados.size());
System.out.println("Páginas impresas: " + totalPaginas);
for (int i = 0; i < sectores.size(); i++) {
int documentos = 0;
int paginas = 0;
for (int j = 0; j < procesados.size(); j++) {
if (procesados.get(j).getSector().equals(sectores.get(i))) {
documentos++;
paginas = paginas + procesados.get(j).getPaginas();
}
}
System.out.println("  " + sectores.get(i) + ": " + documentos + " documentos, " + paginas + " páginas");
}
}
}
