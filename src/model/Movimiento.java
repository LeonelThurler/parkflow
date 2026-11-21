package model;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Movimiento {

    private int numero;
    private Placa placa;
    private Espacio espacio;
    private String horaEntrada;
    private String horaSalida;
    private boolean activo;

    public Movimiento(int numero, Placa placa, Espacio espacio) {
        this.numero = numero;
        this.placa = placa;
        this.espacio = espacio;
        this.horaEntrada = obtenerHoraActual();
        this.horaSalida = "";
        this.activo = true;
    }

    /* Getters y setters ================================*/

    public int getNumero() {
        return numero;
    }

    public Placa getPlaca() {
        return placa;
    }

    public Espacio getEspacio() {
        return espacio;
    }

    public String getHoraEntrada() {
        return horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }


    /* Métodos ========================================*/

    public boolean estaActivo() {
        return activo;
    }

    public String getEstado () {
        if (activo) {
            return "ACTIVO";
        } else {
            return "COMPLETADO";
        }
    }

    // La HU7 puede implementar aqui...

    private  String obtenerHoraActual() {
        SimpleDateFormat formato = new SimpleDateFormat("HH:mm:ss");
        return formato.format(new Date());
    }
}
