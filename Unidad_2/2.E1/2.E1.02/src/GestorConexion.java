class GestorConexion {

private static GestorConexion instancia;

    private boolean conectada;

    // privado no se puede usar "new" desde otras clases
private GestorConexion() {
conectada = false;
}
 // devuelve siempre el mismo objeto
public static GestorConexion obtenerInstancia() {
if (instancia == null) {
instancia = new GestorConexion();
}
return instancia;
}
// simula abrir la conexión con la base de datos
public void abrirConexion() {
if (conectada) {
System.out.println("La conexión ya estaba abierta, se usa la misma");
} else {
conectada = true;
System.out.println("Conexión abierta con la base de datos");
}
}
 // simula cerrar la conexión
 public void cerrarConexion() {
    if (conectada) {
    conectada = false;
System.out.println("Conexión cerrada");
} else {
System.out.println("No hay ninguna conexión abierta");
}
}
// Simula una consulta (SELECT)
public void ejecutarConsulta(String consulta) {
    if (conectada) {
System.out.println("La consulta fue: " + consulta);
    } else {
System.out.println("No se puede ejecutar la consulta, la conexión está cerrada");
}
}
//simula una actualización (INSERT, UPDATE o DELETE)
public void ejecutarActualizacion(String actualizacion) {
    if (conectada) {
System.out.println("Actualización ejecutada: " + actualizacion);
} else {
System.out.println("No se puede ejecutar la actualización, la conexión está cerrada");
}
}
 // devuelve el estado de la conexión como texto
public String getEstado() {
    if (conectada) {
return "CONECTADA";
} else {
return "CERRADA";
}
}
}
