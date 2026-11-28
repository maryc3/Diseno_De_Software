import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SectorDevoluciones {
private RegistroActividades registro;

public SectorDevoluciones() {
  registro = RegistroActividades.obtenerInstancia();
}
public RegistroActividades getRegistro() {
  return registro;
}
public void devolverLibro(String socio, String libro) {
  registro.registrar("Devoluciones", socio + " devolvió \"" + libro + "\"");
}
}
