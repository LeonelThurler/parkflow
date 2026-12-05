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

    //hu9 ya estaba puesto
    public Movimiento buscarMovimiento(Placa placa){
        for (Movimiento movimiento: movimientos){
            if (movimiento.estaActivo() && movimiento.getPlaca().esIgualA(placa)) {
                return movimiento;
            }
        }
        return null;
    }

    public Movimiento registrarEntrada(Placa placa) {
        Movimiento verificarDobleEntrada = buscarMovimiento(placa);
        if (verificarDobleEntrada != null) {
            throw new ParqueaderoException("La placa "+ placa + " ya esta registrada en el espacio " +
                    verificarDobleEntrada.getEspacio().getId()+ "\nNo se registró ningun movimiento"  );
        }

        Espacio libre = buscarPrimerEspacioLibre();
        if (libre == null) {
            throw new ParqueaderoException(
                    "⚠️ Parqueadero lleno. No hay espacios disponibles"
            );
        }

        libre.ocupar(placa);
        contadorMovimientos++;
        Movimiento nuevoMovimiento = new Movimiento(contadorMovimientos, placa, libre);
        movimientos.add(nuevoMovimiento);

        return nuevoMovimiento;
    }


    public Movimiento registrarSalida(Placa placa) {
        Movimiento verificarPlaca = buscarMovimiento(placa);
        if (verificarPlaca == null) {
            throw new ParqueaderoException("La placa " + placa + " no se encuentra en el parqueadero");
        }

        verificarPlaca.registrarSalida();
        verificarPlaca.getEspacio().liberar();

        return verificarPlaca;
    }
}