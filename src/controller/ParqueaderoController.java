package controller;

import model.Movimiento;
import model.Parqueadero;
import model.ParqueaderoException;
import model.Placa;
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
            vista.mostrarMenu(
                modelo.contarEspaciosLibres(),
                Parqueadero.TOTAL_ESPACIOS
            );
            opcion = vista.leerOpcion();

            switch (opcion) {
                case 1 -> registrarEntrada();
                case 2 -> vista.mostrarMensaje("> Registrar salida (pendiente HU7)");
                case 3 -> vista.mostrarMensaje("> Consultar ubicacion (pendiente HU9)");
                case 4 -> vista.mostrarMensaje("> Consultar ocupacion (pendiente HU10)");
                case 5 -> vista.mostrarMensaje("> Consultar movimientos (pendiente HU11)");
                case 0 -> vista.mostrarDespedida();
                default -> vista.mostrarError(
                    "Opcion invalida. Ingrese un numero del 0 al 5."
                );
            }

            if (opcion != 0) {
                vista.esperarEnter();
            }
        }
    }

    private void registrarEntrada() {
        try {
            Placa placa = new Placa(vista.leerPlaca());
            Movimiento movimiento = modelo.registrarEntrada(placa);
            vista.mostrarMensaje(
                "Entrada registrada: " + placa.getValor()
                + " en el espacio " + movimiento.getEspacio().getId()
                + ". Movimiento: " + movimiento.getNumero()
            );
        } catch (IllegalArgumentException | ParqueaderoException error) {
            vista.mostrarError(error.getMessage());
        }
    }
}
