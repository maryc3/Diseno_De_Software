class ServicioPedidos {

  private PasarelaPago pasarela;

  public ServicioPedidos(PasarelaPago pasarela) {
    this.pasarela = pasarela;
  }

  public void realizarPedido(String cliente, int monto) {
    boolean pagado = pasarela.pagar(cliente, monto);
    if (pagado) {
      System.out.println("[Pedidos] Pedido de " + cliente + " confirmado");
    } else {
      System.out.println("[Pedidos] Pedido de " + cliente + " cancelado");
    }
  }
}
