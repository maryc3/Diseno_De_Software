import java.lang.reflect.Constructor;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Ejercicio_10 {
public static void main(String[] args) throws InterruptedException {
  AuditorSeguridad auditor = AuditorSeguridad.obtenerInstancia();

System.out.println("=== 1. Los módulos registran acciones críticas ===");
    ModuloTransferencias moduloTransferencias = new ModuloTransferencias();
    ModuloPrivilegios moduloPrivilegios = new ModuloPrivilegios();
    moduloTransferencias.transferir("SES-001", "ana", 50000);
    moduloPrivilegios.cambiarPrivilegio("SES-002", "luis", "ADMINISTRADOR");
    moduloTransferencias.transferir("SES-001", "ana", 1200);

System.out.println();
System.out.println("=== 2. Cantidad de registros y traza completa ===");
 System.out.println("Cantidad de registros: " + auditor.getCantidadRegistros());
 List<RegistroAuditoria> traza = auditor.obtenerTraza();
    for (int i = 0; i < traza.size(); i++) {
System.out.println(traza.get(i).descripcion());
    }

System.out.println();
System.out.println("=== 3. La traza no se puede modificar ===");
  try {
traza.remove(0);
System.out.println("ERROR: se pudo borrar un registro");
} catch (UnsupportedOperationException e) {
System.out.println("No se puede borrar un registro de la traza");
    }
    try {
traza.add(new RegistroAuditoria(99, "SES-999", "intruso", "ACCION FALSA", LocalDateTime.now()));
System.out.println("ERROR: se pudo agregar un registro");
 } catch (UnsupportedOperationException e) {
System.out.println("No se puede agregar un registro desde afuera");
}
System.out.println("Cantidad de registros: " + auditor.getCantidadRegistros());

System.out.println();
System.out.println("=== 4. Cuatro operadores registran eventos al mismo tiempo ===");
    OperadorHilo operador1 = new OperadorHilo("SES-101", "marta", 250);
    OperadorHilo operador2 = new OperadorHilo("SES-102", "pedro", 250);
    OperadorHilo operador3 = new OperadorHilo("SES-103", "sofia", 250);
    OperadorHilo operador4 = new OperadorHilo("SES-104", "tomas", 250);
    operador1.start();
    operador2.start();
    operador3.start();
    operador4.start();
    operador1.join();
    operador2.join();
    operador3.join();
    operador4.join();
System.out.println("Registros esperados: 1003");
System.out.println("Registros guardados: " + auditor.getCantidadRegistros());
 if (auditor.verificarIntegridad()) {
System.out.println("Resultado: CORRECTO (numeración continua y orden cronológico)");
 } else {
System.out.println("Resultado: ERROR (la traza tiene problemas)");
}

System.out.println();
System.out.println("=== 5. Protección contra la duplicación ===");
    AuditorSeguridad auditor1 = AuditorSeguridad.obtenerInstancia();
    AuditorSeguridad auditor2 = AuditorSeguridad.obtenerInstancia();
 if (auditor1 == auditor2) {
System.out.println("auditor1 y auditor2 son el mismo objeto");
 } else {
System.out.println("auditor1 y auditor2 son objetos distintos");
 }
    intentarCrearConReflexion();
System.out.println("Cantidad de registros: " + auditor1.getCantidadRegistros());
  }

  // intenta saltarse el constructor privado usando reflexión
  private static void intentarCrearConReflexion() {
    try {
      Constructor<AuditorSeguridad> constructor = AuditorSeguridad.class.getDeclaredConstructor();
      constructor.setAccessible(true);
      constructor.newInstance();
      System.out.println("ERROR: se pudo crear un segundo auditor");
    } catch (Exception e) {
      Throwable causa = e.getCause();
      if (causa != null) {
        System.out.println("Intento por reflexión bloqueado: " + causa.getMessage());
      } else {
        System.out.println("Intento por reflexión bloqueado");
      }
    }
  }
}
