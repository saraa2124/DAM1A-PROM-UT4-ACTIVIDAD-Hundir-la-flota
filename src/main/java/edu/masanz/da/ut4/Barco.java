package edu.masanz.da.ut4;

import edu.masanz.da.ut4.util.Util;

import java.util.Random;

public class Barco {
    private int fila;
    private int columna;
    private boolean esVertical;
    private int longitud;
    private int vidas;
    private String color;


    Random generador = new Random();

    public Barco(int fila, int columna, boolean esVertical, int longitud, String color) {
        this.fila = fila;
        this.columna = columna;
        this.esVertical = esVertical;
        this.longitud = longitud;
        if (longitud < Util.LONG_MIN_BARCO) {
            this.longitud = Util.LONG_MIN_BARCO;
        }

        if (longitud > Util.LONG_MAX_BARCO) {
            this.longitud = Util.LONG_MAX_BARCO;
        }
        this.color = color;
    }

    public Barco() {
        this.fila = generador.nextInt(0,Util.ANCHURA_TABLERO);
        this.columna = generador.nextInt(0,Util.ALTURA_TABLERO);
        this.esVertical = generador.nextBoolean();
        this.longitud = generador.nextInt(Util.LONG_MIN_BARCO, Util.LONG_MIN_BARCO + 1);
        this.vidas = generador.nextInt(Util.VIDAS_BARCO);
        int numR = generador.nextInt(1,7);
        String color;
        switch (numR){
            case 1:
                color = Util.AMARILLO;
                break;
            case 2:
                color = Util.CIAN;
                break;
            case 3:
                color = Util.ROJO;
                break;
            case 4:
                color = Util.VERDE;
                break;
            case 5:
                color = Util.MAGENTA;
                break;
            case 6:
                color = Util.AZUL;
                break;
            default: color = Util.RESET;
        }
        this.color = color;
    }

    @Override
    public String toString() {
        return color + "fila: \"" + fila + "\"" +
                ", columna: \"" + columna + "\"" +
                ", esVertical: \"" + esVertical + "\"" +
                ", longitud: \"" + longitud + "\"" +
                ", vidas: \"" + vidas + "\"" + '}' + Util.RESET;
    }

    public boolean estaEn(int fila, int columna) {
        return this.fila == fila && this.columna == columna;
    }


    public int tocado(int numBarco, String nombreJugador) {

        return 0;
    }


}
