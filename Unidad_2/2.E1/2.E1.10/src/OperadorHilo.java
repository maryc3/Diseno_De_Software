import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class OperadorHilo extends Thread {

  private String idSesion;
  private String operador;
  private int cantidadAcciones;

  public OperadorHilo(String idSesion, String operador, int cantidadAcciones) {
    this.idSesion = idSesion;
    this.operador = operador;
    this.cantidadAcciones = cantidadAcciones;
  }

  public void run() {
    AuditorSeguridad auditor = AuditorSeguridad.obtenerInstancia();
    for (int i = 1; i <= cantidadAcciones; i++) {
      auditor.registrarEvento(idSesion, operador, "ACCION CRITICA " + i);
    }
  }
}
