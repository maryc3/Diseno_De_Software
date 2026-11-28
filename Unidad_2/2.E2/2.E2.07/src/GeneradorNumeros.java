import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class GeneradorNumeros {

  // Única instancia de la clase
  private static GeneradorNumeros instancia;

  // El contador es privado: las terminales no pueden modificarlo directamente
  private int ultimoNumero;
  private List<NumeroEmitido> historial;

  // Constructor privado: no se puede usar "new" desde otras clases
  private GeneradorNumeros() {
    ultimoNumero = 0;
    historial = new ArrayList<NumeroEmitido>();
  }

  // Devuelve siempre el mismo objeto
  public static GeneradorNumeros obtenerInstancia() {
    if (instancia == null) {
      instancia = new GeneradorNumeros();
    }
    return instancia;
  }

  // Entrega el siguiente número (empezando en 1) y guarda qué terminal lo pidió
  public int generarNumero(String terminal) {
    ultimoNumero++;
    historial.add(new NumeroEmitido(ultimoNumero, terminal));
    return ultimoNumero;
  }

  // Devuelve el último número emitido sin incrementar el contador
  public int getUltimoNumero() {
    return ultimoNumero;
  }

  public int getCantidadEmitidos() {
    return historial.size();
  }

  // Devuelve una copia del historial que no se puede modificar
  public List<NumeroEmitido> obtenerHistorial() {
    List<NumeroEmitido> copia = new ArrayList<NumeroEmitido>(historial);
    return Collections.unmodifiableList(copia);
  }
}
