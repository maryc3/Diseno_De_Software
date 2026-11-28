import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class Movimiento {

private final String codigoInsumo;
private final TipoMovimiento tipo;
private final int cantidad;
private final String sector;
private final LocalDate fecha;

public Movimiento(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector, LocalDate fecha) {
this.codigoInsumo = codigoInsumo;
this.tipo = tipo;
this.cantidad = cantidad;
this.sector = sector;
this.fecha = fecha;
}
public String getCodigoInsumo() {
return codigoInsumo;
}
public TipoMovimiento getTipo() {
return tipo;
}
public int getCantidad() {
return cantidad;
}
public String getSector() {
return sector;
}
public String texto() {
return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + " | " + tipo + " | "
+ codigoInsumo + " x " + cantidad + " | " + sector;
}
}
