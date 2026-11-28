import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio_13 {
public static void main(String[] args) {
   PantallaPersonal pantallaPersonal = new PantallaPersonal();
   PantallaConsulta pantallaConsulta = new PantallaConsulta();
System.out.println("   1. Catálogo inicial ");
    pantallaConsulta.mostrarCatalogo();
System.out.println();
System.out.println(" 2. El personal agrega libros (la consulta los ve sin recargar) ");
    pantallaPersonal.agregarLibro("L001", "Rayuela", "Julio Cortázar", 3);
    pantallaPersonal.agregarLibro("L002", "Don Quijote de la Mancha", "Miguel de Cervantes", 2);
    pantallaPersonal.agregarLibro("L003", "Orgullo y prejuicio", "Jane Austen", 4);
    pantallaConsulta.mostrarCatalogo();

    System.out.println();
    System.out.println(" 3. Buscar libros por título o autor ");
    pantallaConsulta.buscar("orgullo");
    pantallaConsulta.buscar("Austen");
    pantallaConsulta.buscar("quijote");

System.out.println();
System.out.println(" 4. El personal actualiza los ejemplares");
    pantallaPersonal.actualizarEjemplares("L002", 5);
System.out.println("La consulta ve la cantidad nueva:");
    pantallaConsulta.buscar("clasicos");

System.out.println();
System.out.println(" 5. Datos inválidos (q se rechazan) ");
    pantallaPersonal.agregarLibro("L001", "Otro libro", "Otro autor", 1);
    pantallaPersonal.agregarLibro("L004", "   ", "Alguien", 1);
    pantallaPersonal.agregarLibro("L005", "Bestiario", "Julio Cortázar", -2);
    pantallaPersonal.actualizarEjemplares("L003", -1);
    pantallaPersonal.actualizarEjemplares("L999", 4);
System.out.println("Libros en el catálogo (no cambió): " + CatalogoLibros.obtenerInstancia().getCantidadTitulos());

System.out.println();
System.out.println(" 6. La colección encapsulada ");
    List<Libro> libros = CatalogoLibros.obtenerInstancia().listarLibros();
    try {
      libros.remove(0);
System.out.println("ERROR: se pudo borrar un libro");
    } catch (UnsupportedOperationException e) {
System.out.println("No se puede borrar un libro desde la consulta");
    }
    try {
      libros.add(new Libro("L777", "Libro falso", "Intruso", 1));
System.out.println("ERROR: se pudo agregar un libro");
    } catch (UnsupportedOperationException e) {
System.out.println("No se puede agregar un libro sin pasar por el catálogo");
    }

System.out.println();
System.out.println("=== 7. Verificar que es una única instancia ===");
    CatalogoLibros catalogoPersonal = pantallaPersonal.getCatalogo();
    CatalogoLibros catalogoConsulta = pantallaConsulta.getCatalogo();
    if (catalogoPersonal == catalogoConsulta) {
System.out.println("Las dos pantallas usan el mismo catálogo");
    } else {
System.out.println("Las pantallas usan catálogos distintos");
    }
  }
}
