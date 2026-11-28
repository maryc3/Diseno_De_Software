import java.util.LinkedList;
import java.util.Queue;

class Documento {

  private int numero;
  private String nombreArchivo;
  private String autor;

  public Documento(int numero, String nombreArchivo, String autor) {
    this.numero = numero;
    this.nombreArchivo = nombreArchivo;
    this.autor = autor;
  }

  public int getNumero() {
    return numero;
  }

  public String getNombreArchivo() {
    return nombreArchivo;
  }

  public String getAutor() {
    return autor;
  }
}
