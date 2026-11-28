class GestorTemas {

  // Única instancia de la clase
  private static GestorTemas instancia;

  // Los atributos son privados: solo se cambian con los métodos de esta clase
  private String temaActual;
  private String colorFondo;
  private String colorTexto;
  private int cantidadCambios;

  // Constructor privado: no se puede usar "new" desde otras clases
  private GestorTemas() {
    cantidadCambios = 0;
    aplicarColores("Claro");
  }

  // Devuelve siempre el mismo objeto
  public static synchronized GestorTemas obtenerInstancia() {
    if (instancia == null) {
      instancia = new GestorTemas();
    }
    return instancia;
  }

  // Cambia el tema. Solo acepta "Claro" u "Oscuro".
  public synchronized void cambiarTema(String tema) {
    if (tema.equals("Claro") || tema.equals("Oscuro")) {
      aplicarColores(tema);
      cantidadCambios++;
      System.out.println("[Temas] Tema cambiado a " + temaActual);
    } else {
      System.out.println("[Temas] El tema " + tema + " no existe, solo hay Claro y Oscuro");
    }
  }

  // Pasa de claro a oscuro, o de oscuro a claro
  public synchronized void alternarTema() {
    if (temaActual.equals("Claro")) {
      cambiarTema("Oscuro");
    } else {
      cambiarTema("Claro");
    }
  }

  public synchronized String getTemaActual() {
    return temaActual;
  }

  public synchronized String getColorFondo() {
    return colorFondo;
  }

  public synchronized String getColorTexto() {
    return colorTexto;
  }

  public synchronized int getCantidadCambios() {
    return cantidadCambios;
  }

  // Método privado: es la única forma de modificar los colores
  private void aplicarColores(String tema) {
    temaActual = tema;
    if (tema.equals("Claro")) {
      colorFondo = "#FFFFFF";
      colorTexto = "#000000";
    } else {
      colorFondo = "#121212";
      colorTexto = "#FFFFFF";
    }
  }
}
