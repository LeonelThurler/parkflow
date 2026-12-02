package view;

import model.Espacio;
import model.Movimiento;
import model.Placa;

import java.util.Scanner;

public class ConsolaView {

    public static final String OPCION_CANCELAR = "0";

    private final Scanner sc = new Scanner(System.in);

    public void mostrarMenu(int libres, int capacidad) {
        System.out.println("""
                ================================================
                           P A R K F L O W
                    Control de ocupacion de parqueadero
                ================================================

                Espacios libres: %d / %d

                1. Registrar entrada
                2. Registrar salida
                3. Consultar ubicacion de una placa
                4. Consultar ocupacion
                5. Consultar movimientos
                0. Salir

                ------------------------------------------------""".formatted(libres, capacidad));
        System.out.print("Seleccione una opcion: ");
    }

    public int leerOpcion() {
        try {
            int opcion = Integer.parseInt(sc.nextLine().trim());
            if (opcion >= 0 && opcion <= 5) {
                return opcion;
            }
        } catch (NumberFormatException e) {
            // entrada vacia o no numerica: se informa como opcion invalida
        }
        return -1;
    }

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    public String leerTextoCancelable(String mensaje) {
        return leerTexto(mensaje + " (0 para volver al menu): ");
    }

    public boolean esCancelacion(String texto) {
        return OPCION_CANCELAR.equals(texto);
    }

    public void mostrarCancelacion() {
        mostrarMensaje("Operacion cancelada. No se modifico ningun dato.");
    }

    public void mostrarMensaje(String msg) {
        System.out.println("\n" + msg + "\n");
    }

    public void mostrarError(String msg) {
        System.out.println("\n[Error] " + msg + "\n");
    }

    public void esperarEnter() {
        System.out.print("Presione ENTER para volver al menu");
        sc.nextLine();
    }

    public void mostrarDespedida() {
        System.out.println("\nSesion finalizada. Los datos se descartaron.");
    }

    public void mostrarEntrada(Movimiento movimiento) {
        String texto = "✓ Entrada registrada:\n"
                + "  Placa:   " + movimiento.getPlaca() + "\n"
                + "  Espacio: " + movimiento.getEspacio().getId() + "\n"
                + "  Hora:    " + movimiento.getHoraEntrada();

        mostrarMensaje(texto);
    }

    public void mostrarSalida(Movimiento movimiento) {
        String texto = "✓ Salida registrada:\n"
                + "  Placa:   " + movimiento.getPlaca() + "\n"
                + "  Espacio: " + movimiento.getEspacio().getId() + " (ahora libre)\n"
                + "  Entrada: " + movimiento.getHoraEntrada() + "\n"
                + "  Salida:  " + movimiento.getHoraSalida();

        mostrarMensaje(texto);
    }

    public void mostrarubicacion(Placa placa, Espacio espacio) {
        if (espacio != null) {
            String texto = "Ubicacion del vehiculo encontrada:\n"
                    + "  Placa:   " + placa + "\n"
                    + "  Espacio: " + espacio.getId();
            mostrarMensaje(texto);
        }else {
        mostrarMensaje("La placa " + placa + " no tiene entrada activa vuelva a intentar por favor.");
    }
    }
}
