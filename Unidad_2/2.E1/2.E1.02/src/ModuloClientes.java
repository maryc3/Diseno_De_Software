class ModuloClientes {
    public void mostrarClientes() {
        GestorConexion gestor = GestorConexion.obtenerInstancia();
        gestor.ejecutarConsulta("SELECT * FROM clientes");
    }
}
