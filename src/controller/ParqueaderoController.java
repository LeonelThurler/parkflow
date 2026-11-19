package controller;

import model.Parqueadero;
import view.ConsolaView;

public class ParqueaderoController {

    private final Parqueadero modelo;
    private final ConsolaView vista;

    public ParqueaderoController(Parqueadero modelo, ConsolaView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            vista.mostrarMenu(modelo.getEspaciosLibres(), modelo.getCapacidad());
            int opcion = vista.leerOpcion();

            switch (opcion) {
                case 1: vista.mostrarMensaje("Registrar entrada (pendiente HU3)");  vista.esperarEnter(); break;
                case 2: vista.mostrarMensaje("Registrar salida (pendiente HU7)");   vista.esperarEnter(); break;
                case 3: vista.mostrarMensaje("Consultar ubicación (pendiente HU9)"); vista.esperarEnter(); break;
                case 4: vista.mostrarMensaje("Consultar ocupación (pendiente HU10)");vista.esperarEnter(); break;
                case 5: vista.mostrarMensaje("Consultar movimientos (pendiente HU11)");vista.esperarEnter(); break;
                case 0: salir = true; break;
                default:
                    vista.mostrarError("Opción inválida. Ingrese un número del 0 al 5.");
                    vista.esperarEnter();
            }
        }
        vista.mostrarDespedida();
    }
}