import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class Ejercicio_9 {

public static void main(String[] args) throws InterruptedException {
ColectorMetricas colector = ColectorMetricas.obtenerInstancia();

System.out.println("=== 1. Distintos módulos registran métricas ===");
    ModuloLogin moduloLogin = new ModuloLogin();
    ModuloPedidos moduloPedidos = new ModuloPedidos();
    moduloLogin.iniciarSesion(40);
    moduloLogin.iniciarSesion(60);
    moduloPedidos.crearPedido(120);
System.out.println("Métricas registradas: " + colector.getCantidadMetricas());

System.out.println();
System.out.println("=== 2. Exportar el resumen de las métricas ===");
System.out.println(colector.exportarResumen());

System.out.println();
System.out.println("=== 3. Cuatro interceptores registran métricas al mismo tiempo ===");
    Interceptor interceptor1 = new Interceptor(1000);
    Interceptor interceptor2 = new Interceptor(1000);
    Interceptor interceptor3 = new Interceptor(1000);
    Interceptor interceptor4 = new Interceptor(1000);
    interceptor1.start();
    interceptor2.start();
    interceptor3.start();
    interceptor4.start();
    interceptor1.join();
    interceptor2.join();
    interceptor3.join();
    interceptor4.join();
System.out.println("Peticiones esperadas: 4000");
System.out.println("Peticiones registradas: " + colector.getContador("peticiones_http"));
if (colector.getContador("peticiones_http") == 4000) {
      System.out.println("Resultado: CORRECTO (no se perdió ningún dato)");
 } else {
System.out.println("Resultado: ERROR (se perdieron datos)");
 }

System.out.println();
System.out.println("=== 4. Control de capacidad: se alcanzó el límite de métricas ===");
System.out.println("Límite de métricas: " + ColectorMetricas.LIMITE_METRICAS);
    colector.incrementarContador("metrica_extra");
    colector.registrarLatencia("latencia_extra", 15);
System.out.println("Métricas registradas: " + colector.getCantidadMetricas());
    colector.incrementarContador("logins");
System.out.println("Las métricas que ya existían siguen funcionando: logins = " + colector.getContador("logins"));

System.out.println();
System.out.println("=== 5. Limpiar las métricas ===");
    colector.limpiarMetricas();
System.out.println("Métricas registradas: " + colector.getCantidadMetricas());
    colector.incrementarContador("metrica_extra");
System.out.println("Ahora sí se puede registrar una nueva: " + colector.getCantidadMetricas() + " métrica");

System.out.println();
System.out.println("=== 6. Verificar que es una única instancia ===");
    ColectorMetricas colector1 = ColectorMetricas.obtenerInstancia();
    ColectorMetricas colector2 = ColectorMetricas.obtenerInstancia();
if (colector1 == colector2) {
System.out.println("colector1 y colector2 son el mismo objeto");
} else {
System.out.println("colector1 y colector2 son objetos distintos");
    }
  }
}
