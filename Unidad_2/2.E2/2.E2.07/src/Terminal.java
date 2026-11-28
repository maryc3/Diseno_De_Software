import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Terminal {

  private String nombre;
  private GeneradorNumeros generador;

  public Terminal(String nombre) {
    this.nombre = nombre;
    generador = GeneradorNumeros.obtenerInstancia();
  }

  public String getNombre() {
    return nombre;
  }

  public GeneradorNumeros getGenerador() {
    return generador;
  }

  // Pide un número y lo muestra
  public void solicitarNumero() {
    int numero = generador.generarNumero(nombre);
    System.out.println("[" + nombre + "] Entregó el número " + numero);
  }

  // Pide un número sin mostrar nada
  public void solicitarNumeroEnSilencio() {
    generador.generarNumero(nombre);
  }
}
