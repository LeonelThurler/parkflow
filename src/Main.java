import controller.ParqueaderoController;
import model.Parqueadero;
import view.ConsolaView;

/**
 * Punto de entrada de ParkFlow. Crea el modelo, la vista y el controlador, e inicia la aplicación.
 */
public class Main {

    /**
     * Inicia la aplicación de consola.
     *
     * @param args argumentos de línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Parqueadero modelo = new Parqueadero();
        ConsolaView vista = new ConsolaView();
        ParqueaderoController controlador = new ParqueaderoController(modelo, vista);
        controlador.iniciar();
    }
}
