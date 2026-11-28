import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class PuestoRecepcion {

private AdministradorTurnos administrador;

public PuestoRecepcion() {
administrador = AdministradorTurnos.obtenerInstancia();
}

public AdministradorTurnos getAdministrador() {
return administrador;
}

public void reservar(String paciente, String profesional, LocalDate fecha, LocalTime horario) {
String resultado = administrador.reservar(paciente, profesional, fecha, horario);
System.out.println("[Recepción] Reservar " + horario + " con " + profesional + " para " + paciente + ": " + resultado);
}

public void cancelar(String profesional, LocalDate fecha, LocalTime horario) {
boolean cancelado = administrador.cancelar(profesional, fecha, horario);
if (cancelado) {
System.out.println("[Recepción] Turno de las " + horario + " cancelado, el horario quedó libre");
} else {
System.out.println("[Recepción] No hay un turno reservado a las " + horario + ", la agenda no cambió");
}
}

public void mostrarAgenda(String profesional, LocalDate fecha) {
List<Turno> turnos = administrador.obtenerAgenda(profesional, fecha);
System.out.println("[Recepción] Agenda de " + profesional + ":");
for (int i = 0; i < turnos.size(); i++) {
if (turnos.get(i).estaLibre()) {
System.out.println("  " + turnos.get(i).getHorario() + " libre");
} else {
System.out.println("  " + turnos.get(i).getHorario() + " ocupado (" + turnos.get(i).getPaciente() + ")");
}
}
}
}
