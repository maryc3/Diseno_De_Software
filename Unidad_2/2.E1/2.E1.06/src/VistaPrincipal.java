class VistaPrincipal {
  public void mostrar() {
    GestorTemas gestor = GestorTemas.obtenerInstancia();
    System.out.println("[Vista Principal] fondo " + gestor.getColorFondo() + " | texto " + gestor.getColorTexto());
  }
}
