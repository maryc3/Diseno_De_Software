import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class AdministradorPrestamos {

// unica instancia de la clase
  private static AdministradorPrestamos instancia;

// préstamos activos: la clave es el identificador del ejemplar.
// como las claves no se repiten, un ejemplar no puede tener dos préstamos a la vez.
  private Map<String, Prestamo> prestamosActivos;

// constructor privado: no se puede usar "new" desde otras clases
  private AdministradorPrestamos() {
    prestamosActivos = new LinkedHashMap<String, Prestamo>();
  }

// devuelve siempre el mismo objeto
  public static AdministradorPrestamos obtenerInstancia() {
    if (instancia == null) {
      instancia = new AdministradorPrestamos();
    }
    return instancia;
  }
// registra un préstamo, siempre que el ejemplar no esté prestado
  public void registrarPrestamo(String idEjemplar, String socio, LocalDate fecha) {
    if (idEjemplar == null || idEjemplar.trim().equals("")) {
      System.out.println("[Administrador] Préstamo rechazado: falta el identificador del ejemplar");
      return;
    }
    if (socio == null || socio.trim().equals("")) {
      System.out.println("[Administrador] Préstamo rechazado: falta el nombre del socio");
      return;
    }
    if (fecha == null) {
      System.out.println("[Administrador] Préstamo rechazado: falta la fecha");
      return;
    }
    Prestamo prestamoExistente = prestamosActivos.get(idEjemplar);
    if (prestamoExistente != null) {
      System.out.println("[Administrador] Préstamo rechazado: el ejemplar " + idEjemplar
          + " ya está prestado a " + prestamoExistente.getSocio()
          + " desde el " + prestamoExistente.getFechaTexto());
      return;
    }
    prestamosActivos.put(idEjemplar, new Prestamo(idEjemplar, socio, fecha));
    System.out.println("[Administrador] Préstamo registrado: " + idEjemplar + " a " + socio);
  }

// registra una devolución. Si el ejemplar no está prestado, se rechaza sin cambiar nada.
  public void registrarDevolucion(String idEjemplar) {
    Prestamo prestamo = prestamosActivos.get(idEjemplar);
    if (prestamo == null) {
      System.out.println("[Administrador] Devolución rechazada: el ejemplar " + idEjemplar
          + " no tiene un préstamo activo");
      return;
    }
    prestamosActivos.remove(idEjemplar);
    System.out.println("[Administrador] Devolución registrada: " + idEjemplar
        + " (lo tenía " + prestamo.getSocio() + "). El ejemplar queda disponible");
  }

// devuelve los préstamos activos de un socio
  public List<Prestamo> consultarPrestamosDe(String socio) {
    List<Prestamo> prestamosSocio = new ArrayList<Prestamo>();
    for (Prestamo prestamo : prestamosActivos.values()) {
      if (prestamo.getSocio().equals(socio)) {
        prestamosSocio.add(prestamo);
      }
    }
    return Collections.unmodifiableList(prestamosSocio);
  }

  public int getCantidadPrestamosActivos() {
    return prestamosActivos.size();
  }
}
