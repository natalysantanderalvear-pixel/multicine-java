package cine.model;


public class Funcion {
    public Pelicula pelicula;
    public String fecha;
    public String hora;
    public String idioma;

    public Funcion(Pelicula p, String f, String h, String i) {
        pelicula = p;
        fecha = f;
        hora = h;
        idioma = i;
    }
}
