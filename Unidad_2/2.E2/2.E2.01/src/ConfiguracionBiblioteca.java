class ConfiguracionBiblioteca {
// unica instancia de la clase
  private static ConfiguracionBiblioteca instancia;
  // atributos privados
  private String nombreBiblioteca;
  private int maximoLibrosPorSocio;
  private int plazoDevolucionDias;
  // constructor privado: no se puede usar "new" desde otras clases
  private ConfiguracionBiblioteca() {
    nombreBiblioteca = "Biblioteca San Martin";
    maximoLibrosPorSocio = 3;
    plazoDevolucionDias = 15;
  }
  // devuelve siempre el mismo objeto
  public static ConfiguracionBiblioteca obtenerInstancia() {
    if (instancia == null) {
      instancia = new ConfiguracionBiblioteca();
    }
    return instancia;
  }
  public String getNombreBiblioteca() {
    return nombreBiblioteca;
  }
  public int getMaximoLibrosPorSocio() {
    return maximoLibrosPorSocio;
  }
  public int getPlazoDevolucionDias() {
    return plazoDevolucionDias;
  }

  // Rechaza nombres vacíos
  public void setNombreBiblioteca(String nombreBiblioteca) {
    if (nombreBiblioteca == null || nombreBiblioteca.trim().equals("")) {
      System.out.println("[Configuración] El nombre no puede estar vacío, se mantiene: " + this.nombreBiblioteca);
    } else {
      this.nombreBiblioteca = nombreBiblioteca;
      System.out.println("[Configuración] Nombre cambiado a: " + nombreBiblioteca);
    }
  }

  // Rechaza valores menores o iguales a cero
  public void setMaximoLibrosPorSocio(int maximoLibrosPorSocio) {
    if (maximoLibrosPorSocio <= 0) {
      System.out.println("[Configuración] El máximo de libros debe ser mayor a cero, se mantiene: " + this.maximoLibrosPorSocio);
    } else {
      this.maximoLibrosPorSocio = maximoLibrosPorSocio;
      System.out.println("[Configuración] Máximo de libros cambiado a: " + maximoLibrosPorSocio);
    }
  }

  // Rechaza valores menores o iguales a cero
  public void setPlazoDevolucionDias(int plazoDevolucionDias) {
    if (plazoDevolucionDias <= 0) {
      System.out.println("[Configuración] El plazo debe ser mayor a cero, se mantiene: " + this.plazoDevolucionDias);
    } else {
      this.plazoDevolucionDias = plazoDevolucionDias;
      System.out.println("[Configuración] Plazo de devolución cambiado a: " + plazoDevolucionDias + " días");
    }
  }
}
