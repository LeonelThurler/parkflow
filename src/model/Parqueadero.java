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
    public boolean registrarSalida(String codigoPlaca) {
        if (codigoPlaca == null) {
            return false;
        }
        String placaBuscada = codigoPlaca.trim().toUpperCase();

        for (int i = 0; i < movimientos.size(); i++) {
            Movimiento m = movimientos.get(i);
            if (m.estaActivo() && m.getPlaca().toString().equalsIgnoreCase(placaBuscada)) {
                m.registrarSalida();
                m.getEspacio().liberar();
                return true;
            }
        }
        return false;
    }
    public String registrarSalidaConConfirmacion(String codigoPlaca) {
        if (codigoPlaca == null || codigoPlaca.trim().isEmpty()) {
            return "Placa inválida.";
        }
        String placaBuscada = codigoPlaca.trim().toUpperCase(java.util.Locale.ROOT);

        for (Movimiento m : movimientos) {
            if (m.estaActivo() && m.getPlaca() != null
                    && m.getPlaca().toString().equalsIgnoreCase(placaBuscada)) {
                m.registrarSalida();
                String idEspacio = (m.getEspacio() != null) ? m.getEspacio().getId() : "desconocido";
                if (m.getEspacio() != null) {
                    m.getEspacio().liberar();
                }
                return "Salida registrada para placa " + m.getPlaca().toString()
                        + ". Espacio liberado: " + idEspacio;
            }
        }
        return "No se encontró un movimiento activo para la placa " + placaBuscada + ".";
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
}
