import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class PantallaConsulta {

  private CatalogoLibros catalogo;

  public PantallaConsulta() {
    catalogo = CatalogoLibros.obtenerInstancia();
  }

  public CatalogoLibros getCatalogo() {
    return catalogo;
  }

  public void mostrarCatalogo() {
    List<Libro> libros = catalogo.listarLibros();
    System.out.println("[Consulta] Catálogo (" + libros.size() + " títulos):");
    for (int i = 0; i < libros.size(); i++) {
      System.out.println("  " + libros.get(i).texto());
    }
  }

  public void buscar(String texto) {
    List<Libro> encontrados = catalogo.buscar(texto);
    System.out.println("[Consulta] Búsqueda \"" + texto + "\": " + encontrados.size() + " resultado(s)");
    for (int i = 0; i < encontrados.size(); i++) {
      System.out.println("  " + encontrados.get(i).texto());
    }
  }
}
