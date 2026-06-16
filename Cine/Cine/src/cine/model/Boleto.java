package cine.model;


public class Boleto {
    private String pelicula;
    private String horario;
    private double precio;

    public Boleto(String pelicula, String horario, double precio) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.precio = precio;
    }

    public String getInfo() {
        return pelicula + " - " + horario + " - $" + precio;
    }
}
