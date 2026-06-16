package cine.controller;

import cine.model.Pelicula;
import cine.db.PeliculaRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador principal del sistema de cine
 * Maneja la lógica entre la vista y la base de datos
 */
public class CineController {
    private PeliculaRepository repository;
    private List<Pelicula> peliculasEnMemoria;
    
    public CineController() {
        this.repository = new PeliculaRepository();
        this.peliculasEnMemoria = new ArrayList<>();
        cargarPeliculas();
    }
    
    // ✅ Cargar películas de MongoDB
    private void cargarPeliculas() {
        try {
            peliculasEnMemoria = repository.obtenerTodas();
            System.out.println("✅ " + peliculasEnMemoria.size() + " películas cargadas de MongoDB");
        } catch (Exception e) {
            System.err.println("⚠️ No se pudieron cargar películas de MongoDB: " + e.getMessage());
            System.out.println("Usando películas por defecto...");
            cargarPeliculasPorDefecto();
        }
    }
    
    // ✅ Películas por defecto si MongoDB falla
    private void cargarPeliculasPorDefecto() {
        peliculasEnMemoria.add(new Pelicula("Avengers Endgame", 
            "Los Avengers se unen para salvar al universo", "Acción", "PG-13", "", true, 
            "181", "Anthony Russo", "Español"));
        peliculasEnMemoria.add(new Pelicula("Batman: Caballero de la Noche", 
            "Batman enfrenta al Joker", "Acción", "PG-13", "", true, 
            "152", "Christopher Nolan", "Español"));
        peliculasEnMemoria.add(new Pelicula("Spiderman: Sin Camino a Casa", 
            "Peter Parker enfrenta nuevos villanos", "Aventura", "PG-13", "", true, 
            "148", "Jon Watts", "Español"));
    }
    
    // ✅ Obtener películas
    public ArrayList<Pelicula> getPeliculas() {
        return new ArrayList<>(peliculasEnMemoria);
    }
    
    // ✅ Agregar película
    public void agregarPelicula(Pelicula pelicula) {
        try {
            repository.guardar(pelicula);
            peliculasEnMemoria.add(pelicula);
            System.out.println("✅ Película agregada: " + pelicula.titulo);
        } catch (Exception e) {
            System.err.println("❌ Error al agregar película: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ✅ Actualizar película
    public void actualizarPelicula(Pelicula pelicula) {
        try {
            repository.actualizar(pelicula);
            System.out.println("✅ Película actualizada: " + pelicula.titulo);
        } catch (Exception e) {
            System.err.println("❌ Error al actualizar película: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ✅ Obtener películas por género
    public List<Pelicula> obtenerPorGenero(String genero) {
        return repository.obtenerPorGenero(genero);
    }
    
    // ✅ Eliminar película
    public void eliminarPelicula(String id) {
        try {
            repository.eliminar(id);
            peliculasEnMemoria.removeIf(p -> p.getId().equals(id));
            System.out.println("✅ Película eliminada");
        } catch (Exception e) {
            System.err.println("❌ Error al eliminar película: " + e.getMessage());
        }
    }
}