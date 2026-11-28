import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;

class ComponenteBaseDatos {
    public void conectar() {
        ConfigurationManager configuracion = ConfigurationManager.obtenerInstancia();
        String url = configuracion.obtener("db.url");
        String usuario = configuracion.obtener("db.user");
        System.out.println("[BaseDatos] Conectando a " + url + " con el usuario " + usuario);
    }
}
