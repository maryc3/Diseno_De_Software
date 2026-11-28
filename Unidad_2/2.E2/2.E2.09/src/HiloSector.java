import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class HiloSector extends Thread {

private int numero;
private String sector;
private int cantidadDocumentos;
private GestorImpresion gestor;

public HiloSector(int numero, String sector, int cantidadDocumentos) {
this.numero = numero;
this.sector = sector;
this.cantidadDocumentos = cantidadDocumentos;
}

public GestorImpresion getGestor() {
return gestor;
}

public void run() {
gestor = GestorImpresion.obtenerInstancia();
for (int i = 1; i <= cantidadDocumentos; i++) {
int paginas = 1 + (numero + i) % 5;
gestor.encolar("documento_h" + numero + "_" + i + ".pdf", sector, paginas);
}
}
}
