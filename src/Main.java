import model.Parqueadero;

public class Main {
    public static void main(String[] args) {

        Parqueadero EstacionamientoJala = new Parqueadero();

        System.out.println("Espacios: " + EstacionamientoJala.getEspacios().length);
        System.out.println("Espacios libres: " + EstacionamientoJala.contarEspaciosLibres());
        System.out.println("Movimientos: " + EstacionamientoJala.getMovimientos().size());

        System.out.println("Primer espacio libre encontrado: " + EstacionamientoJala.buscarPrimerEspacioLibre().getId());
    }
}