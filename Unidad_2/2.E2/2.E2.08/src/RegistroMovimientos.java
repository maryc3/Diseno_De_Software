import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class RegistroMovimientos {

// unica instancia de la clase
private static RegistroMovimientos instancia;

// la lista es privada: nadie de afuera puede modificarla directamente
private List<Movimiento> movimientos;

// constructor privado: no se puede usar "new" desde otras clases
private RegistroMovimientos() {
movimientos = new ArrayList<Movimiento>();
}

// devuelve siempre el mismo objeto
public static RegistroMovimientos obtenerInstancia() {
if (instancia == null) {
instancia = new RegistroMovimientos();
}
return instancia;
}

// registra un movimiento. Controla los datos y, en las salidas, que alcance el saldo.
public void registrar(String codigoInsumo, TipoMovimiento tipo, int cantidad, String sector, LocalDate fecha) {
if (codigoInsumo == null || codigoInsumo.trim().equals("")) {
System.out.println("[Registro] Movimiento rechazado: falta el código del insumo");
return;
}
if (sector == null || sector.trim().equals("")) {
System.out.println("[Registro] Movimiento rechazado: falta el sector");
return;
}
if (tipo == null || fecha == null) {
System.out.println("[Registro] Movimiento rechazado: faltan el tipo o la fecha");
return;
}
if (cantidad <= 0) {
System.out.println("[Registro] Movimiento rechazado: la cantidad debe ser positiva (" + cantidad + ")");
return;
}
if (tipo == TipoMovimiento.SALIDA) {
int saldo = calcularSaldo(codigoInsumo);
if (cantidad > saldo) {
System.out.println("[Registro] Salida rechazada de " + codigoInsumo + ": se piden " + cantidad
+ " y el saldo es " + saldo);
return;
}
}
movimientos.add(new Movimiento(codigoInsumo, tipo, cantidad, sector, fecha));
System.out.println("(Registro)" + tipo + " registrada: " + codigoInsumo + " x " + cantidad + " (" + sector + ")");
}

// devuelve una copia del historial que no se puede modificar
public List<Movimiento> obtenerHistorial() {
List<Movimiento> copia = new ArrayList<Movimiento>(movimientos);
return Collections.unmodifiableList(copia);
}

// devuelve los movimientos de un insumo
public List<Movimiento> filtrarPorInsumo(String codigoInsumo) {
List<Movimiento> filtrados = new ArrayList<Movimiento>();
for (int i = 0; i < movimientos.size(); i++) {
if (movimientos.get(i).getCodigoInsumo().equals(codigoInsumo)) {
filtrados.add(movimientos.get(i));
}
}
return Collections.unmodifiableList(filtrados);
}

// devuelve los movimientos de un sector
public List<Movimiento> filtrarPorSector(String sector) {
List<Movimiento> filtrados = new ArrayList<Movimiento>();
for (int i = 0; i < movimientos.size(); i++) {
if (movimientos.get(i).getSector().equalsIgnoreCase(sector)) {
filtrados.add(movimientos.get(i));
}
}
return Collections.unmodifiableList(filtrados);
}

// calcula el saldo de un insumo: suma las entradas y resta las salidas
public int calcularSaldo(String codigoInsumo) {
int saldo = 0;
for (int i = 0; i < movimientos.size(); i++) {
Movimiento movimiento = movimientos.get(i);
if (movimiento.getCodigoInsumo().equals(codigoInsumo)) {
if (movimiento.getTipo() == TipoMovimiento.ENTRADA) {
saldo = saldo + movimiento.getCantidad();
} else {
saldo = saldo - movimiento.getCantidad();
}
}
}
return saldo;
}

public int getCantidadMovimientos() {
return movimientos.size();
}
}
