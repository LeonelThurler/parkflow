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
        return placaOcupante==null;
    }
    
    public void ocupar(Placa placa) {
        if (estaLibre()) {
            this.placaOcupante = placa;
        }
    }

    public void liberar() {
        this.placaOcupante = null;
    }
}