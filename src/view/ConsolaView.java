package view;

import java.util.Scanner;

public class ConsolaView {

    private final Scanner teclado = new Scanner(System.in);
    public static final int INVALIDA = -1;

    public void mostrarMenu(int libres, int capacidad) {
        String borde = "=".repeat(48);
        System.out.println(borde);
        System.out.println("           P A R K F L O W");
        System.out.println("    Control de ocupación de parqueadero");
        System.out.println(borde);
        System.out.println();
        System.out.println("Espacios libres: " + libres + " / " + capacidad);
        System.out.println();
        System.out.println("1. Registrar entrada");
        System.out.println("2. Registrar salida");
        System.out.println("3. Consultar ubicación de una placa");
        System.out.println("4. Consultar ocupación");
        System.out.println("5. Consultar movimientos");
        System.out.println("0. Salir");
        System.out.println();
        System.out.println("-".repeat(48));
        System.out.print("Seleccione una opción: ");
    }

    public int leerOpcion() {
        String entrada = teclado.nextLine().trim();
        if (entrada.isEmpty()) return INVALIDA;
        if (!entrada.matches("\\d+")) return INVALIDA;
        int opcion = Integer.parseInt(entrada);
        if (opcion < 0 || opcion > 5) return INVALIDA;
        return opcion;
    }

    public void mostrarMensaje(String texto) {
        System.out.println("\n" + texto + "\n");
    }

    public void mostrarError(String texto) {
        System.out.println("\n[Error] " + texto + "\n");
    }

    public void esperarEnter() {
        System.out.print("Presione ENTER para volver al menú...");
        teclado.nextLine();
    }

    public void mostrarDespedida() {
        System.out.println("\nSesión finalizada. Los datos se descartaron.");
    }
}