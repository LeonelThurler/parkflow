package model;

/**
 * Representa una posición del parqueadero (de P01 a P10).
 * Un espacio está libre o está ocupado por una única placa.
 */
public class Espacio {
    private String id;
    private Placa placaOcupante;

    /**
     * Crea un espacio libre con el identificador indicado.
     *
     * @param id identificador del espacio, por ejemplo {@code "P01"}.
     */
    public Espacio(String id) {
        this.id = id;
        this.placaOcupante = null;
    }

    /**
     * Devuelve el identificador del espacio.
     *
     * @return el identificador del espacio, por ejemplo {@code "P01"}.
     */
    public String getId() {
        return id;
    }

    /**
     * Devuelve la placa del vehículo que ocupa el espacio.
     *
     * @return la {@link Placa} ocupante, o {@code null} si el espacio está libre.
     */
    public Placa getPlacaOcupante() {
        return placaOcupante;
    }

    /**
     * Indica si el espacio está libre.
     *
     * @return {@code true} si no hay ninguna placa asignada; {@code false} si está ocupado.
     */
    public boolean estaLibre() {
        return placaOcupante == null;
    }

    /**
     * Asigna un vehículo al espacio marcándolo como ocupado.
     *
     * @param placa la placa del vehículo que ocupa el espacio.
     */
    public void ocupar(Placa placa) {
        this.placaOcupante = placa;
    }

    /**
     * Libera el espacio eliminando la referencia a la placa ocupante.
     */
    public void liberar() {
        this.placaOcupante = null;
    }
}