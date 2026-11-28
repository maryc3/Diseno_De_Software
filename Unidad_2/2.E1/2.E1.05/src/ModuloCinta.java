class ModuloCinta {
  public void activarCinta() {
    ControladorHardware controlador = ControladorHardware.obtenerInstancia();
    if (controlador.estaDisponible()) {
      controlador.enviarComando("ACTIVAR_CINTA");
    } else {
      System.out.println("[Cinta] El dispositivo no está disponible, no se envía el comando");
    }
  }
}
