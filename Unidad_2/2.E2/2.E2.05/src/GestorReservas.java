import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class GestorReservas {
// Cantidad de lugares de la sala
  public static final int CAPACIDAD = 10;
// Única instancia de la clase
  private static GestorReservas instancia;
// Socios que tienen una reserva activa (un socio no puede estar dos veces)
  private Set<String> reservasActivas;
// Constructor privado: no se puede usar "new" desde otras clases
  private GestorReservas() {
    reservasActivas = new HashSet<String>();
  }
// Devuelve siempre el mismo objeto. Es synchronized para que dos hilos no creen dos gestores al mismo tiempo.
  public static synchronized GestorReservas obtenerInstancia() {
    if (instancia == null) {
      instancia = new GestorReservas();
    }
    return instancia;
  }

  // intenta reservar un lugar. La comprobación y el registro se hacen juntos, sin que otro hilo pueda meterse en el medio (operación atómica).
  // Devuelve: ACEPTADA, DUPLICADA, SIN_LUGARES o SOCIO_INVALIDO.
  public synchronized String reservar(String socio) {
    if (socio == null || socio.trim().equals("")) {
      return "SOCIO_INVALIDO";
    }
    if (reservasActivas.contains(socio)) {
      return "DUPLICADA";
    }
    if (reservasActivas.size() >= CAPACIDAD) {
      return "SIN_LUGARES";
    }
    reservasActivas.add(socio);
    return "ACEPTADA";
  }

  // cancela la reserva de un socio. Devuelve false si no tenía una reserva.
  public synchronized boolean cancelar(String socio) {
    return reservasActivas.remove(socio);
  }
  // los lugares disponibles se calculan a partir de las reservas, así nunca quedan negativos
  public synchronized int getLugaresDisponibles() {
    return CAPACIDAD - reservasActivas.size();
  }
  public synchronized int getCantidadReservas() {
    return reservasActivas.size();
  }
  // devuelve una copia ordenada de las reservas que no se puede modificar
  public synchronized List<String> getReservasActivas() {
    List<String> copia = new ArrayList<String>(reservasActivas);
    Collections.sort(copia);
    return Collections.unmodifiableList(copia);
  }
}
