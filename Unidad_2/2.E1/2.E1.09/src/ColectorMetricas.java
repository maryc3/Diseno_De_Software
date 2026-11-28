import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

class ColectorMetricas {

  // límite de métricas distintas (es chico para poder probarlo en el ejercicio)
  public static final int LIMITE_METRICAS = 6;

  // unica instancia de la clase. Se crea al cargar la clase, así obtenerInstancia()
  // no necesita bloquear a los hilos cada vez que se la pide.
  private static final ColectorMetricas instancia = new ColectorMetricas();

  // estructuras seguras para varios hilos (no hace falta bloquear todo el colector)
  private ConcurrentHashMap<String, AtomicLong> contadores;
  private ConcurrentHashMap<String, MetricaLatencia> latencias;

  // se usa solo para crear métricas nuevas, así no se pasa del límite
  private Object candado;

  // constructor privado: no se puede usar "new" desde otras clases
  private ColectorMetricas() {
    contadores = new ConcurrentHashMap<String, AtomicLong>();
    latencias = new ConcurrentHashMap<String, MetricaLatencia>();
    candado = new Object();
  }

  // devuelve siempre el mismo objeto
  public static ColectorMetricas obtenerInstancia() {
    return instancia;
  }

  //suma 1 a un contador. Si el contador no existe, se crea.
  public void incrementarContador(String nombre) {
    AtomicLong contador = contadores.get(nombre);
    if (contador == null) {
      contador = crearContador(nombre);
    }
    if (contador != null) {
      contador.incrementAndGet();
    }
  }
  // registra el tiempo de una operación (en milisegundos)
  public void registrarLatencia(String nombre, long milisegundos) {
    MetricaLatencia latencia = latencias.get(nombre);
    if (latencia == null) {
      latencia = crearLatencia(nombre);
    }
    if (latencia != null) {
      latencia.registrar(milisegundos);
    }
  }
  // devuelve un resumen con todas las métricas acumuladas hasta el momento
  public String exportarResumen() {
    String resumen = "----- Resumen de métricas -----\n";
    resumen = resumen + "Contadores:\n";
    Map<String, AtomicLong> contadoresOrdenados = new TreeMap<String, AtomicLong>(contadores);
    for (String nombre : contadoresOrdenados.keySet()) {
      resumen = resumen + "  " + nombre + " = " + contadoresOrdenados.get(nombre).get() + "\n";
    }
    resumen = resumen + "Latencias:\n";
    Map<String, MetricaLatencia> latenciasOrdenadas = new TreeMap<String, MetricaLatencia>(latencias);
    for (String nombre : latenciasOrdenadas.keySet()) {
      resumen = resumen + "  " + nombre + " -> " + latenciasOrdenadas.get(nombre).getResumen() + "\n";
    }
    resumen = resumen + "-------------------------------";
    return resumen;
  }
  // borra todas las métricas para liberar memoria
  public void limpiarMetricas() {
    synchronized (candado) {
      contadores.clear();
      latencias.clear();
    }
    System.out.println("[Colector] Se limpiaron las métricas");
  }

  public long getContador(String nombre) {
    AtomicLong contador = contadores.get(nombre);
    if (contador == null) {
      return 0;
    }
    return contador.get();
  }

  public int getCantidadMetricas() {
    return contadores.size() + latencias.size();
  }
  // crea un contador nuevo, solo si no se alcanzó el límite
  private AtomicLong crearContador(String nombre) {
    synchronized (candado) {
      AtomicLong contador = contadores.get(nombre);
      if (contador == null) {
        if (getCantidadMetricas() >= LIMITE_METRICAS) {
          System.out.println("[Colector] Límite alcanzado, se descarta la métrica " + nombre);
          return null;
        }
        contador = new AtomicLong(0);
        contadores.put(nombre, contador);
      }
      return contador;
    }
  }
  // crea una métrica de latencia nueva, solo si no se alcanzó el límite
  private MetricaLatencia crearLatencia(String nombre) {
    synchronized (candado) {
      MetricaLatencia latencia = latencias.get(nombre);
      if (latencia == null) {
        if (getCantidadMetricas() >= LIMITE_METRICAS) {
          System.out.println("[Colector] Límite alcanzado, se descarta la métrica " + nombre);
          return null;
        }
        latencia = new MetricaLatencia();
        latencias.put(nombre, latencia);
      }
      return latencia;
    }
  }
}
