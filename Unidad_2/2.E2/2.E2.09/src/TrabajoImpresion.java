import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

final class TrabajoImpresion {

private final int id;
private final String nombre;
private final String sector;
private final int paginas;

public TrabajoImpresion(int id, String nombre, String sector, int paginas) {
this.id = id;
this.nombre = nombre;
this.sector = sector;
this.paginas = paginas;
}
public int getId() {
return id;
}
public String getNombre() {
return nombre;
}
public String getSector() {
return sector;
}
public int getPaginas() {
return paginas;
}
}
