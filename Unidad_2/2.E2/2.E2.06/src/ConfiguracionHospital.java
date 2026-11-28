import java.time.LocalTime;

class ConfiguracionHospital {
// unica instancia de la clase. Empieza en null: todavía no se creó.
  private static ConfiguracionHospital instancia;
// cuenta cuántas veces se construyó la clase (para poder comprobar que es una sola)
private static int instanciasCreadas = 0;
  private String nombreHospital;
  private LocalTime horaApertura;
  private LocalTime horaCierre;
  private int duracionTurnoMinutos;
// constructor privado: no se puede usar "new" desde otras clases
  private ConfiguracionHospital() {
    nombreHospital = "Hospital General";
    horaApertura = LocalTime.of(8, 0);
    horaCierre = LocalTime.of(18, 0);
    duracionTurnoMinutos = 30;
    instanciasCreadas++;
System.out.println("[Configuración] Se creó la configuración del hospital");
  }
// crea la configuración solo la primera vez que se pide.
// despues devuelve la que ya existe.
public static ConfiguracionHospital obtenerInstancia() {
    if (instancia == null) {
      instancia = new ConfiguracionHospital();
    }
    return instancia;
  }
public static int getInstanciasCreadas() {
    return instanciasCreadas;
  }
public String getNombreHospital() {
    return nombreHospital;
  }
 public LocalTime getHoraApertura() {
    return horaApertura;
  }
  public LocalTime getHoraCierre() {
    return horaCierre;
  }
  public int getDuracionTurnoMinutos() {
    return duracionTurnoMinutos;
  }
 // rechaza los nombres vacíos
public void setNombreHospital(String nombreHospital) {
    if (nombreHospital == null || nombreHospital.trim().equals("")) {
System.out.println("[Configuración] El nombre no puede estar vacío, se mantiene: " + this.nombreHospital);
    } else {
      this.nombreHospital = nombreHospital;
System.out.println("[Configuración] Nombre cambiado a: " + nombreHospital);
    }
  }
// el horario de cierre tiene que ser posterior al de apertura
  public void setHorario(LocalTime apertura, LocalTime cierre) {
    if (apertura == null || cierre == null) {
      System.out.println("[Configuración] Falta la hora de apertura o de cierre");
    } else if (!cierre.isAfter(apertura)) {
      System.out.println("[Configuración] El cierre (" + cierre + ") debe ser posterior a la apertura ("
          + apertura + "), se mantiene " + horaApertura + " a " + horaCierre);
    } else {
      horaApertura = apertura;
      horaCierre = cierre;
System.out.println("[Configuración] Horario cambiado a: " + apertura + " a " + cierre);
    }
  }
// la duración tiene que ser mayor a cero
public void setDuracionTurnoMinutos(int duracionTurnoMinutos) {
    if (duracionTurnoMinutos <= 0) {
System.out.println("[Configuración] La duración del turno debe ser positiva, se mantiene: "
          + this.duracionTurnoMinutos + " minutos");
    } else {
      this.duracionTurnoMinutos = duracionTurnoMinutos;
System.out.println("[Configuración] Duración del turno cambiada a: " + duracionTurnoMinutos + " minutos");
    }
  }
}
