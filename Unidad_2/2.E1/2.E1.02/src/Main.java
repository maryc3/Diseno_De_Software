public class Main {
 public static void main(String[] args) {

System.out.println("=== 1. Abrir la conexión ===");
 GestorConexion gestor = GestorConexion.obtenerInstancia();
   gestor.abrirConexion();

System.out.println();
System.out.println("=== 2. Los módulos usan la misma conexión ===");
ModuloClientes moduloClientes = new ModuloClientes();
ModuloProductos moduloProductos = new ModuloProductos();
        moduloClientes.mostrarClientes();
        moduloProductos.cambiarPrecio();

System.out.println();
System.out.println("=== 3. Verificar que es una única instancia ===");
        GestorConexion gestor1 = GestorConexion.obtenerInstancia();
        GestorConexion gestor2 = GestorConexion.obtenerInstancia();
    if (gestor1 == gestor2) {
System.out.println("gestor1 y gestor2 son el mismo objeto");
    } else {
    System.out.println("gestor1 y gestor2 son objetos distintos");
}

System.out.println();
System.out.println("=== 4. Intentar abrir la conexión otra vez ===");
gestor2.abrirConexion();

System.out.println();
System.out.println("=== 5. Estado de la conexión ===");
System.out.println("Estado: " + gestor.getEstado());
gestor.cerrarConexion();
System.out.println("Estado: " + gestor2.getEstado());
moduloClientes.mostrarClientes();

System.out.println();
System.out.println("Fin del programa");
}
}
