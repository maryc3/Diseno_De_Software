import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio_17 {

  public static void main(String[] args) {

    Terminal terminal1 = new Terminal("Terminal 1");
    Terminal terminal2 = new Terminal("Terminal 2");
    Terminal terminal3 = new Terminal("Terminal 3");
    Terminal[] terminales = {terminal1, terminal2, terminal3};
    GeneradorNumeros generador = GeneradorNumeros.obtenerInstancia();

    System.out.println("=== 1. Estado inicial ===");
    System.out.println("Último número emitido: " + generador.getUltimoNumero());

    System.out.println();
    System.out.println("=== 2. Cada terminal pide un número ===");
    terminal1.solicitarNumero();
    terminal2.solicitarNumero();
    terminal3.solicitarNumero();

    System.out.println();
    System.out.println("=== 3. Consultar el último número sin incrementar el contador ===");
    System.out.println("Último número emitido: " + generador.getUltimoNumero());
    System.out.println("Último número emitido: " + generador.getUltimoNumero());
    System.out.println("Números emitidos hasta ahora: " + generador.getCantidadEmitidos());

    System.out.println();
    System.out.println("=== 4. Las terminales piden números alternadamente ===");
    for (int i = 4; i <= 21; i++) {
      Terminal terminal = terminales[(i - 1) % 3];
      terminal.solicitarNumeroEnSilencio();
    }
    System.out.println("Solicitudes realizadas en total: " + generador.getCantidadEmitidos());
    System.out.println("Último número emitido: " + generador.getUltimoNumero());

    System.out.println();
    System.out.println("=== 5. Historial de números entregados ===");
    List<NumeroEmitido> historial = generador.obtenerHistorial();
    for (int i = 0; i < historial.size(); i++) {
      System.out.println("  Número " + historial.get(i).getNumero() + " -> " + historial.get(i).getTerminal());
    }

    System.out.println();
    System.out.println("=== 6. Verificar que no hay números repetidos ===");
    boolean consecutivos = true;
    for (int i = 0; i < historial.size(); i++) {
      if (historial.get(i).getNumero() != i + 1) {
        consecutivos = false;
      }
    }
    if (consecutivos) {
      System.out.println("Resultado: CORRECTO (los " + historial.size() + " números son consecutivos y no se repite ninguno)");
    } else {
      System.out.println("Resultado: ERROR (hay números repetidos o salteados)");
    }
    for (int i = 0; i < terminales.length; i++) {
      System.out.println(terminales[i].getNombre() + " entregó " + contarNumeros(historial, terminales[i].getNombre()) + " números");
    }

    System.out.println();
    System.out.println("=== 7. Verificar que es una única instancia ===");
    if (terminal1.getGenerador() == terminal2.getGenerador()
        && terminal2.getGenerador() == terminal3.getGenerador()) {
      System.out.println("Las tres terminales usan el mismo generador");
    } else {
      System.out.println("Las terminales usan generadores distintos");
    }
    System.out.println("El contador es privado: las terminales solo pueden pedir un número, no cambiarlo");
  }

  // Cuenta cuántos números entregó una terminal
  private static int contarNumeros(List<NumeroEmitido> historial, String terminal) {
    int cantidad = 0;
    for (int i = 0; i < historial.size(); i++) {
      if (historial.get(i).getTerminal().equals(terminal)) {
        cantidad++;
      }
    }
    return cantidad;
  }
}
