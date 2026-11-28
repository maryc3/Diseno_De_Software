import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class AdministradorTurnos {

// Única instancia de la clase. Se crea una sola vez, cuando se carga la clase.
private static final AdministradorTurnos instancia = new AdministradorTurnos();

// La agenda es privada: la clave identifica a cada horario (profesional, fecha y hora)
private Map<String, Turno> agenda;

// Constructor privado: no se puede usar "new" desde otras clases
private AdministradorTurnos() {
agenda = new LinkedHashMap<String, Turno>();
}

// Devuelve siempre el mismo objeto
public static AdministradorTurnos obtenerInstancia() {
return instancia;
}

// Arma la clave que identifica un horario de un profesional en una fecha
private String clave(String profesional, LocalDate fecha, LocalTime horario) {
return profesional + "|" + fecha + "|" + horario;
}

// Carga horarios disponibles para un profesional en una fecha
public synchronized void cargarAgenda(String profesional, LocalDate fecha, LocalTime inicio, int cantidad, int minutos) {
for (int i = 0; i < cantidad; i++) {
LocalTime horario = inicio.plusMinutes(i * minutos);
agenda.put(clave(profesional, fecha, horario), new Turno(profesional, fecha, horario, null));
}
System.out.println("[Administrador] Agenda cargada: " + profesional + ", " + fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
+ ", " + cantidad + " horarios desde las " + inicio);
}

// Reserva un turno. Devuelve: RESERVADO, OCUPADO, NO_EXISTE o DATOS_INVALIDOS.
// Es synchronized: mientras un hilo comprueba y asigna, ningún otro puede entrar.
public synchronized String reservar(String paciente, String profesional, LocalDate fecha, LocalTime horario) {
if (paciente == null || paciente.trim().equals("") || profesional == null || fecha == null || horario == null) {
return "DATOS_INVALIDOS";
}
String claveTurno = clave(profesional, fecha, horario);
Turno turno = agenda.get(claveTurno);
if (turno == null) {
return "NO_EXISTE";
}
if (!turno.estaLibre()) {
return "OCUPADO";
}
agenda.put(claveTurno, new Turno(profesional, fecha, horario, paciente));
return "RESERVADO";
}

// Cancela un turno reservado y libera el horario. Si no hay un turno reservado, no cambia nada.
public synchronized boolean cancelar(String profesional, LocalDate fecha, LocalTime horario) {
String claveTurno = clave(profesional, fecha, horario);
Turno turno = agenda.get(claveTurno);
if (turno == null || turno.estaLibre()) {
return false;
}
agenda.put(claveTurno, new Turno(profesional, fecha, horario, null));
return true;
}

// Devuelve la agenda de un profesional en una fecha (libres y ocupados) en una lista que no se puede modificar
public synchronized List<Turno> obtenerAgenda(String profesional, LocalDate fecha) {
List<Turno> turnos = new ArrayList<Turno>();
for (Turno turno : agenda.values()) {
if (turno.getProfesional().equals(profesional) && turno.getFecha().equals(fecha)) {
turnos.add(turno);
}
}
return Collections.unmodifiableList(turnos);
}

// Cuenta los horarios libres de toda la agenda
public synchronized int getCantidadLibres() {
int libres = 0;
for (Turno turno : agenda.values()) {
if (turno.estaLibre()) {
libres++;
}
}
return libres;
}
}
