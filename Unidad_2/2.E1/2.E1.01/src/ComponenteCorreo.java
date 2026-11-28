import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;

class ComponenteCorreo {
    public void enviar() {
        ConfigurationManager configuracion = ConfigurationManager.obtenerInstancia();
        String servidor = configuracion.obtener("mail.host", "localhost");
        System.out.println("[Correo] Enviando mensaje por el servidor " + servidor);
    }
}
