import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Ejercicio_19 {
public static void main(String[] args) throws InterruptedException {

String[] sectores = {"Recepción", "Facturación", "Archivo"};
int cantidadHilos = 10;
int documentosPorHilo = 4;

System.out.println(" 1-Diez hilos envían documentos al mismo tiempo ");
HiloSector[] hilos = new HiloSector[cantidadHilos];
for (int i = 0; i < cantidadHilos; i++) {
hilos[i] = new HiloSector(i + 1, sectores[i % 3], documentosPorHilo);
}
for (int i = 0; i < cantidadHilos; i++) {
hilos[i].start();
}
for (int i = 0; i < cantidadHilos; i++) {
hilos[i].join();
}
GestorImpresion gestor = GestorImpresion.obtenerInstancia();
System.out.println("Hilos: " + cantidadHilos);
System.out.println("Documentos esperados: " + (cantidadHilos * documentosPorHilo));
System.out.println("Documentos en la cola: " + gestor.getCantidadPendientes());

System.out.println();
System.out.println(" 2-Todos los hilos usaron la misma instancia ");
boolean todasIguales = true;
for (int i = 0; i < cantidadHilos; i++) {
if (hilos[i].getGestor() != gestor) {
todasIguales = false;
}
}
if (todasIguales) {
System.out.println("Los 10 hilos y el main usaron el mismo gestor de impresión");
} else {
System.out.println("ERROR: hay gestores distintos");
}

System.out.println();
System.out.println(" 3-Se procesan los documentos en el orden de la cola ");
gestor.procesarTodos();

System.out.println();
System.out.println(" 4-Verificar que cada documento se procesó una sola vez ");
List<TrabajoImpresion> procesados = gestor.obtenerProcesados();
System.out.println("Documentos procesados: " + procesados.size());
System.out.println("Documentos pendientes: " + gestor.getCantidadPendientes());
boolean ordenCorrecto = true;
for (int i = 0; i < procesados.size(); i++) {
if (procesados.get(i).getId() != i + 1) {
ordenCorrecto = false;
}
}
if (ordenCorrecto && procesados.size() == cantidadHilos * documentosPorHilo) {
System.out.println("Resultado: CORRECTO (se procesaron en orden del 1 al " + procesados.size()
+ ", sin perder ni repetir ninguno)");
} else {
System.out.println("Resultado: ERROR (hay documentos perdidos, repetidos o desordenados)");
}

System.out.println();
System.out.println(" 5-Informe de trabajos procesados ");
gestor.emitirInforme();

System.out.println();
System.out.println(" 6-Documentos inválidos y cola vacía ");
gestor.encolar("", "Archivo", 5);
gestor.encolar("informe.pdf", "Archivo", 0);
gestor.encolar("informe.pdf", "   ", 3);
System.out.println("Documentos en la cola: " + gestor.getCantidadPendientes());
gestor.procesarSiguiente();
}
}
