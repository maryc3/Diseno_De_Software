import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class Libro {
  private final String codigo;
  private final String titulo;
  private final String autor;
  private final int cantidad;

  public Libro(String codigo, String titulo, String autor, int cantidad) {
    this.codigo = codigo;
    this.titulo = titulo;
    this.autor = autor;
    this.cantidad = cantidad;
  }

  public String getCodigo() {
    return codigo;
  }
  public String getTitulo() {
    return titulo;
  }
  public String getAutor() {
    return autor;
  }
  public int getCantidad() {
    return cantidad;
  }
  public String texto() {
    return "[" + codigo + "] " + titulo + " - " + autor + " (" + cantidad + " ejemplares)";
  }
}
