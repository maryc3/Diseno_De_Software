import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class CatalogoLibros {
  // unica instancia de la clase
  private static CatalogoLibros instancia;
  // la lista es privada: nadie de afuera puede modificarla directamente
  private List<Libro> libros;
  // constructor privado: no se puede usar "new" desde otras clases
  private CatalogoLibros() {
    libros = new ArrayList<Libro>();
  }
  // devuelve siempre el mismo objeto
  public static CatalogoLibros obtenerInstancia() {
    if (instancia == null) {
      instancia = new CatalogoLibros();
    }
    return instancia;
  }
 // agrega un libro. Rechaza códigos repetidos o vacíos, títulos vacíos y cantidades negativas.
  public void agregarLibro(String codigo, String titulo, String autor, int cantidad) {
    if (codigo == null || codigo.trim().equals("")) {
      System.out.println("[Catálogo] No se agregó: el código no puede estar vacío");
      return;
    }
    if (buscarPosicion(codigo) != -1) {
      System.out.println("[Catálogo] No se agregó: ya existe un libro con el código " + codigo);
      return;
    }
    if (titulo == null || titulo.trim().equals("")) {
      System.out.println("[Catálogo] No se agregó: el título no puede estar vacío");
      return;
    }
    if (cantidad < 0) {
      System.out.println("[Catálogo] No se agregó: la cantidad no puede ser negativa (" + cantidad + ")");
      return;
    }
    libros.add(new Libro(codigo, titulo, autor, cantidad));
    System.out.println("[Catálogo] Libro agregado: " + titulo);
  }
  // actualiza la cantidad de ejemplares de un libro
  public void actualizarCantidad(String codigo, int nuevaCantidad) {
    int posicion = buscarPosicion(codigo);
    if (posicion == -1) {
      System.out.println("[Catálogo] No se actualizó: no existe el código " + codigo);
      return;
    }
    if (nuevaCantidad < 0) {
      System.out.println("[Catálogo] No se actualizó: la cantidad no puede ser negativa (" + nuevaCantidad + ")");
      return;
    }
    Libro libroViejo = libros.get(posicion);
    Libro libroNuevo = new Libro(libroViejo.getCodigo(), libroViejo.getTitulo(), libroViejo.getAutor(), nuevaCantidad);
    libros.set(posicion, libroNuevo);
    System.out.println("[Catálogo] Ejemplares de \"" + libroViejo.getTitulo() + "\" actualizados a " + nuevaCantidad);
  }
  // busca los libros cuyo título o autor contengan el texto (sin distinguir mayúsculas)
  public List<Libro> buscar(String texto) {
    List<Libro> encontrados = new ArrayList<Libro>();
    String textoBuscado = texto.toLowerCase();
    for (int i = 0; i < libros.size(); i++) {
      Libro libro = libros.get(i);
      if (libro.getTitulo().toLowerCase().contains(textoBuscado)
          || libro.getAutor().toLowerCase().contains(textoBuscado)) {
        encontrados.add(libro);
      }
    }
    return Collections.unmodifiableList(encontrados);
  }

  // te devuelve una copia de la lista que no se puede modificar
  public List<Libro> listarLibros() {
    List<Libro> copia = new ArrayList<Libro>(libros);
    return Collections.unmodifiableList(copia);
  }

  public int getCantidadTitulos() {
    return libros.size();
  }
// Devuelve la posición de un libro según su código (o -1 si no existe)
  private int buscarPosicion(String codigo) {
    for (int i = 0; i < libros.size(); i++) {
      if (libros.get(i).getCodigo().equals(codigo)) {
        return i;
      }
    }
    return -1;
  }
}
