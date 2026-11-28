import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

class ModuloPedidos {
  public void crearPedido(long tiempo) {
    ColectorMetricas colector = ColectorMetricas.obtenerInstancia();
    colector.incrementarContador("pedidos");
    colector.registrarLatencia("latencia_pedidos", tiempo);
  }
}
