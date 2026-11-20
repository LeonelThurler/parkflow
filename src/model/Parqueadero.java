package model;

import java.util.ArrayList;

public class Parqueadero {
    public static final int TOTAL_ESPACIOS = 10;

    private Espacio[] espacios;
    private ArrayList<Movimiento> movimientos;

    public Parqueadero() {
        espacios = new Espacio[TOTAL_ESPACIOS];
        movimientos = new ArrayList<>();

        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            String id;

            if (i + 1 < 10) {
                id = "P0" + (i+1);
            } else {
                id = "P" + (i+1);
            }
        }
    }

    public Espacio[] getEspacios() {
        return espacios;
    }
}
