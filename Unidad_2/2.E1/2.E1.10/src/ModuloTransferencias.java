import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class ModuloTransferencias {
  public void transferir(String idSesion, String operador, int monto) {
    AuditorSeguridad auditor = AuditorSeguridad.obtenerInstancia();
    auditor.registrarEvento(idSesion, operador, "TRANSFERENCIA de $" + monto);
    System.out.println("[Transferencias] " + operador + " realizó una transferencia de $" + monto);
  }
}
