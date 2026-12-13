package view;
import model.Espacio;
import model.Movimiento;
import java.util.Scanner;
import java.util.ArrayList;
import model.Placa;

/**
 * Vista de consola de ParkFlow. Se encarga de mostrar el menú y los mensajes
 * al usuario, así como de leer los datos que ingresa por teclado.
 */
public class ConsolaView {

    /**
     * Texto que ingresa el usuario para cancelar una operación y volver al menú principal.
     */
    public static final String OPCION_CANCELAR = "0";

    private final Scanner sc = new Scanner(System.in);

    /**
     * Muestra en pantalla el menú principal de la aplicación con la cantidad
     * de espacios libres y la capacidad total del parqueadero.
     *
     * @param libres    cantidad de espacios disponibles en este momento.
     * @param capacidad capacidad total de espacios del parqueadero.
     */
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

    /**
     * Lee por consola la opción seleccionada por el usuario en el menú principal.
     *
     * @return el número de opción ingresado si está entre 0 y 5; {@code -1} si la
     *         entrada está vacía, no es numérica o está fuera de ese rango.
     */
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

    /**
     * Muestra un mensaje por consola y lee la línea de texto que ingrese el usuario,
     * eliminando los espacios en blanco de los extremos.
     *
     * @param mensaje texto que se muestra como indicación antes de leer.
     * @return el texto ingresado por el usuario, sin espacios al inicio ni al final.
     */
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    /**
     * Lee un texto agregando al mensaje la indicación de que {@code 0} permite
     * cancelar la operación y volver al menú principal.
     *
     * @param mensaje indicación principal que se muestra al usuario.
     * @return el texto ingresado por el usuario, sin espacios al inicio ni al final.
     */
    public String leerTextoCancelable(String mensaje) {
        return leerTexto(mensaje + " (0 para volver al menu): ");
    }

    /**
     * Indica si el texto ingresado corresponde a la opción de cancelar ({@code 0}),
     * con la que el usuario vuelve al menú principal.
     *
     * @param texto texto ingresado por el usuario.
     * @return {@code true} si el texto es igual a {@link #OPCION_CANCELAR}; {@code false} en caso contrario.
     */
    public boolean esCancelacion(String texto) {
        return OPCION_CANCELAR.equals(texto);
    }

    /**
     * Muestra el mensaje de confirmación de que la operación fue cancelada
     * y que no se modificó ningún dato.
     */
    public void mostrarCancelacion() {
        mostrarMensaje("Operacion cancelada. No se modifico ningun dato.");
    }

    /**
     * Muestra un mensaje informativo por consola, rodeado de líneas en blanco
     * para separarlo visualmente de la salida anterior.
     *
     * @param msg mensaje que se desea mostrar.
     */
    public void mostrarMensaje(String msg) {
        System.out.println("\n" + msg + "\n");
    }

    /**
     * Muestra por consola un mensaje de error, identificado con el prefijo
     * {@code [Error]} y separado por líneas en blanco.
     *
     * @param msg descripción del error que se desea mostrar.
     */
    public void mostrarError(String msg) {
        System.out.println("\n[Error] " + msg + "\n");
    }

    /**
     * Pausa la ejecución hasta que el usuario presione ENTER, para que pueda
     * leer el resultado de una operación antes de volver al menú principal.
     */
    public void esperarEnter() {
        System.out.print("Presione ENTER para volver al menu");
        sc.nextLine();
    }

    /**
     * Muestra el mensaje de despedida al finalizar la sesión, indicando que
     * los datos registrados fueron descartados.
     */
    public void mostrarDespedida() {
        System.out.println("\nSesion finalizada. Los datos se descartaron.");
    }

    /**
     * Formatea y muestra en pantalla el resumen de la entrada de un vehículo.
     *
     * @param movimiento el {@link Movimiento} con los datos de placa, espacio y hora de entrada registrados.
     */
    public void mostrarEntrada(Movimiento movimiento) {
        String texto = "✓ Entrada registrada:\n"
                + "  Placa:   " + movimiento.getPlaca() + "\n"
                + "  Espacio: " + movimiento.getEspacio().getId() + "\n"
                + "  Hora:    " + movimiento.getHoraEntrada();

        mostrarMensaje(texto);
    }

    /**
     * Formatea y muestra en pantalla el resumen de la salida de un vehículo.
     *
     * @param movimiento el {@link Movimiento} con los datos de placa, espacio y horarios registrados.
     */
    public void mostrarSalida(Movimiento movimiento) {
        String texto = "✓ Salida registrada:\n"
                + "  Placa:   " + movimiento.getPlaca() + "\n"
                + "  Espacio: " + movimiento.getEspacio().getId() + " (ahora libre)\n"
                + "  Entrada: " + movimiento.getHoraEntrada() + "\n"
                + "  Salida:  " + movimiento.getHoraSalida();

        mostrarMensaje(texto);
    }

    /**
     * Muestra el estado de cada espacio del parqueadero (libre u ocupado, con su placa)
     * y los totales de espacios libres y ocupados.
     *
     * @param espacios arreglo con todos los espacios del parqueadero.
     * @param libres   cantidad de espacios libres en este momento.
     */
    public void mostrarOcupacion(Espacio[] espacios, int libres) {
        System.out.println("\nOcupacion del parqueadero:");

        for (Espacio espacio : espacios) {
            if (espacio.estaLibre()) {
                System.out.println(espacio.getId() + ": Libre");
            } else {
                System.out.println(espacio.getId() + ": Ocupado - Placa: "
                        + espacio.getPlacaOcupante());
            }
        }

        int ocupados = espacios.length - libres;

        System.out.println("\nEspacios libres: " + libres);
        System.out.println("Espacios ocupados: " + ocupados);
    }

    /**
     * Muestra los movimientos de la sesión con su estado, placa, espacio y horas.
     * Si no hay movimientos, informa que no hay registros.
     *
     * @param movimientos lista de movimientos de la sesión.
     */
    public void mostrarMovimientos(ArrayList<Movimiento> movimientos) {
        if (movimientos.isEmpty()) {
            mostrarMensaje("No hay movimientos registrados en esta sesion.");
            return;
        }

        System.out.println("\nMovimientos de la sesion:");

        for (Movimiento movimiento : movimientos) {
            System.out.println("\nEstado: " + movimiento.getEstado());
            System.out.println("Placa: " + movimiento.getPlaca());
            System.out.println("Espacio: " + movimiento.getEspacio().getId());
            System.out.println("Entrada: " + movimiento.getHoraEntrada());

            if (!movimiento.estaActivo()) {
                System.out.println("Salida: " + movimiento.getHoraSalida());
            }
        }
    }

    /**
     * Muestra en pantalla el espacio asignado a una placa si se encontró una entrada activa,
     * o un mensaje indicando que no cuenta con un registro activo.
     *
     * @param placa   la placa del vehículo consultado.
     * @param espacio el {@link Espacio} ocupado actualmente, o {@code null} si no tiene entrada activa.
     */
    public void mostrarUbicacion(Placa placa, Espacio espacio) {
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
