class PasarelaFalsa implements PasarelaPago {

  private int ultimoMonto;

  public boolean pagar(String cliente, int monto) {
    ultimoMonto = monto;
    System.out.println("[PasarelaFalsa] Pago simulado de " + cliente + " por $" + monto);
    return true;
  }

  public int getUltimoMonto() {
    return ultimoMonto;
  }
}
