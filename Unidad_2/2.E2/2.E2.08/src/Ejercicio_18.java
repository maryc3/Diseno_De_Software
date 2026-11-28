import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio_18 {
public static void main(String[] args) {

SectorDeposito deposito = new SectorDeposito();
SectorConsultorios consultorios = new SectorConsultorios();
SectorLaboratorio laboratorio = new SectorLaboratorio();
RegistroMovimientos registro = RegistroMovimientos.obtenerInstancia();

System.out.println(" 1-El depósito carga el saldo inicial con movimientos de entrada ");
deposito.recibirInsumo("GAS-01", 100, LocalDate.of(2026, 11, 1));
deposito.recibirInsumo("JER-05", 200, LocalDate.of(2026, 11, 1));
deposito.recibirInsumo("ALC-02", 40, LocalDate.of(2026, 11, 2));

System.out.println();
System.out.println(" 2-Los tres sectores registran movimientos ");
consultorios.consumirInsumo("GAS-01", 30, LocalDate.of(2026, 11, 3));
consultorios.consumirInsumo("JER-05", 80, LocalDate.of(2026, 11, 3));
laboratorio.consumirInsumo("GAS-01", 20, LocalDate.of(2026, 11, 4));
laboratorio.consumirInsumo("JER-05", 40, LocalDate.of(2026, 11, 4));
laboratorio.consumirInsumo("ALC-02", 15, LocalDate.of(2026, 11, 4));
deposito.recibirInsumo("GAS-01", 50, LocalDate.of(2026, 11, 5));

System.out.println();
System.out.println(" 3-Historial completo ");
List<Movimiento> historial = registro.obtenerHistorial();
for (int i = 0; i < historial.size(); i++) {
System.out.println((i + 1) + ". " + historial.get(i).texto());
}

System.out.println();
System.out.println(" 4-Filtrar por insumo y por sector ");
mostrarLista("Movimientos del insumo JER-05", registro.filtrarPorInsumo("JER-05"));
mostrarLista("Movimientos del sector Consultorios", registro.filtrarPorSector("Consultorios"));

System.out.println();
System.out.println(" 5-Saldo de cada insumo ");
System.out.println("GAS-01: " + registro.calcularSaldo("GAS-01"));
System.out.println("JER-05: " + registro.calcularSaldo("JER-05"));
System.out.println("ALC-02: " + registro.calcularSaldo("ALC-02"));

System.out.println();
System.out.println(" 6-Movimientos inválidos (se rechazan) ");
System.out.println("Movimientos registrados antes: " + registro.getCantidadMovimientos());
consultorios.consumirInsumo("ALC-02", 30, LocalDate.of(2026, 11, 6));
consultorios.consumirInsumo("GAS-77", 5, LocalDate.of(2026, 11, 6));
laboratorio.consumirInsumo("JER-05", 0, LocalDate.of(2026, 11, 6));
laboratorio.consumirInsumo("JER-05", -10, LocalDate.of(2026, 11, 6));
deposito.recibirInsumo("   ", 10, LocalDate.of(2026, 11, 6));
System.out.println("Movimientos registrados después: " + registro.getCantidadMovimientos());
System.out.println("Saldo de ALC-02 (no cambió): " + registro.calcularSaldo("ALC-02"));

System.out.println();
System.out.println(" 7-Los movimientos no se pueden editar ni eliminar ");
try {
historial.remove(0);
System.out.println("ERROR: se pudo borrar un movimiento");
} catch (UnsupportedOperationException e) {
System.out.println("No se puede borrar un movimiento desde el código cliente");
}
try {
historial.set(0, historial.get(1));
System.out.println("ERROR: se pudo reemplazar un movimiento");
} catch (UnsupportedOperationException e) {
System.out.println("No se puede reemplazar un movimiento desde el código cliente");
}

System.out.println();
System.out.println(" 8-Verificar que es una única instancia ");
if (deposito.getRegistro() == consultorios.getRegistro()
&& consultorios.getRegistro() == laboratorio.getRegistro()) {
System.out.println("Los tres sectores usan el mismo registro");
} else {
System.out.println("Los sectores usan registros distintos");
}
}
// muestra una lista de movimientos con un título
private static void mostrarLista(String titulo, List<Movimiento> movimientos) {
System.out.println(titulo + " (" + movimientos.size() + "):");
for (int i = 0; i < movimientos.size(); i++) {
System.out.println("  " + movimientos.get(i).texto());
}
}
}
