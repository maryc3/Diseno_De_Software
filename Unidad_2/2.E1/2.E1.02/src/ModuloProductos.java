class ModuloProductos {
    public void cambiarPrecio() {
        GestorConexion gestor = GestorConexion.obtenerInstancia();
        gestor.ejecutarActualizacion("UPDATE productos SET precio = 1500 WHERE id = 7");
    }
}
