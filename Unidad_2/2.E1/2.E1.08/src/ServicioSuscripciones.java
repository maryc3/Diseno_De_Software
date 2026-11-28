class ServicioSuscripciones {

  private PasarelaPago pasarela;

  public ServicioSuscripciones(PasarelaPago pasarela) {
    this.pasarela = pasarela;
  }

  public void renovar(String cliente, int monto) {
    boolean pagado = pasarela.pagar(cliente, monto);
    if (pagado) {
      System.out.println("[Suscripciones] Suscripción de " + cliente + " renovada");
    } else {
      System.out.println("[Suscripciones] No se pudo renovar la suscripción de " + cliente);
    }
  }
}
