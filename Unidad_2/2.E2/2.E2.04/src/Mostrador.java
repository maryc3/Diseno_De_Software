import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class Mostrador {
private String nombre;
private AdministradorPrestamos administrador;

  public Mostrador(String nombre) {
    this.nombre = nombre;
    administrador = AdministradorPrestamos.obtenerInstancia();
  }
public AdministradorPrestamos getAdministrador() {
    return administrador;
  }
public void prestar(String idEjemplar, String socio, LocalDate fecha) {
    System.out.println("[" + nombre + "] Prestar " + idEjemplar + " a " + socio);
    administrador.registrarPrestamo(idEjemplar, socio, fecha);
  }
public void devolver(String idEjemplar) {
    System.out.println("[" + nombre + "] Devolver " + idEjemplar);
    administrador.registrarDevolucion(idEjemplar);
}
public void mostrarPrestamosDe(String socio) {
    List<Prestamo> prestamos = administrador.consultarPrestamosDe(socio);
System.out.println("[" + nombre + "] Préstamos activos de " + socio + " (" + prestamos.size() + "):");
    for (int i = 0; i < prestamos.size(); i++) {
 System.out.println("  " + prestamos.get(i).getIdEjemplar() + " desde el " + prestamos.get(i).getFechaTexto());
    }
  }
}
