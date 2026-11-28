import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class Actividad {

  private final LocalDateTime fechaHora;
  private final String sector;
  private final String descripcion;

  public Actividad(LocalDateTime fechaHora, String sector, String descripcion) {
    this.fechaHora = fechaHora;
    this.sector = sector;
    this.descripcion = descripcion;
  }

  public LocalDateTime getFechaHora() {
    return fechaHora;
  }

  public String getSector() {
    return sector;
  }

  public String getDescripcion() {
    return descripcion;
  }

  // Devuelve la actividad como texto, con la fecha y la hora separadas
  public String texto() {
    DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
    return fechaHora.format(formatoFecha) + " " + fechaHora.format(formatoHora)
        + " | " + sector + " | " + descripcion;
  }
}
