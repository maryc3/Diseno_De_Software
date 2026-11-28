class ModuloPrestamos {

  private ConfiguracionBiblioteca configuracion;

  public ModuloPrestamos() {
    configuracion = ConfiguracionBiblioteca.obtenerInstancia();
  }

  public ConfiguracionBiblioteca getConfiguracion() {
    return configuracion;
  }

  public void mostrarConfiguracion() {
    System.out.println("[Préstamos] " + configuracion.getNombreBiblioteca()
        + " | máximo " + configuracion.getMaximoLibrosPorSocio() + " libros"
        + " | plazo " + configuracion.getPlazoDevolucionDias() + " días");
  }

  // Controla que el socio no supere el máximo de libros
  public void registrarPrestamo(String socio, int librosActuales) {
    if (librosActuales < configuracion.getMaximoLibrosPorSocio()) {
      System.out.println("[Préstamos] Préstamo aprobado para " + socio + ". Debe devolverlo en "
          + configuracion.getPlazoDevolucionDias() + " días");
    } else {
      System.out.println("[Préstamos] Préstamo rechazado para " + socio + ": ya tiene "
          + librosActuales + " libros (máximo " + configuracion.getMaximoLibrosPorSocio() + ")");
    }
  }
}
