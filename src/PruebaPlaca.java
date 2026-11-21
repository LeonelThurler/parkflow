import model.Placa;

    public class PruebaPlaca {
        public static void main(String[] args) {
            String[] pruebas = {
                    "ABC-123", " abc-123 ", "", "   ",
                    "ABC123", "AB-123", "ABC-1234", "AB@-123"
            };

            for (String texto : pruebas) {
                try {
                    Placa placa = new Placa(texto);
                    System.out.println(
                            "\"" + texto + "\" → ACEPTADA: " + placa.getValor()
                    );
                } catch (IllegalArgumentException error) {
                    System.out.println(
                            "\"" + texto + "\" → RECHAZADA: " + error.getMessage()
                    );
                }
            }
        }
    }

