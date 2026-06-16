package cine.model;

import java.io.Serializable;

public class Pelicula implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String titulo;
    public String sinopsis;
    public String genero;
    public String clasificacion;
    public String imagen;
    public boolean disponible;
    public String duracion;
    public String director;
    public String idioma;
    
    // Constructor original
    public Pelicula(String t, String s, String g, String c, String i, boolean d) {
        this.titulo = t;
        this.sinopsis = s;
        this.genero = g;
        this.clasificacion = c;
        this.imagen = i;
        this.disponible = d;
        this.duracion = "120";
        this.director = "No especificado";
        this.idioma = "Español";
    }
    
    // Constructor completo
    public Pelicula(String t, String s, String g, String c, String i, boolean d, 
                    String duracion, String director, String idioma) {
        this.titulo = t;
        this.sinopsis = s;
        this.genero = g;
        this.clasificacion = c;
        this.imagen = i;
        this.disponible = d;
        this.duracion = duracion;
        this.director = director;
        this.idioma = idioma;
    }
    
    @Override
    public String toString() {
        return titulo + " (" + duracion + "min) - " + genero;
    }
}