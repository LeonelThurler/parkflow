package model;

import java.util.ArrayList;
import java.util.Locale;

public class Parqueadero {
    public static final int TOTAL_ESPACIOS = 10;

    private Espacio[] espacios;
    private ArrayList<Movimiento> movimientos;
    private int contadorMovimientos;

    public Parqueadero() {
        espacios = new Espacio[TOTAL_ESPACIOS];
        movimientos = new ArrayList<>();
        contadorMovimientos = 0;

        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            String id;
            if (i + 1 < 10) {
                id = "P0" + (i + 1);
            } else {
                id = "P" + (i + 1);
            }
            espacios[i] = new Espacio(id);
        }
    }

    public Espacio[] getEspacios() {
        return espacios;
    }

    public ArrayList<Movimiento> getMovimientos() {
        return movimientos;
    }

    public int contarEspaciosLibres() {
        int libres = 0;
        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            if (espacios[i].estaLibre()) {
                libres++;
            }
        }
        return libres;
    }

    public Espacio buscarPrimerEspacioLibre() {
        for (int i = 0; i < TOTAL_ESPACIOS; i++) {
            if (espacios[i].estaLibre()) {
                return espacios[i];
            }
        }
        return null;
    }

    public void validarEntradaNoDuplicada(Placa placa) {
        for (Movimiento movimiento : movimientos) {
            if (movimiento.estaActivo()
                    && movimiento.getPlaca().esIgualA(placa)) {
                throw new ParqueaderoException(
                        "La placa " + placa.getValor()
                                + " ya está estacionada en el espacio "
                                + movimiento.getEspacio().getId() + ".\n"
                                + "No se registró ningun movimiento"
                );
            }
        }
    }

    public Movimiento registrarEntrada(Placa placa) {
        if (placa == null) {
            throw new IllegalArgumentException(
                    "La placa no puede ser nula."
            );
        }

        validarEntradaNoDuplicada(placa);

        Espacio libre = buscarPrimerEspacioLibre();
        if (libre == null) {
            throw new ParqueaderoException(
                    "⚠️ Parqueadero lleno. No hay espacios disponibles"
            );
        }

        libre.ocupar(placa);
        contadorMovimientos++;
        Movimiento nuevoMovimiento =
                new Movimiento(contadorMovimientos, placa, libre);
        movimientos.add(nuevoMovimiento);

        return nuevoMovimiento;
    }

    /*public boolean registrarSalida(String codigoPlaca) {
        if (codigoPlaca == null) {
            return false;
        }
        String placaBuscada = codigoPlaca.trim().toUpperCase(Locale.ROOT);

        for (int i = 0; i < movimientos.size(); i++) {
            Movimiento m = movimientos.get(i);
            if (m.estaActivo() && m.getPlaca() != null
                    && m.getPlaca().toString().equalsIgnoreCase(placaBuscada)) {
                m.registrarSalida();
                if (m.getEspacio() != null) {
                    m.getEspacio().liberar();
                }
                return true;
            }
        }
        return false;
    }*/

    public String registrarSalidaConConfirmacion(String codigoPlaca) {
        if (codigoPlaca == null || codigoPlaca.trim().isEmpty()) {
            return "Placa inválida.";
        }
        String placaBuscada = codigoPlaca.trim().toUpperCase(Locale.ROOT);

        for (Movimiento m : movimientos) {
            if (m.estaActivo() && m.getPlaca() != null
                    && m.getPlaca().toString().equalsIgnoreCase(placaBuscada)) {
                m.registrarSalida();
                String idEspacio = (m.getEspacio() != null) ? m.getEspacio().getId() : "desconocido";
                if (m.getEspacio() != null) {
                    m.getEspacio().liberar();
                }
                return "✔ Salida registrada\n"
                        + "  Placa:   " + m.getPlaca() + "\n"
                        + "  Espacio: " + idEspacio + " (ahora libre)\n"
                        + "  Entrada: " + m.getHoraEntrada() + "\n"
                        + "  Salida:  " + m.getHoraSalida();
            }
        }
        return "No se encontró un movimiento activo para la placa " + placaBuscada + ".";
    }
}