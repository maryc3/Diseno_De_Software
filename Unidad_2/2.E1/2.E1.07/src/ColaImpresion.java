import java.util.LinkedList;
import java.util.Queue;

class ColaImpresion {

  // Única instancia de la clase
  private static ColaImpresion instancia;

  // La cola es privada: nadie de afuera puede tocarla directamente
  private Queue<Documento> cola;
  private int contadorNumeros;
  private int totalEncolados;
  private int totalImpresos;

  // Constructor privado: no se puede usar "new" desde otras clases
  private ColaImpresion() {
    cola = new LinkedList<Documento>();
    contadorNumeros = 0;
    totalEncolados = 0;
    totalImpresos = 0;
  }

  // Devuelve siempre el mismo objeto
  public static synchronized ColaImpresion obtenerInstancia() {
    if (instancia == null) {
      instancia = new ColaImpresion();
    }
    return instancia;
  }

  // Agrega un documento al final de la cola.
  // Es synchronized para que dos hilos no modifiquen la cola al mismo tiempo.
  public synchronized void encolar(String nombreArchivo, String autor) {
    contadorNumeros++;
    Documento documento = new Documento(contadorNumeros, nombreArchivo, autor);
    cola.add(documento);
    totalEncolados++;
    System.out.println("[Cola] Documento #" + documento.getNumero() + " encolado: "
        + nombreArchivo + " (autor: " + autor + ")");
  }

  // Saca el primer documento de la cola y simula su impresión
  public synchronized void imprimirSiguiente() {
    Documento documento = cola.poll();
    if (documento == null) {
      System.out.println("[Impresora] No hay documentos para imprimir");
    } else {
      System.out.println("[Impresora] Imprimiendo documento #" + documento.getNumero() + ": "
          + documento.getNombreArchivo() + " (autor: " + documento.getAutor() + ")");
      totalImpresos++;
    }
  }

  // Imprime todos los documentos que están en la cola, uno por uno
  public synchronized void imprimirTodos() {
    while (!cola.isEmpty()) {
      imprimirSiguiente();
    }
  }

  public synchronized int getCantidadPendientes() {
    return cola.size();
  }

  public synchronized int getTotalEncolados() {
    return totalEncolados;
  }

  public synchronized int getTotalImpresos() {
    return totalImpresos;
  }
}
