import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

class MetricaLatencia {

  private long cantidad;
  private long total;
  private long minimo;
  private long maximo;

  public MetricaLatencia() {
    cantidad = 0;
    total = 0;
    minimo = Long.MAX_VALUE;
    maximo = 0;
  }
  // synchronized: solo bloquea esta métrica, no todo el colector
  public synchronized void registrar(long milisegundos) {
    cantidad++;
    total = total + milisegundos;
    if (milisegundos < minimo) {
      minimo = milisegundos;
    }
    if (milisegundos > maximo) {
      maximo = milisegundos;
    }
  }

  public synchronized String getResumen() {
    long promedio = total / cantidad;
    return "cantidad " + cantidad + ", promedio " + promedio + " ms, mínimo " + minimo + " ms, máximo " + maximo + " ms";
  }
}
