import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class Prestamo {
private final String idEjemplar;
private final String socio;
private final LocalDate fecha;

public Prestamo(String idEjemplar, String socio, LocalDate fecha) {
    this.idEjemplar = idEjemplar;
    this.socio = socio;
    this.fecha = fecha;
  }
public String getIdEjemplar() {
    return idEjemplar;
  }
public String getSocio() {
    return socio;
  }
public LocalDate getFecha() {
    return fecha;
  }
public String getFechaTexto() {
    return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
  }
}
