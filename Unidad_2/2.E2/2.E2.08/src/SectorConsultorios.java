import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SectorConsultorios {
private RegistroMovimientos registro;
public SectorConsultorios() {
registro = RegistroMovimientos.obtenerInstancia();
}
public RegistroMovimientos getRegistro() {
return registro;
}
public void consumirInsumo(String codigoInsumo, int cantidad, LocalDate fecha) {
registro.registrar(codigoInsumo, TipoMovimiento.SALIDA, cantidad, "Consultorios", fecha);
}
}
