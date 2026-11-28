import java.util.LinkedList;
import java.util.Queue;

public class Main {
 public static void main(String[] args) throws InterruptedException {

ColaImpresion colaImpresion = ColaImpresion.obtenerInstancia();
System.out.println("=== 1. Cola de impresión ===");
    colaImpresion.encolar("contrato.pdf", "Ana");
    colaImpresion.encolar("factura.docx", "Luis");
System.out.println("Documentos pendientes: " + colaImpresion.getCantidadPendientes());

System.out.println();
System.out.println("=== 2. Imprimir el siguiente documento ===");
    colaImpresion.imprimirSiguiente();
System.out.println("Documentos pendientes: " + colaImpresion.getCantidadPendientes());

System.out.println();
System.out.println("=== 3. Tres terminales envían documentos al mismo tiempo ===");
    Terminal terminal1 = new Terminal("Valentina", 3);
    Terminal terminal2 = new Terminal("Sofía", 3);
    Terminal terminal3 = new Terminal("Guadalupe", 3);
    terminal1.start();
    terminal2.start();
    terminal3.start();
    terminal1.join();
    terminal2.join();
    terminal3.join();
System.out.println("Documentos pendientes: " + colaImpresion.getCantidadPendientes());

System.out.println();
System.out.println("=== 4. Imprimir todos los documentos en orden de llegada ===");
    colaImpresion.imprimirTodos();

System.out.println();
System.out.println("=== 5. Intentar imprimir con la cola vacía ===");
    colaImpresion.imprimirSiguiente();

System.out.println();
System.out.println("=== 6. Verificar que es una única instancia y que no se perdió nada ===");
    ColaImpresion cola1 = ColaImpresion.obtenerInstancia();
    ColaImpresion cola2 = ColaImpresion.obtenerInstancia();
    if (cola1 == cola2) {
      System.out.println("cola1 y cola2 son el mismo objeto");
    } else {
      System.out.println("cola1 y cola2 son objetos distintos");
    }
    System.out.println("Documentos en la cola: " + cola1.getTotalEncolados());
    System.out.println("Documentos impresos: " + cola1.getTotalImpresos());
    if (cola1.getTotalEncolados() == cola1.getTotalImpresos()) {
      System.out.println("Resultado: CORRECTO (no se perdió ningún documento)");
    } else {
      System.out.println("Resultado: ERROR (hay documentos perdidos)");
    }
  }
}
