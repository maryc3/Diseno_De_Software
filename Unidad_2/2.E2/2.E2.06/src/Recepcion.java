import java.time.LocalTime;

class Recepcion {

  public ConfiguracionHospital getConfiguracion() {
    return ConfiguracionHospital.obtenerInstancia();
  }
  public void mostrarParametros() {
    ConfiguracionHospital configuracion = ConfiguracionHospital.obtenerInstancia();
System.out.println("[Recepción] " + configuracion.getNombreHospital()
        + " | horario " + configuracion.getHoraApertura() + " a " + configuracion.getHoraCierre()
        + " | turnos de " + configuracion.getDuracionTurnoMinutos() + " minutos");
  }
// Calcula cuántos turnos entran en un día con la configuración actual
  public void calcularTurnosPorDia() {
    ConfiguracionHospital configuracion = ConfiguracionHospital.obtenerInstancia();
    int minutosAbierto = (configuracion.getHoraCierre().getHour() * 60 + configuracion.getHoraCierre().getMinute())
        - (configuracion.getHoraApertura().getHour() * 60 + configuracion.getHoraApertura().getMinute());
    int turnos = minutosAbierto / configuracion.getDuracionTurnoMinutos();
System.out.println("[Recepción] Con esta configuración entran " + turnos + " turnos por día");
  }
}
