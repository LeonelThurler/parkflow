package controller;

import model.Movimiento;
import model.Parqueadero;
import model.ParqueaderoException;
import model.Placa;
import view.ConsolaView;

public class ParqueaderoController {

    private final Parqueadero modelo;
    private final ConsolaView vista;

    public ParqueaderoController(Parqueadero modelo, ConsolaView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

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

    private void consultaDeUbicacion() {
        String texto = vista.leerTexto("ingrese la placa que desea buscar: ");
        try {
            Placa placa = new Placa(texto);
            Movimiento movimiento = modelo.buscarMovimiento(placa);

            if (movimiento != null) {
                vista.mostrarubicacion(placa, movimiento.getEspacio());
            } else {
                vista.mostrarubicacion(placa, null);
            }
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }


    private void registrarSalida() {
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

    private void registrarEntrada() {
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
     private void consultadeubicacion() {

         String texto = vista.leerTextoCancelable("ingrese la placa que desea buscar");

         if (vista.esCancelacion(texto)) {
             vista.mostrarCancelacion();
             return;
         }



         try {
             Placa placa = new Placa(texto);
             Movimiento movimiento = modelo.buscarMovimiento(placa);

             if (movimiento != null) {
                 vista.mostrarubicacion(placa, movimiento.getEspacio());
             } else {
                 vista.mostrarubicacion(placa, null);
             }
         } catch (IllegalArgumentException e) {
             vista.mostrarError(e.getMessage());
         }
     }
}
