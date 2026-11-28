import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

final class AuditorSeguridad {

  // unica instancia de la clase. Se crea al cargar la clase (es segura para varios hilos)
  private static final AuditorSeguridad instancia = new AuditorSeguridad();

  private List<RegistroAuditoria> traza;
  private int contadorRegistros;
  // cerrojo de lectura/escritura: varios hilos pueden leer a la vez,pero solo uno a la vez puede escribir.
  private ReentrantReadWriteLock cerrojo;

  // constructor privado con protección contra reflexión: si ya existe una instancia, lanza un error en vez de crear otra.
  private AuditorSeguridad() {
    if (instancia != null) {
      throw new IllegalStateException("Ya existe un auditor, no se puede crear otro");
    }
    traza = new ArrayList<RegistroAuditoria>();
    contadorRegistros = 0;
    cerrojo = new ReentrantReadWriteLock();
  }

  // devuelve siempre el mismo objeto
  public static AuditorSeguridad obtenerInstancia() {
    return instancia;
  }
  // agrega un evento al final de la traza.
  // El número y la fecha se asignan dentro del bloqueo de escritura,por eso el orden cronológico es estricto.
  public void registrarEvento(String idSesion, String operador, String accion) {
    cerrojo.writeLock().lock();
    try {
      contadorRegistros++;
      RegistroAuditoria registro = new RegistroAuditoria(contadorRegistros, idSesion, operador, accion, LocalDateTime.now());
      traza.add(registro);
    } finally {
      cerrojo.writeLock().unlock();
    }
  }

  public int getCantidadRegistros() {
    cerrojo.readLock().lock();
    try {
      return traza.size();
    } finally {
      cerrojo.readLock().unlock();
    }
  }
  // devuelve una copia de la traza que no se puede modificar
  public List<RegistroAuditoria> obtenerTraza() {
    cerrojo.readLock().lock();
    try {
      List<RegistroAuditoria> copia = new ArrayList<RegistroAuditoria>(traza);
      return Collections.unmodifiableList(copia);
    } finally {
      cerrojo.readLock().unlock();
    }
  }

  // comprueba que los números sean consecutivos (1, 2, 3...) y que ninguna fecha sea anterior a la del registro previo
  public boolean verificarIntegridad() {
    cerrojo.readLock().lock();
    try {
      for (int i = 0; i < traza.size(); i++) {
        RegistroAuditoria actual = traza.get(i);
        if (actual.getNumero() != i + 1) {
          return false;
        }
        if (i > 0) {
          RegistroAuditoria anterior = traza.get(i - 1);
          if (actual.getFechaHora().isBefore(anterior.getFechaHora())) {
            return false;
          }
        }
      }
      return true;
    } finally {
      cerrojo.readLock().unlock();
    }
  }
}
