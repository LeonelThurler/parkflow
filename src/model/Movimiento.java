package model;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Registra la entrada de un vehículo al parqueadero y, cuando ocurre, su salida.
 * Un movimiento nuevo inicia como activo y pasa a completado al registrar la salida.
 */
public class Movimiento {

    private int numero;
    private Placa placa;
    private Espacio espacio;
    private String horaEntrada;
    private String horaSalida;
    private boolean activo;

    /**
     * Crea un movimiento activo con la hora de entrada actual.
     *
     * @param numero  número consecutivo del movimiento dentro de la sesión.
     * @param placa   placa del vehículo que ingresa.
     * @param espacio espacio que se le asignó al vehículo.
     */
    public Movimiento(int numero, Placa placa, Espacio espacio) {
        this.numero = numero;
        this.placa = placa;
        this.espacio = espacio;
        this.horaEntrada = obtenerHoraActual();
        this.horaSalida = "";
        this.activo = true;
    }

    /**
     * Devuelve el número consecutivo del movimiento.
     *
     * @return el número del movimiento dentro de la sesión.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Devuelve la placa del vehículo asociado al movimiento.
     *
     * @return la {@link Placa} del vehículo.
     */
    public Placa getPlaca() {
        return placa;
    }

    /**
     * Devuelve el espacio asignado al vehículo.
     *
     * @return el {@link Espacio} que ocupa o ocupó el vehículo.
     */
    public Espacio getEspacio() {
        return espacio;
    }

    /**
     * Devuelve la hora en que el vehículo ingresó.
     *
     * @return la hora de entrada en formato {@code HH:mm:ss}.
     */
    public String getHoraEntrada() {
        return horaEntrada;
    }

    /**
     * Devuelve la hora en que el vehículo salió.
     *
     * @return la hora de salida en formato {@code HH:mm:ss}, o una cadena vacía si el movimiento sigue activo.
     */
    public String getHoraSalida() {
        return horaSalida;
    }

    /**
     * Indica si el vehículo sigue estacionado.
     *
     * @return {@code true} si el movimiento está activo; {@code false} si ya fue completado.
     */
    public boolean estaActivo() {
        return activo;
    }

    /**
     * Devuelve el estado del movimiento como texto.
     *
     * @return {@code "ACTIVO"} si el vehículo sigue estacionado o {@code "COMPLETADO"} si ya salió.
     */
    public String getEstado() {
        if (activo) {
            return "ACTIVO";
        } else {
            return "COMPLETADO";
        }
    }

    /**
     * Registra la hora de salida del movimiento y lo marca como inactivo si actualmente está activo.
     */
    public void registrarSalida() {
        if (this.activo) {
            this.horaSalida = obtenerHoraActual();
            this.activo = false;
        }
    }

    private String obtenerHoraActual() {
        SimpleDateFormat formato = new SimpleDateFormat("HH:mm:ss");
        return formato.format(new Date());
    }
}