import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class HiloPaciente extends Thread {

private String paciente;
private String profesional;
private LocalDate fecha;
private LocalTime horario;
private String resultado;
private AdministradorTurnos administrador;

public HiloPaciente(String paciente, String profesional, LocalDate fecha, LocalTime horario) {
this.paciente = paciente;
this.profesional = profesional;
this.fecha = fecha;
this.horario = horario;
resultado = "";
}

public String getPaciente() {
return paciente;
}

public String getResultado() {
return resultado;
}

public AdministradorTurnos getAdministrador() {
return administrador;
}

public void run() {
administrador = AdministradorTurnos.obtenerInstancia();
resultado = administrador.reservar(paciente, profesional, fecha, horario);
}
}
