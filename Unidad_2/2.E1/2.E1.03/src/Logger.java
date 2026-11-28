import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Logger {
    private static Logger instancia;
private String archivoLog;
 // Constructor privado: no se puede usar "new" desde otras clases
 private Logger() {
     archivoLog = "registro.log";
}
// va a devvolver siempre el mismo objeto
  public static synchronized Logger obtenerInstancia() {
        if (instancia == null) {
instancia = new Logger();}
    return instancia;
 }
// registra un mensaje informativo
 public void info(String mensaje) {
    registrar("INFO", mensaje);
    }
 // registra una advertencia
 public void warning(String mensaje) {
   registrar("WARNING", mensaje);
 }

// registra un error
    public void error(String mensaje) {
  registrar("ERROR", mensaje);
 }
// Arma la línea con la fecha y hora, y la escribe.
// Es synchronized para que dos hilos no escriban al mismo tiempo.
    private synchronized void registrar(String nivel, String mensaje) {
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaHora = ahora.format(formato);

        String linea = "[" + fechaHora + "] [" + nivel + "] " + mensaje;

        // Se muestra por consola
        System.out.println(linea);

 // Se guarda en el archivo (true = agrega al final sin borrar lo anterior)
        try {
            FileWriter escritor = new FileWriter(archivoLog, true);
            escritor.write(linea + "\n");
            escritor.close();
        } catch (IOException e) {
            System.out.println("No se pudo escribir en el archivo: " + e.getMessage());
        }
    }
}
