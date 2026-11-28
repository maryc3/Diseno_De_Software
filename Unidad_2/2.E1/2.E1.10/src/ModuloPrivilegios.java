import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class ModuloPrivilegios {
  public void cambiarPrivilegio(String idSesion, String operador, String nuevoRol) {
    AuditorSeguridad auditor = AuditorSeguridad.obtenerInstancia();
    auditor.registrarEvento(idSesion, operador, "CAMBIO DE PRIVILEGIO a " + nuevoRol);
    System.out.println("[Privilegios] " + operador + " cambió su privilegio a " + nuevoRol);
  }
}
