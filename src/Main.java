
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Aplicacion app = new Aplicacion("temperaturas_colombia.csv");
        app.iniciar();
    }
}
