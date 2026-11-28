final class ControladorHardware {
// Única instancia de la clase
  private static ControladorHardware instancia;

  private String puerto;
  private boolean conectado;
  private boolean ocupado;
  private String comandoActual;
  private int cantidadComandos;
  // Constructor privado: no se puede usar "new" desde otras clases
  private ControladorHardware() {
    puerto = "COM3";
    conectado = false;
    ocupado = false;
    comandoActual = "";
    cantidadComandos = 0;
  }
// Devuelve siempre el mismo objeto
  public static synchronized ControladorHardware obtenerInstancia() {
    if (instancia == null) {
      instancia = new ControladorHardware();
    }
    return instancia;
  }

  // Simula la conexión con el dispositivo
  public synchronized void conectar() {
    if (conectado) {
      System.out.println("[Hardware] El puerto " + puerto + " ya estaba conectado");
    } else {
      conectado = true;
      System.out.println("[Hardware] Dispositivo conectado en el puerto " + puerto);
    }
  }
// Simula la desconexión del dispositivo
  public synchronized void desconectar() {
    conectado = false;
    ocupado = false;
    System.out.println("[Hardware] Dispositivo desconectado");
  }
// Valida si se puede enviar una nueva instrucción tiene que estar conectado y no estar ejecutando otro comando
  public synchronized boolean estaDisponible() {
    return conectado && !ocupado;
  }
// Simula el envío de un comando. Solo se envía si el dispositivo está disponible.
  public synchronized boolean enviarComando(String comando) {
    if (!estaDisponible()) {
      System.out.println("[Hardware] No se pudo enviar \"" + comando + "\": el dispositivo no está disponible");
      return false;
    }
    ocupado = true;
    comandoActual = comando;
    cantidadComandos++;
    System.out.println("[Hardware] Comando enviado al puerto " + puerto + ": " + comando);
    return true;
  }

// Simula que el dispositivo terminó de ejecutar el comando y queda libre
  public synchronized void finalizarComando() {
    if (ocupado) {
      System.out.println("[Hardware] El dispositivo terminó de ejecutar: " + comandoActual);
      ocupado = false;
      comandoActual = "";
    }
  }
 // Lee el estado operacional actual
  public synchronized String leerEstado() {
    if (!conectado) {
      return "DESCONECTADO";
    } else if (ocupado) {
      return "OCUPADO (ejecutando " + comandoActual + ")";
    } else {
      return "LISTO";
    }
  }
public synchronized int getCantidadComandos() {
    return cantidadComandos;
  }
}
