package model;

/**
 * Error controlado de las reglas del parqueadero, por ejemplo cuando está lleno,
 * cuando una placa ya está estacionada o cuando se intenta registrar la salida de una placa
 * sin entrada activa. Es una excepción no verificada, por lo que no obliga a declarar {@code throws}.
 */
public class ParqueaderoException extends RuntimeException {

    /**
     * Crea la excepción con el mensaje que se mostrará al usuario.
     *
     * @param mensaje descripción del error ocurrido.
     */
    public ParqueaderoException(String mensaje) {
        super(mensaje);
    }
}
