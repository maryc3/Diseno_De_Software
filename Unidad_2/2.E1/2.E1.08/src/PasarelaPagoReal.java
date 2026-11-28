class PasarelaPagoReal implements PasarelaPago {

  // unica instancia de la clase
  private static PasarelaPagoReal instancia;
private int cantidadPagos;
  // constructor privado: no se puede usar "new" desde otras clases
  private PasarelaPagoReal() {
    cantidadPagos = 0;
    System.out.println("[Pasarela] Se creó la pasarela de pago real");
  }
  // devuelve siempre el mismo objeto
  public static synchronized PasarelaPagoReal obtenerInstancia() {
    if (instancia == null) {
      instancia = new PasarelaPagoReal();
    }
    return instancia;
  }
  // simula un pago. Rechaza los montos que no sean mayores a cero.
  public synchronized boolean pagar(String cliente, int monto) {
    if (monto <= 0) {
      System.out.println("[Pasarela] Pago rechazado de " + cliente + ": monto inválido (" + monto + ")");
      return false;
    }
    cantidadPagos++;
    System.out.println("[Pasarela] Pago #" + cantidadPagos + " aprobado: " + cliente + " pagó $" + monto);
    return true;
  }

  public synchronized int getCantidadPagos() {
    return cantidadPagos;
  }
}
