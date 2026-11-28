import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio_12 {
 public static void main(String[] args) {

    SectorPrestamos sectorPrestamos = new SectorPrestamos();
    SectorDevoluciones sectorDevoluciones = new SectorDevoluciones();
    SectorAtencionSocios sectorAtencion = new SectorAtencionSocios();

System.out.println("---- 1. Los tres sectores registran actividades ----");
    sectorPrestamos.prestarLibro("Gonzalo", "Rayuela");
    sectorAtencion.registrarSocio("Franco");
    sectorDevoluciones.devolverLibro("Valentina", "El Aleph");
    sectorPrestamos.prestarLibro("Francisco", "Ficciones");
    sectorAtencion.consultarCatalogo("Valentina");
    sectorDevoluciones.devolverLibro("Valentina", "Rayuela");

    RegistroActividades registro = RegistroActividades.obtenerInstancia();

System.out.println();
System.out.println("---- 2. Historial completo (en orden de incorporación) ----");
    List<Actividad> historial = registro.obtenerHistorial();
    for (int i = 0; i < historial.size(); i++) {
System.out.println((i + 1) + ". " + historial.get(i).texto());
    }

System.out.println();
System.out.println("---- 3. Filtrar actividades por sector ----");
    mostrarSector(registro, "Préstamos");
    mostrarSector(registro, "Devoluciones");
    mostrarSector(registro, "Atención a socios");
    mostrarSector(registro, "Administración");

System.out.println();
System.out.println("---- 4. Cantidad total de eventos ----");
System.out.println("Eventos registrados: " + registro.getCantidadEventos());

System.out.println();
System.out.println("---- 5. La colección interna está protegida ----");
  try {
      historial.remove(0);
System.out.println("ERROR: se pudo borrar una actividad");
  } catch (UnsupportedOperationException e) {
System.out.println("No se puede borrar una actividad desde la consulta");
    }
 try {
      historial.clear();
System.out.println("ERROR: se pudo vaciar el historial");
  } catch (UnsupportedOperationException e) {
System.out.println("No se puede vaciar el historial desde la consulta");
  }
    registro.registrar("", "Actividad sin sector");
    registro.registrar("Préstamos", "   ");
System.out.println("Eventos registrados (no cambió): " + registro.getCantidadEventos());

System.out.println();
System.out.println("=== 6. Verificar que es una única instancia ===");
    RegistroActividades registro1 = RegistroActividades.obtenerInstancia();
    RegistroActividades registro2 = RegistroActividades.obtenerInstancia();
  if (registro1 == registro2) {
System.out.println("registro1 y registro2 son el mismo objeto");
   } else {
System.out.println("registro1 y registro2 son objetos distintos");
   }
  if (sectorPrestamos.getRegistro() == sectorDevoluciones.getRegistro()
        && sectorDevoluciones.getRegistro() == sectorAtencion.getRegistro()) {
System.out.println("Los tres sectores usan el mismo registro");
    } else {
      System.out.println("Los sectores usan registros distintos");
    }
  }
// muestra las actividades de un sector
  private static void mostrarSector(RegistroActividades registro, String sector) {
    List<Actividad> actividades = registro.filtrarPorSector(sector);
System.out.println("Sector " + sector + " (" + actividades.size() + " actividades):");
  for (int i = 0; i < actividades.size(); i++) {
System.out.println("  - " + actividades.get(i).texto());
    }
  }
}
