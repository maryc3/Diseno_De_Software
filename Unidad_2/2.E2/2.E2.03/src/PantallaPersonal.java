import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class PantallaPersonal {

  private CatalogoLibros catalogo;

  public PantallaPersonal() {
    catalogo = CatalogoLibros.obtenerInstancia();
  }

  public CatalogoLibros getCatalogo() {
    return catalogo;
  }

  public void agregarLibro(String codigo, String titulo, String autor, int cantidad) {
    catalogo.agregarLibro(codigo, titulo, autor, cantidad);
  }

  public void actualizarEjemplares(String codigo, int nuevaCantidad) {
    catalogo.actualizarCantidad(codigo, nuevaCantidad);
  }
}
