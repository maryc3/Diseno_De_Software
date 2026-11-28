class VistaPerfil {
  public void mostrar() {
    GestorTemas gestor = GestorTemas.obtenerInstancia();
    System.out.println("[Vista Perfil] fondo " + gestor.getColorFondo() + " | texto " + gestor.getColorTexto());
  }
}
