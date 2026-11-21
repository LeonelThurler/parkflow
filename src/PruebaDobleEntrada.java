import model.*;

public class PruebaDobleEntrada {
    public static void main(String[] args) {
        Parqueadero parqueadero = new Parqueadero();
        Placa placa = new Placa("ABC-123");

        // Preparamos un movimiento activo para la prueba.
        Movimiento movimiento = new Movimiento(
                1, placa, parqueadero.getEspacios()[0]
        );
        parqueadero.getMovimientos().add(movimiento);

        try {
            parqueadero.validarEntradaNoDuplicada(
                    new Placa(" abc-123 ")
            );
            System.out.println("ERROR: permitió la placa duplicada.");
        } catch (ParqueaderoException error) {
            System.out.println(error.getMessage());
        }

        parqueadero.validarEntradaNoDuplicada(new Placa("DEF-456"));
        System.out.println("Una placa diferente puede continuar.");
        System.out.println(
                "Movimientos: " + parqueadero.getMovimientos().size()
        );
    }
}