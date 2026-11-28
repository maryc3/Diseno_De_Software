import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

final class RegistroAuditoria {

  private final int numero;
  private final String idSesion;
  private final String operador;
  private final String accion;
  private final LocalDateTime fechaHora;

  public RegistroAuditoria(int numero, String idSesion, String operador, String accion, LocalDateTime fechaHora) {
    this.numero = numero;
    this.idSesion = idSesion;
    this.operador = operador;
    this.accion = accion;
    this.fechaHora = fechaHora;
  }

  public int getNumero() {
    return numero;
  }

  public LocalDateTime getFechaHora() {
    return fechaHora;
  }

  public String descripcion() {
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    return "#" + numero + " [" + fechaHora.format(formato) + "] sesión " + idSesion
        + " | operador: " + operador + " | " + accion;
  }
}
