import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class ModuloUsuarios {
    public void iniciarSesion(String usuario) {
        Logger logger = Logger.obtenerInstancia();
        logger.info("El usuario " + usuario + " inició sesión");
    }
}
