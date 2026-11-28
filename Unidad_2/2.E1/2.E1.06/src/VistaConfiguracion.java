class VistaConfiguracion {
  public void elegirTema(String tema) {
    GestorTemas gestor = GestorTemas.obtenerInstancia();
    gestor.cambiarTema(tema);
  }

  public void mostrar() {
    GestorTemas gestor = GestorTemas.obtenerInstancia();
    System.out.println("[Vista Configuración] fondo " + gestor.getColorFondo() + " | texto " + gestor.getColorTexto());
  }
}
