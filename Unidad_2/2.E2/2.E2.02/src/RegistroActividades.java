import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class RegistroActividades {

  // unica instancia de la clase
  private static RegistroActividades instancia;
 // la lista es privada: nadie de afuera puede modificarla directamente
  private List<Actividad> actividades;

  // Constructor privado: no se puede usar "new" desde otras clases
  private RegistroActividades() {
    actividades = new ArrayList<Actividad>();
  }
  // devuelve siempre el mismo objeto
  public static RegistroActividades obtenerInstancia() {
    if (instancia == null) {
      instancia = new RegistroActividades();
    }
    return instancia;
  }

  // Agrega una actividad al final del historial, con la fecha y hora actuales.
  // Rechaza el sector o la descripción vacíos.
  public void registrar(String sector, String descripcion) {
    if (sector == null || sector.trim().equals("")) {
      System.out.println("[Registro] No se registró: el sector no puede estar vacío");
      return;
    }
    if (descripcion == null || descripcion.trim().equals("")) {
      System.out.println("[Registro] No se registró: la descripción no puede estar vacía");
      return;
    }
    Actividad actividad = new Actividad(LocalDateTime.now(), sector, descripcion);
    actividades.add(actividad);
  }

  // devuelve una copia del historial que no se puede modificar
  public List<Actividad> obtenerHistorial() {
    List<Actividad> copia = new ArrayList<Actividad>(actividades);
    return Collections.unmodifiableList(copia);
  }
  // evuelve solo las actividades de un sector
  public List<Actividad> filtrarPorSector(String sector) {
    List<Actividad> filtradas = new ArrayList<Actividad>();
    for (int i = 0; i < actividades.size(); i++) {
      Actividad actividad = actividades.get(i);
      if (actividad.getSector().equalsIgnoreCase(sector)) {
        filtradas.add(actividad);
      }
    }
    return Collections.unmodifiableList(filtradas);
  }
public int getCantidadEventos() {
  return actividades.size();
  }
}
