import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SectorDeposito {
private RegistroMovimientos registro;
public SectorDeposito() {
registro = RegistroMovimientos.obtenerInstancia();
}
public RegistroMovimientos getRegistro() {
return registro;
}
public void recibirInsumo(String codigoInsumo, int cantidad, LocalDate fecha) {
registro.registrar(codigoInsumo, TipoMovimiento.ENTRADA, cantidad, "Depósito", fecha);
}
}
