package model;

public class Placa {
    private String valor;

    public Placa(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La placa no puede estar vacía."
            );
        }

        String normalizada = texto.trim().toUpperCase(java.util.Locale.ROOT);

        if (!normalizada.matches("[A-Z]{3}-[0-9]{3}")) {
            throw new IllegalArgumentException(
                    "Formato de placa inválido. Debe ser ABC-123."
            );
        }

        this.valor = normalizada;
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