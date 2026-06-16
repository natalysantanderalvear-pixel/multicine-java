package cine.model;

import java.io.Serializable;

public class Pelicula implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String id;
    public String titulo;
    public String sinopsis;
    public String genero;
    public String clasificacion;
    public byte[] imagenBinaria;  // ✅ Imagen como bytes
    public String imageContentType;
    public boolean disponible;
    public String duracion;
    public String director;
    public String idioma;
    
    // Constructor original
    public Pelicula(String t, String s, String g, String c, String i, boolean d) {
        this.id = java.util.UUID.randomUUID().toString();
        this.titulo = t;
        this.sinopsis = s;
        this.genero = g;
        this.clasificacion = c;
        this.disponible = d;
        this.duracion = "120";
        this.director = "No especificado";
        this.idioma = "Español";
    }
    
    // Constructor completo
    public Pelicula(String t, String s, String g, String c, String i, boolean d, 
                    String duracion, String director, String idioma) {
        this.id = java.util.UUID.randomUUID().toString();
        this.titulo = t;
        this.sinopsis = s;
        this.genero = g;
        this.clasificacion = c;
        this.disponible = d;
        this.duracion = duracion;
        this.director = director;
        this.idioma = idioma;
    }
    
    // Constructor para MongoDB
    public Pelicula(String id, String titulo, String sinopsis, String genero, 
                    String clasificacion, boolean disponible, String duracion, 
                    String director, String idioma, byte[] imagenBinaria, String imageContentType) {
        this.id = id;
        this.titulo = titulo;
        this.sinopsis = sinopsis;
        this.genero = genero;
        this.clasificacion = clasificacion;
        this.disponible = disponible;
        this.duracion = duracion;
        this.director = director;
        this.idioma = idioma;
        this.imagenBinaria = imagenBinaria;
        this.imageContentType = imageContentType;
    }
    
    // ✅ Getters y Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public byte[] getImagenBinaria() { return imagenBinaria; }
    public void setImagenBinaria(byte[] imagenBinaria) { this.imagenBinaria = imagenBinaria; }
    
    public String getImageContentType() { return imageContentType; }
    public void setImageContentType(String imageContentType) { this.imageContentType = imageContentType; }
    
    @Override
    public String toString() {
        return titulo + " (" + duracion + "min) - " + genero;
    }
}