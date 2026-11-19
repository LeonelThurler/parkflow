package controller;

import model.Parqueadero;
import view.ConsolaView;

public class ParqueaderoController {

    private Parqueadero modelo;
    private ConsolaView vista;

    public ParqueaderoController(Parqueadero modelo, ConsolaView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            vista.mostrarMenu(modelo.getEspaciosLibres(), modelo.getCapacidad());
            opcion = Integer.parseInt(vista.leerEntrada());

            switch (opcion) {
                case 1 -> vista.mostrarMensaje("> Registrar entrada (pendiente HU3)");
                case 2 -> vista.mostrarMensaje("> Registrar salida (pendiente HU7)");
                case 3 -> vista.mostrarMensaje("> Consultar ubicacion (pendiente HU9)");
                case 4 -> vista.mostrarMensaje("> Consultar ocupacion (pendiente HU10)");
                case 5 -> vista.mostrarMensaje("> Consultar movimientos (pendiente HU11)");
                case 0 -> vista.mostrarDespedida();
                default -> vista.mostrarError("Opcion invalida. Ingrese un numero del 0 al 5.");
            }
            if (opcion != 0) {
                vista.esperarEnter();
            }
        }
    }
}