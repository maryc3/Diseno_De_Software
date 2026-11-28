import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

public static void main(String[] args) {
File archivoAnterior = new File("registro.log");
archivoAnterior.delete();
System.out.println("=== 1. Uso del logger desde el main ===");
    Logger logger = Logger.obtenerInstancia();
    logger.info("La aplicación se inició correctamente");

System.out.println();
System.out.println("=== 2. Distintos módulos usan el mismo logger ===");
ModuloUsuarios moduloUsuarios = new ModuloUsuarios();
ModuloPagos moduloPagos = new ModuloPagos();
moduloUsuarios.iniciarSesion("agos");
moduloPagos.realizarPago(5000);
moduloPagos.realizarPago(15000);
moduloPagos.realizarPago(-200);

System.out.println();
System.out.println("=== 3. Verificar que es una única instancia ===");
Logger logger1 = Logger.obtenerInstancia();
Logger logger2 = Logger.obtenerInstancia();
    if (logger1 == logger2) {
System.out.println("logger1 y logger2 son el mismo objeto");
    } else {
System.out.println("logger1 y logger2 son objetos distintos");
}
logger2.info("La aplicación finalizó");
    System.out.println();
    System.out.println("=== 4. Contenido del archivo registro.log ===");
mostrarArchivo("registro.log");
}
 // se lee el archivo y lo muestra por pantalla
private static void mostrarArchivo(String rutaArchivo) {
try {
BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));
String linea = lector.readLine();
    while (linea != null) {
System.out.println(linea);
linea = lector.readLine();
}
lector.close();
} catch (IOException e) {
System.out.println("No se pudo leer el archivo: " + e.getMessage());
}
}
}
