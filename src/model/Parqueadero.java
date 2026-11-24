package model;

import java.util.ArrayList;

public class Parqueadero {
    public static final int TOTAL_ESPACIOS = 10;

    private Espacio[] espacios;                                 // array que contieene los 10 espacios
    private ArrayList<Movimiento> movimientos;                  // Maneja el historial de movimientos de la sesion
    private int contadorMovimientos;

    public Parqueadero() {
        espacios = new Espacio[TOTAL_ESPACIOS];                // crea los 10 espacios con null (vacio)
        movimientos = new ArrayList<>();                       // se instancia sin movimiets
        contadorMovimientos = 0;

        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            String id;

            if (i + 1 < 10) {
                id = "P0" + (i+1);
            } else {
                id = "P" + (i+1);
            }
            espacios[i] = new Espacio(id);                 // añade a cada uno de los 10 espacios el id P01, P02 y sucesivamente
        }
    }


    /* Getters y setters ====================================================*/

    public Espacio[] getEspacios() {
        return espacios;
    }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }


    /* Metodos ===========================================================*/

    public int contarEspaciosLibres() {
        int libres = 0;
        for (int i = 0; i < TOTAL_ESPACIOS ; i++) {
            if (espacios[i].estaLibre()) {
                libres++;
            }
        }
        return libres;
    }

    public Espacio buscarPrimerEspacioLibre () {      //Devuelve internamente el primer espacio que esta vacio
        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            if(espacios[i].estaLibre()) {
                return espacios[i];
            }
        }
        return null;
    }

    public Movimiento registrarEntrada(Placa placa) {
        // validación posible

        Espacio libre = buscarPrimerEspacioLibre();

        if (libre == null) {
            throw new ParqueaderoException("Parqueadero lleno. No hay espacios disponibles");
        }

        libre.ocupar(placa);
        contadorMovimientos++;
        Movimiento nuevoMovimiento = new Movimiento(contadorMovimientos, placa, libre);
        movimientos.add(nuevoMovimiento);

        return nuevoMovimiento;
    }
}
