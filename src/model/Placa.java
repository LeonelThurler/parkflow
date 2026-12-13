package model;
import java.util.Locale;

/**
 * Representa la placa de un vehículo. Garantiza que su valor siempre esté normalizado
 * (en mayúsculas y sin espacios en los extremos) y cumpla el formato {@code ABC-123}.
 */
public class Placa {
    private String valor;

    /**
     * Crea una placa a partir de un texto, que se normaliza a mayúsculas y sin espacios en los extremos.
     *
     * @param texto texto ingresado por el usuario, con el formato {@code ABC-123}.
     * @throws IllegalArgumentException si el texto es nulo o vacío, o si no cumple el formato {@code ABC-123}.
     */
    public Placa(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La placa no puede estar vacía."
            );
        }

        String normalizada = texto.trim().toUpperCase(Locale.ROOT);

        if (!normalizada.matches("[A-Z]{3}-[0-9]{3}")) {
            throw new IllegalArgumentException(
                    "Formato de placa inválido. Debe ser ABC-123."
            );
        }

        this.valor = normalizada;
    }

    /**
     * Devuelve el valor de la placa.
     *
     * @return el valor normalizado de la placa, por ejemplo {@code "ABC-123"}.
     */
    public String getValor() {
        return valor;
    }

    /**
     * Compara esta placa con otra por su valor.
     *
     * @param otra la placa con la que se compara.
     * @return {@code true} si ambas placas tienen el mismo valor; {@code false} en caso contrario.
     */
    public boolean esIgualA(Placa otra) {
        return this.valor.equals(otra.getValor());
    }

    /**
     * Devuelve el valor de la placa como texto.
     *
     * @return el valor normalizado de la placa.
     */
    public String toString() {
        return valor;
    }
}