class ModuloBrazoRobotico {
  public void moverBrazo() {
    ControladorHardware controlador = ControladorHardware.obtenerInstancia();
    if (controlador.estaDisponible()) {
      controlador.enviarComando("MOVER_BRAZO 90");
    } else {
      System.out.println("[Brazo] El dispositivo no está disponible, no se envía el comando");
    }
  }
}
