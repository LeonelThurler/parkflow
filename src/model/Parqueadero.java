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
            espacios[i] = new Espacio(id);
        }
    }

   public int contarEspaciosLibres() {
        int libres = 0;
        for (int i = 0; i < TOTAL_ESPACIOS ; i++) {
           if (espacios[i].estaLibre()) {
               libres++;
           }
       }
        return libres;
   }

    public Espacio[] getEspacios() {
        return espacios;
    }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }
    public void validarEntradaNoDuplicada(Placa placa) {
        for (Movimiento movimiento : movimientos) {
            if (movimiento.estaActivo()
                    && movimiento.getPlaca().esIgualA(placa)) {

                throw new ParqueaderoException(
                        "La placa " + placa.getValor()
                                + " ya está estacionada en el espacio "
                                + movimiento.getEspacio().getId() + "."
                );
            }
        }
    }
}
