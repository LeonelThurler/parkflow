package controller;

import model.Movimiento;
import model.Parqueadero;
import model.ParqueaderoException;
import model.Placa;
import view.ConsolaView;

/**
 * Controlador de ParkFlow. Conecta la vista con el modelo: muestra el menú,
 * interpreta la opción elegida y ejecuta la operación correspondiente.
 */
public class ParqueaderoController {

    private final Parqueadero modelo;
    private final ConsolaView vista;

    /**
     * Crea un controlador que usa el modelo y la vista indicados.
     *
     * @param modelo el {@link Parqueadero} que contiene los datos y las reglas del negocio.
     * @param vista  la {@link ConsolaView} con la que se interactúa con el usuario.
     */
    public ParqueaderoController(Parqueadero modelo, ConsolaView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    /**
     * Inicia el ciclo principal de la aplicación. Muestra el menú, lee la opción
     * del usuario y ejecuta la operación correspondiente hasta que se ingrese
     * {@code 0}, momento en el que se cierra la sesión.
     */
    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            vista.mostrarMenu(modelo.contarEspaciosLibres(), Parqueadero.TOTAL_ESPACIOS);
            opcion = vista.leerOpcion();

            switch (opcion) {
                case 1 -> registrarEntrada();
                case 2 -> registrarSalida();
                case 3 -> consultaDeUbicacion();
                case 4 -> vista.mostrarOcupacion(
                        modelo.getEspacios(),
                        modelo.contarEspaciosLibres()
                );
                case 5 -> vista.mostrarMovimientos(modelo.getMovimientos());
                case 0 -> vista.mostrarDespedida();
                default -> vista.mostrarError("Opcion invalida. Ingrese un numero del 0 al 5.");
            }

            if (opcion != 0) {
                vista.esperarEnter();
            }
        }
    }

    /**
     * Solicita al usuario una placa vehicular y consulta su ubicación actual en el modelo.
     * Repite la consulta hasta que el usuario ingrese 0 para volver al menú.
     * Muestra mensajes de error si la placa no es válida o no tiene entrada activa.
     */
    private void consultaDeUbicacion() {
        while (true) {
            String texto = vista.leerTextoCancelable("Ingrese la placa que desea buscar");

            if (vista.esCancelacion(texto)) {
                vista.mostrarCancelacion();
                return;
            }

            try {
                Placa placa = new Placa(texto);
                Movimiento movimiento = modelo.buscarMovimiento(placa);

                if (movimiento != null) {
                    vista.mostrarUbicacion(placa, movimiento.getEspacio());
                } else {
                    vista.mostrarUbicacion(placa, null);
                }
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
            }
        }
    }
    
    /**
     * Solicita la placa de un vehículo y registra su salida en el parqueadero.
     * Repite la operación hasta que el usuario ingrese 0 para volver al menú.
     * Muestra el detalle de la salida o el error correspondiente.
     */
    private void registrarSalida() {
        while (true) {
            String texto = vista.leerTextoCancelable("Ingrese la placa a retirar");

            if (vista.esCancelacion(texto)) {
                vista.mostrarCancelacion();
                return;
            }

            try {
                Placa placa = new Placa(texto);
                Movimiento movimiento = modelo.registrarSalida(placa);
                vista.mostrarSalida(movimiento);
            } catch (IllegalArgumentException | ParqueaderoException e) {
                vista.mostrarError(e.getMessage());
            }
        }
    }

    /**
     * Solicita la placa de un vehículo y registra su entrada en el parqueadero.
     * Repite la operación hasta que el usuario ingrese 0 para volver al menú.
     * Muestra el detalle de la entrada o el error correspondiente.
     */
    private void registrarEntrada() {
        while (true) {
            String texto = vista.leerTextoCancelable("Ingrese la placa (ej. ABC-123)");

            if (vista.esCancelacion(texto)) {
                vista.mostrarCancelacion();
                return;
            }

            try {
                Placa placa = new Placa(texto);
                Movimiento movimiento = modelo.registrarEntrada(placa);

                vista.mostrarEntrada(movimiento);
            } catch (IllegalArgumentException | ParqueaderoException e) {
                vista.mostrarError(e.getMessage());
            }
        }
    }
}
