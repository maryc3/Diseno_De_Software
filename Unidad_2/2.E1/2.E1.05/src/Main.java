public class Main {
public static void main(String[] args) {
 System.out.println("=== 1. Obtener el controlador del dispositivo ===");
    ControladorHardware controlador = ControladorHardware.obtenerInstancia();
    System.out.println("Estado inicial: " + controlador.leerEstado());

    System.out.println();
    System.out.println("=== 2. Enviar un comando con el dispositivo desconectado ===");
    ModuloBrazoRobotico moduloBrazo = new ModuloBrazoRobotico();
    ModuloCinta moduloCinta = new ModuloCinta();
    moduloBrazo.moverBrazo();

    System.out.println();
    System.out.println("=== 3. Conectar el dispositivo ===");
    controlador.conectar();
    System.out.println("Estado: " + controlador.leerEstado());

    System.out.println();
    System.out.println("=== 4. El brazo robótico envía un comando ===");
    moduloBrazo.moverBrazo();
    System.out.println("Estado: " + controlador.leerEstado());

    System.out.println();
    System.out.println("=== 5. La cinta intenta enviar un comando mientras el dispositivo está ocupado ===");
    moduloCinta.activarCinta();

    System.out.println();
    System.out.println("=== 6. El brazo termina y la cinta puede enviar su comando ===");
    controlador.finalizarComando();
    moduloCinta.activarCinta();
    controlador.finalizarComando();
    System.out.println("Estado: " + controlador.leerEstado());

    System.out.println();
    System.out.println("=== 7. Verificar que es una única instancia ===");
    ControladorHardware controlador1 = ControladorHardware.obtenerInstancia();
    ControladorHardware controlador2 = ControladorHardware.obtenerInstancia();
    if (controlador1 == controlador2) {
      System.out.println("controlador1 y controlador2 son el mismo objeto");
    } else {
      System.out.println("controlador1 y controlador2 son objetos distintos");
    }
    System.out.println("Comandos enviados en total: " + controlador1.getCantidadComandos());
    controlador1.desconectar();
  }
}
