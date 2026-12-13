package model;

import java.util.ArrayList;
import java.util.Locale;

/**
 * Modelo principal de ParkFlow. Administra los espacios del parqueadero (P01 a P10)
 * y los movimientos de la sesión, y aplica las reglas de entrada y salida.
 * Los datos se mantienen solo en memoria y se descartan al cerrar la aplicación.
 */
public class Parqueadero {

    /**
     * Cantidad total de espacios del parqueadero.
     */
    public static final int TOTAL_ESPACIOS = 10;

    private Espacio[] espacios;
    private ArrayList<Movimiento> movimientos;
    private int contadorMovimientos;

    /**
     * Crea un parqueadero con todos sus espacios libres (P01 a P10) y sin movimientos registrados.
     */
    public Parqueadero() {
        espacios = new Espacio[TOTAL_ESPACIOS];
        movimientos = new ArrayList<>();
        contadorMovimientos = 0;

        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            String id;
            if (i + 1 < 10) {
                id = "P0" + (i + 1);
            } else {
                id = "P" + (i + 1);
            }
            espacios[i] = new Espacio(id);
        }
    }

    /**
     * Devuelve todos los espacios del parqueadero.
     *
     * @return el arreglo con los espacios, ordenados de P01 a P10.
     */
    public Espacio[] getEspacios() {
        return espacios;
    }

    /**
     * Devuelve los movimientos registrados durante la sesión.
     *
     * @return la lista de movimientos, activos y completados, en orden de registro.
     */
    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }

    /**
     * Cuenta los espacios que están libres en este momento.
     *
     * @return la cantidad de espacios libres.
     */
    public int contarEspaciosLibres() {
        int libres = 0;
        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            if (espacios[i].estaLibre()) {
                libres++;
            }
        }
        return libres;
    }

    /**
     * Busca el primer espacio libre, recorriendo los espacios de P01 a P10.
     *
     * @return el primer {@link Espacio} libre, o {@code null} si todos están ocupados.
     */
    public Espacio buscarPrimerEspacioLibre() {
        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            if (espacios[i].estaLibre()) {
                return espacios[i];
            }
        }
        return null;
    }



    /**
     * Busca el movimiento activo correspondiente a una placa específica.
     *
     * @param placa la placa del vehículo que se desea localizar.
     * @return el {@link Movimiento} activo asociado a la placa, o {@code null} si no se encuentra ninguno.
     */
    public Movimiento buscarMovimiento(Placa placa){
        for (Movimiento movimiento: movimientos){
            if (movimiento.estaActivo() && movimiento.getPlaca().esIgualA(placa)) {
                return movimiento;
            }
        }
        return null;
    }

    /**
     * Registra la entrada de un vehículo: valida que la placa no esté ya estacionada,
     * le asigna el primer espacio libre y crea un movimiento activo.
     *
     * @param placa la placa del vehículo que ingresa.
     * @return el {@link Movimiento} activo creado, con el espacio asignado.
     * @throws ParqueaderoException si la placa ya tiene una entrada activa o si no hay espacios disponibles.
     */
    public Movimiento registrarEntrada(Placa placa) {
        Movimiento verificarDobleEntrada = buscarMovimiento(placa);
        if (verificarDobleEntrada != null) {
            throw new ParqueaderoException("La placa "+ placa + " ya esta registrada en el espacio " +
                    verificarDobleEntrada.getEspacio().getId()+ "\nNo se registró ningun movimiento"  );
        }

        Espacio libre = buscarPrimerEspacioLibre();
        if (libre == null) {
            throw new ParqueaderoException(
                    "⚠️ Parqueadero lleno. No hay espacios disponibles"
            );
        }

        libre.ocupar(placa);
        contadorMovimientos++;
        Movimiento nuevoMovimiento = new Movimiento(contadorMovimientos, placa, libre);
        movimientos.add(nuevoMovimiento);

        return nuevoMovimiento;
    }


    /**
     * Registra la salida de un vehículo del parqueadero, cierra su movimiento activo y libera su espacio.
     *
     * @param placa la placa del vehículo que solicita la salida.
     * @return el {@link Movimiento} actualizado con la hora de salida registrada.
     * @throws ParqueaderoException si la placa no tiene un movimiento activo en el parqueadero.
     */
    public Movimiento registrarSalida(Placa placa) {
        Movimiento verificarPlaca = buscarMovimiento(placa);
        if (verificarPlaca == null) {
            throw new ParqueaderoException("La placa " + placa + " no se encuentra en el parqueadero");
        }

        verificarPlaca.registrarSalida();
        verificarPlaca.getEspacio().liberar();

        return verificarPlaca;
    }
}