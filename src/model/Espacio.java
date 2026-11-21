package model;

public class Espacio {
    private String id;
    private Placa placaOcupante;

    public Espacio(String id) {
        this.id = id;
        this.placaOcupante = null;    // null representa libre y se instancia con nul por defecto
    }

    /* Getters y setters ===================================*/

    public String getId() {
        return id;
    }

    public Placa getPlacaOcupante() {
        return placaOcupante;
    }


    /* Métodos ======================================*/

    public boolean estaLibre() {
        return placaOcupante==null;
    }

    public void ocupar(Placa placa){
        if (placaOcupante != null) {
            throw new IllegalArgumentException("El espacio "+id+" ya está ocupado");
        }
        placaOcupante = placa;
    }
}