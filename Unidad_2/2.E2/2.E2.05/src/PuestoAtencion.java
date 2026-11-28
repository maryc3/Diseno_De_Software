import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class PuestoAtencion extends Thread {

  private String socio;
  private GestorReservas gestor;
  private String resultado;

  public PuestoAtencion(String socio) {
    this.socio = socio;
    resultado = "";
  }
  public void run() {
    gestor = GestorReservas.obtenerInstancia();
    resultado = gestor.reservar(socio);
  }
  public String getResultado() {
    return resultado;
  }
  public GestorReservas getGestor() {
    return gestor;
  }
}
