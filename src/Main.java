import controller.ParqueaderoController;
import model.Parqueadero;
import view.ConsolaView;

public class Main {
    public static void main(String[] args) {
        Parqueadero modelo = new Parqueadero(10);
        ConsolaView vista = new ConsolaView();
        ParqueaderoController controlador = new ParqueaderoController(modelo, vista);
        controlador.iniciar();
    }
}