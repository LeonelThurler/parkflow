package model;

public class Parqueadero {
    private int capacidad;
    private int espaciosLibres;

    public Parqueadero(int capacidad) {
        this.capacidad = capacidad;
        this.espaciosLibres = capacidad;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getEspaciosLibres() {
        return espaciosLibres;
    }
}
