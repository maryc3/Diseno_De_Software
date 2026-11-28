import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

class ModuloLogin {
  public void iniciarSesion(long tiempo) {
    ColectorMetricas colector = ColectorMetricas.obtenerInstancia();
    colector.incrementarContador("logins");
    colector.registrarLatencia("latencia_login", tiempo);
  }
}
