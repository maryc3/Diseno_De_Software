import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Ejercicio_20 {
public static void main(String[] args) throws InterruptedException {

PuestoRecepcion recepcion = new PuestoRecepcion();
PuestoAutoservicio autoservicio = new PuestoAutoservicio();
AdministradorTurnos administrador = AdministradorTurnos.obtenerInstancia();
LocalDate fecha = LocalDate.of(2026, 11, 25);
String profesional1 = "Dra. Gómez";
String profesional2 = "Dr. Ruiz";

System.out.println(" 1-Se carga la agenda de los profesionales ");
administrador.cargarAgenda(profesional1, fecha, LocalTime.of(9, 0), 6, 30);
administrador.cargarAgenda(profesional2, fecha, LocalTime.of(10, 0), 4, 30);

System.out.println();
System.out.println(" 2-Recepción y autoservicio consultan la agenda inicial ");
recepcion.mostrarAgenda(profesional1, fecha);
autoservicio.mostrarAgenda(profesional1, fecha);

System.out.println();
System.out.println(" 3-Veinticuatro hilos intentan reservar el mismo turno ");
LocalTime horarioDisputado = LocalTime.of(9, 0);
int cantidadHilos = 24;
HiloPaciente[] hilos = new HiloPaciente[cantidadHilos];
for (int i = 0; i < cantidadHilos; i++) {
hilos[i] = new HiloPaciente("Paciente " + (i + 1), profesional1, fecha, horarioDisputado);
}
for (int i = 0; i < cantidadHilos; i++) {
hilos[i].start();
}
for (int i = 0; i < cantidadHilos; i++) {
hilos[i].join();
}
int reservados = 0;
int ocupados = 0;
String ganador = "";
for (int i = 0; i < cantidadHilos; i++) {
if (hilos[i].getResultado().equals("RESERVADO")) {
reservados++;
ganador = hilos[i].getPaciente();
} else if (hilos[i].getResultado().equals("OCUPADO")) {
ocupados++;
}
}
System.out.println("Solicitudes para las " + horarioDisputado + ": " + cantidadHilos);
System.out.println("Reservas exitosas: " + reservados);
System.out.println("Rechazadas por horario ocupado: " + ocupados);
System.out.println("El turno quedó para: " + ganador);
if (reservados == 1 && ocupados == cantidadHilos - 1) {
System.out.println("Resultado: CORRECTO (solo una solicitud consiguió el turno)");
} else {
System.out.println("Resultado: ERROR (se asignó el mismo turno más de una vez)");
}
boolean todasIguales = true;
for (int i = 0; i < cantidadHilos; i++) {
if (hilos[i].getAdministrador() != administrador) {
todasIguales = false;
}
}
if (todasIguales) {
System.out.println("Los 24 hilos y el main usaron el mismo administrador");
} else {
System.out.println("ERROR: hay administradores distintos");
}

System.out.println();
System.out.println(" 4-Los dos componentes ven la agenda actualizada ");
recepcion.mostrarAgenda(profesional1, fecha);
autoservicio.mostrarAgenda(profesional1, fecha);

System.out.println();
System.out.println(" 5-Recepción y autoservicio reservan otros horarios ");
recepcion.reservar("Paciente 51", profesional1, fecha, LocalTime.of(9, 30));
autoservicio.reservar("Paciente 52", profesional1, fecha, LocalTime.of(9, 30));
autoservicio.reservar("Paciente 52", profesional1, fecha, LocalTime.of(10, 0));
recepcion.reservar("Paciente 53", profesional2, fecha, LocalTime.of(10, 0));
recepcion.mostrarAgenda(profesional1, fecha);

System.out.println();
System.out.println(" 6-Cancelaciones ");
System.out.println("Turnos libres antes: " + administrador.getCantidadLibres());
recepcion.cancelar(profesional1, fecha, LocalTime.of(9, 0));
System.out.println("Turnos libres después de cancelar uno reservado: " + administrador.getCantidadLibres());
recepcion.cancelar(profesional1, fecha, LocalTime.of(15, 0));
autoservicio.cancelar(profesional1, fecha, LocalTime.of(10, 30));
System.out.println("Turnos libres después de cancelar turnos inexistentes: " + administrador.getCantidadLibres());
autoservicio.mostrarAgenda(profesional1, fecha);

System.out.println();
System.out.println(" 7-Datos inválidos y horarios que no existen ");
recepcion.reservar("   ", profesional1, fecha, LocalTime.of(11, 0));
autoservicio.reservar("Paciente 60", profesional1, fecha, LocalTime.of(20, 0));
System.out.println("Turnos libres (no cambió): " + administrador.getCantidadLibres());

System.out.println();
System.out.println(" 8-Verificar que es una única instancia ");
if (recepcion.getAdministrador() == autoservicio.getAdministrador()) {
System.out.println("Recepción y autoservicio usan el mismo administrador");
} else {
System.out.println("Recepción y autoservicio usan administradores distintos");
}
}
}
