import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class ModuloPagos {
    public void realizarPago(int monto) {
        Logger logger = Logger.obtenerInstancia();
        if (monto > 10000) {
            logger.warning("Pago de monto muy alto: $" + monto);
        } else if (monto > 0) {
            logger.info("Pago realizado por $" + monto);
        } else {
            logger.error("Monto inválido: " + monto);
        }
    }
}
