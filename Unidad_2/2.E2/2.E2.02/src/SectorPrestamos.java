import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SectorPrestamos {
private RegistroActividades registro;
public SectorPrestamos() {
  registro = RegistroActividades.obtenerInstancia();
}
public RegistroActividades getRegistro() {
  return registro;
}
public void prestarLibro(String socio, String libro) {
  registro.registrar("Préstamos", "Se prestó \"" + libro + "\" a " + socio);
}
}
