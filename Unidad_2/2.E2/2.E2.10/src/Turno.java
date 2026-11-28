import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class Turno {

private final String profesional;
private final LocalDate fecha;
private final LocalTime horario;
private final String paciente;

public Turno(String profesional, LocalDate fecha, LocalTime horario, String paciente) {
this.profesional = profesional;
this.fecha = fecha;
this.horario = horario;
this.paciente = paciente;
}

public String getProfesional() {
return profesional;
}

public LocalDate getFecha() {
return fecha;
}

public LocalTime getHorario() {
return horario;
}

public String getPaciente() {
return paciente;
}

public boolean estaLibre() {
return paciente == null;
}
}
