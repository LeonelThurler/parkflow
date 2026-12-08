package model;

public class Espacio {
    private String id;
    private Placa placaOcupante;

    public Espacio(String id) {
        this.id = id;
        this.placaOcupante = null;
    }

    public String getId() {
        return id;
    }

    public Placa getPlacaOcupante() {
        return placaOcupante;
    }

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