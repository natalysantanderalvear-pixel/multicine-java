package cine.controller;

import cine.model.*;
import java.io.*;
import java.util.ArrayList;

public class CineController {
    private ArrayList<Pelicula> peliculas;
    private ArrayList<Usuario> usuarios;
    private ArrayList<Reserva> reservas;
    private static final String ARCHIVO_DATOS = "cine_data.dat";
    
    public CineController() {
        peliculas = new ArrayList<>();
        usuarios = new ArrayList<>();
        reservas = new ArrayList<>();
        cargarDatos();
    }
    
    // ✅ NUEVO: Agregar película desde UI
    public void agregarPelicula(Pelicula p) {
        peliculas.add(p);
        guardarDatos();
    }
    
    public void registrarUsuario(Usuario u) {
        usuarios.add(u);
        guardarDatos();
    }
    
    public void hacerReserva(Reserva r) {
        reservas.add(r);
        guardarDatos();
    }
    
    // ✅ NUEVO: Eliminar película
    public void eliminarPelicula(String titulo) {
        peliculas.removeIf(p -> p.titulo.equalsIgnoreCase(titulo));
        guardarDatos();
    }
    
    // ✅ NUEVO: Actualizar película
    public void actualizarPelicula(Pelicula p) {
        for (int i = 0; i < peliculas.size(); i++) {
            if (peliculas.get(i).titulo.equalsIgnoreCase(p.titulo)) {
                peliculas.set(i, p);
                guardarDatos();
                return;
            }
        }
    }
    
    private void guardarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO_DATOS))) {
            oos.writeObject(peliculas);
            oos.writeObject(usuarios);
            oos.writeObject(reservas);
        } catch (IOException e) {
            System.err.println("⚠️ Error guardando datos: " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        File archivo = new File(ARCHIVO_DATOS);
        if (!archivo.exists()) {
            cargarDatosPorDefecto();
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            peliculas = (ArrayList<Pelicula>) ois.readObject();
            usuarios = (ArrayList<Usuario>) ois.readObject();
            reservas = (ArrayList<Reserva>) ois.readObject();
            
            // Si la lista está vacía, cargar datos por defecto
            if (peliculas.isEmpty()) {
                cargarDatosPorDefecto();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("⚠️ Error cargando datos: " + e.getMessage());
            cargarDatosPorDefecto();
        }
    }
    
    private void cargarDatosPorDefecto() {
        peliculas.clear();
        peliculas.add(new Pelicula("Avengers: Endgame", 
            "Los Vengadores se reúnen para enfrentar a Thanos en una batalla épica.", 
            "Acción", "B15", "avengers.jpg", true, "181", "Anthony y Joe Russo", "Español"));
        
        peliculas.add(new Pelicula("Batman: El Caballero de la Noche", 
            "Batman enfrenta al Joker, un criminal que sumerge a Gotham en el caos.", 
            "Acción", "B15", "batman.jpg", true, "152", "Christopher Nolan", "Inglés subtitulada"));
        
        peliculas.add(new Pelicula("Spiderman: No Way Home", 
            "Peter Parker pide ayuda al Doctor Strange para que todos olviden su identidad secreta.", 
            "Aventura", "A", "spiderman.jpg", true, "148", "Jon Watts", "Español"));
        
        usuarios.add(new Usuario("Invitado"));
        guardarDatos();
    }
    
    // Getters
    public ArrayList<Pelicula> getPeliculas() { return peliculas; }
    public ArrayList<Usuario> getUsuarios() { return usuarios; }
    public ArrayList<Reserva> getReservas() { return reservas; }
}