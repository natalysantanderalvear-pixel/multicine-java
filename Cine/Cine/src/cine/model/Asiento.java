package cine.model;


public class Asiento {
    public int fila;
    public int columna;
    public String estado; 

    public Asiento(int f, int c) {
        fila = f;
        columna = c;
        estado = "libre";
    }
}
