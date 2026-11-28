public class Main {
 public static void main(String[] args) {
System.out.println("=== 1. El main crea la pasarela una sola vez ===");
    PasarelaPagoReal pasarela = PasarelaPagoReal.obtenerInstancia();

System.out.println();
System.out.println("=== 2. Se le entrega la pasarela a los servicios por el constructor ===");
    ServicioPedidos servicioPedidos = new ServicioPedidos(pasarela);
    ServicioSuscripciones servicioSuscripciones = new ServicioSuscripciones(pasarela);
    servicioPedidos.realizarPedido("Anto", 5000);
    servicioSuscripciones.renovar("Maribel", 1200);
    servicioPedidos.realizarPedido("Agostina", 800);

System.out.println();
System.out.println("=== 3. Se sigue usando una única instancia ===");
    PasarelaPagoReal pasarela1 = PasarelaPagoReal.obtenerInstancia();
    PasarelaPagoReal pasarela2 = PasarelaPagoReal.obtenerInstancia();
 if (pasarela1 == pasarela2) {
      System.out.println("pasarela1 y pasarela2 son el mismo objeto");
  } else {
      System.out.println("pasarela1 y pasarela2 son objetos distintos");
 }
System.out.println("Pagos procesados por la pasarela: " + pasarela1.getCantidadPagos());
System.out.println("(los dos servicios usaron la misma pasarela)");

System.out.println();
System.out.println("=== 4. Pago rechazado por monto inválido ===");
    servicioPedidos.realizarPedido("Pedro", -300);

System.out.println();
System.out.println("=== 5. Prueba con una pasarela falsa (sin pagar de verdad) ===");
    PasarelaFalsa pasarelaFalsa = new PasarelaFalsa();
    ServicioPedidos servicioDePrueba = new ServicioPedidos(pasarelaFalsa);
    servicioDePrueba.realizarPedido("Cliente de prueba", 999);
 if (pasarelaFalsa.getUltimoMonto() == 999) {
System.out.println("Prueba CORRECTA: el servicio envió el monto 999 a la pasarela");
 } else {
System.out.println("Prueba con ERROR");
    }
System.out.println("Pagos de la pasarela real (no cambiaron): " + pasarela1.getCantidadPagos());

System.out.println();
System.out.println("=== 6. Constructor privado ===");
System.out.println("No se puede hacer new PasarelaPagoReal() desde otra clase");
  }
}
