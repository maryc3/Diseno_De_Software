public class Main {

  public static void main(String[] args) {

    GestorTemas gestor = GestorTemas.obtenerInstancia();
    VistaPrincipal vistaPrincipal = new VistaPrincipal();
    VistaPerfil vistaPerfil = new VistaPerfil();
    VistaConfiguracion vistaConfiguracion = new VistaConfiguracion();

    System.out.println("---- 1. Tema inicial de la aplicación ----");
    System.out.println("Tema actual: " + gestor.getTemaActual());
    vistaPrincipal.mostrar();
    vistaPerfil.mostrar();
    vistaConfiguracion.mostrar();

    System.out.println();
    System.out.println("---- 2. El usuario cambia a tema oscuro desde Configuración ----");
    vistaConfiguracion.elegirTema("Oscuro");
    vistaPrincipal.mostrar();
    vistaPerfil.mostrar();
    vistaConfiguracion.mostrar();

    System.out.println();
    System.out.println("---- 3. Alternar entre claro y oscuro ---");
    gestor.alternarTema();
    vistaPrincipal.mostrar();
    vistaPerfil.mostrar();

    System.out.println();
    System.out.println("---- 4. Intentar poner un tema que no existe ----");
    vistaConfiguracion.elegirTema("Azul");
    System.out.println("El tema sigue siendo: " + gestor.getTemaActual());

    System.out.println();
    System.out.println("---- 5. Verificar que es una única instancia ----");
    GestorTemas gestor1 = GestorTemas.obtenerInstancia();
    GestorTemas gestor2 = GestorTemas.obtenerInstancia();
    if (gestor1 == gestor2) {
      System.out.println("gestor1 y gestor2 son el mismo objeto");
    } else {
      System.out.println("gestor1 y gestor2 son objetos distintos");
    }
    System.out.println("Cantidad de cambios de tema: " + gestor1.getCantidadCambios());
  }
}
