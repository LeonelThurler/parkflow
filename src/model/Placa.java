package model;

public class Placa {
    private String valor;

    public Placa(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa no puede estar vacía.");
        }
        // De la HU4 puede agregar aquí la validación del formato...
        this.valor = texto.trim().toUpperCase();
    }

    public String getValor() {
        return valor;
    }

    public boolean esIgualA(Placa otra) {
        return this.valor.equals(otra.getValor());
    }

    public String toString() {
        return valor;
    }
}
