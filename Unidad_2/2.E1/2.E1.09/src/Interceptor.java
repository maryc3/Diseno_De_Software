import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

class Interceptor extends Thread {

  private int cantidadPeticiones;

  public Interceptor(int cantidadPeticiones) {
    this.cantidadPeticiones = cantidadPeticiones;
  }

  public void run() {
    ColectorMetricas colector = ColectorMetricas.obtenerInstancia();
    for (int i = 0; i < cantidadPeticiones; i++) {
      colector.incrementarContador("peticiones_http");
      colector.registrarLatencia("latencia_http", 10 + (i % 5) * 10);
    }
  }
}
