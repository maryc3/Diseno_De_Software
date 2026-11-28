import java.time.LocalTime;

class Consultorios {
public ConfiguracionHospital getConfiguracion() {
    return ConfiguracionHospital.obtenerInstancia();
  }
public void mostrarParametros() {
    ConfiguracionHospital configuracion = ConfiguracionHospital.obtenerInstancia();
System.out.println("[Consultorios] " + configuracion.getNombreHospital()
        + " | horario " + configuracion.getHoraApertura() + " a " + configuracion.getHoraCierre()
        + " | turnos de " + configuracion.getDuracionTurnoMinutos() + " minutos");
  }
}
