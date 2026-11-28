class ModuloConsultas {
private ConfiguracionBiblioteca configuracion;
  public ModuloConsultas() {
    configuracion = ConfiguracionBiblioteca.obtenerInstancia();
  }
public ConfiguracionBiblioteca getConfiguracion() {
   return configuracion;
  }
public void mostrarConfiguracion() {
System.out.println("[Consultas] " + configuracion.getNombreBiblioteca()
        + " | máximo " + configuracion.getMaximoLibrosPorSocio() + " libros"
        + " | plazo " + configuracion.getPlazoDevolucionDias() + " días");
  }
}
