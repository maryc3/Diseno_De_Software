import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SectorAtencionSocios {

  private RegistroActividades registro;
public SectorAtencionSocios() {
  registro = RegistroActividades.obtenerInstancia();
}
public RegistroActividades getRegistro() {
  return registro;
}
public void registrarSocio(String socio) {
  registro.registrar("Atención a socios", "Se inscribió al socio " + socio);
}

public void consultarCatalogo(String socio) {
  registro.registrar("Atención a socios", socio + " consultó el catálogo");
}
}
