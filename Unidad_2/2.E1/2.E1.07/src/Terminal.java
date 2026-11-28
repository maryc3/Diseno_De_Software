import java.util.LinkedList;
import java.util.Queue;

class Terminal extends Thread {

  private String autor;
  private int cantidadDocumentos;

  public Terminal(String autor, int cantidadDocumentos) {
    this.autor = autor;
    this.cantidadDocumentos = cantidadDocumentos;
  }

  public void run() {
    ColaImpresion colaImpresion = ColaImpresion.obtenerInstancia();
    for (int i = 1; i <= cantidadDocumentos; i++) {
      colaImpresion.encolar("informe" + i + "_" + autor + ".pdf", autor);
    }
  }
}
