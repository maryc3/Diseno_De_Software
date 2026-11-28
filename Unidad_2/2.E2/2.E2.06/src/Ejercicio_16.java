import java.time.LocalTime;

public class Ejercicio_16 {
public static void main(String[] args) {
System.out.println("1_Se crean los módulos, pero todavía nadie pidió la configuración");
    Recepcion recepcion = new Recepcion();
    Consultorios consultorios = new Consultorios();
System.out.println("Instancias creadas hasta ahora: " + ConfiguracionHospital.getInstanciasCreadas());

System.out.println();
System.out.println("2_Primera consulta: recién ahora se crea la configuración");
    recepcion.mostrarParametros();
System.out.println("Instancias creadas: " + ConfiguracionHospital.getInstanciasCreadas());

System.out.println();
System.out.println("3_ Consultas posteriores: no se crean instancias nuevas");
    consultorios.mostrarParametros();
    recepcion.mostrarParametros();
    ConfiguracionHospital.obtenerInstancia();
System.out.println("Instancias creadas: " + ConfiguracionHospital.getInstanciasCreadas());
    if (recepcion.getConfiguracion() == consultorios.getConfiguracion()) {
System.out.println("Recepción y Consultorios usan el mismo objeto");
    } else {
System.out.println("Recepción y Consultorios usan objetos distintos");
    }

System.out.println();
System.out.println("4_ Se modifican los parámetros");
    ConfiguracionHospital configuracion = ConfiguracionHospital.obtenerInstancia();
    configuracion.setNombreHospital("Hospital Municipal San Martín");
    configuracion.setHorario(LocalTime.of(7, 0), LocalTime.of(20, 0));
    configuracion.setDuracionTurnoMinutos(20);
System.out.println("Los dos modulos muestran los valores nuevos:");
    recepcion.mostrarParametros();
    consultorios.mostrarParametros();
    recepcion.calcularTurnosPorDia();

System.out.println();
System.out.println("5_ Valores inválidos (se rechazan)");
    configuracion.setDuracionTurnoMinutos(0);
    configuracion.setDuracionTurnoMinutos(-10);
    configuracion.setHorario(LocalTime.of(18, 0), LocalTime.of(9, 0));
    configuracion.setHorario(LocalTime.of(8, 0), LocalTime.of(8, 0));
    configuracion.setNombreHospital("   ");
System.out.println("La configuración no cambió:");
    consultorios.mostrarParametros();

System.out.println();
System.out.println(" 6_ Constructor privado");
System.out.println("No se puede hacer new ConfiguracionHospital() desde otra clase");
System.out.println("Instancias creadas en total: " + ConfiguracionHospital.getInstanciasCreadas());
  }
}
