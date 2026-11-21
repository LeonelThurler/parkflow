import model.Movimiento;
import model.Parqueadero;
import model.Placa;

public class Main {
    public static void main(String[] args) {

        Parqueadero EstacionamientoJala = new Parqueadero();

        System.out.println("Espacios: " + EstacionamientoJala.getEspacios().length);
        System.out.println("Espacios libres: " + EstacionamientoJala.contarEspaciosLibres());
        System.out.println("Movimientos: " + EstacionamientoJala.getMovimientos().size());

        System.out.println("Primer espacio libre encontrado: " + EstacionamientoJala.buscarPrimerEspacioLibre().getId());


        Movimiento primerMovimiento = EstacionamientoJala.registrarEntrada(new Placa("CDE-123"));
        System.out.println(primerMovimiento.getPlaca());
        System.out.println(primerMovimiento.getEstado());
        System.out.println(primerMovimiento.getEspacio().getId());

        System.out.println("Espacios libres: " + EstacionamientoJala.contarEspaciosLibres());
        System.out.println("Movimientos: " + EstacionamientoJala.getMovimientos().size());


    }
}