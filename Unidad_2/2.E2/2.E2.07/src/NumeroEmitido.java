import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class NumeroEmitido {

  private final int numero;
  private final String terminal;

  public NumeroEmitido(int numero, String terminal) {
    this.numero = numero;
    this.terminal = terminal;
  }

  public int getNumero() {
    return numero;
  }

  public String getTerminal() {
    return terminal;
  }
}
