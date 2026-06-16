package cine.view;

import javax.swing.*;
import cine.model.Pelicula;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {
    private ArrayList<Pelicula> listaPeliculas;

    public VentanaPrincipal() {
        // Inicializar lista de películas
        listaPeliculas = new ArrayList<>();
        cargarPeliculasPorDefecto();
        
        setTitle("MULTICINE 🎬");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JTabbedPane tabs = new JTabbedPane();
        
        tabs.add("Cartelera", new CarteleraPanel(listaPeliculas));
        tabs.add("Agregar Película", new AgregarPeliculaPanel(listaPeliculas));
        tabs.add("Asientos", new AsientoPanel());
        tabs.add("Snacks", new SnacksPanel());
        tabs.add("Perfil", new PerfilPanel());
        
        add(tabs);
    }
    
    private void cargarPeliculasPorDefecto() {
        listaPeliculas.add(new Pelicula("Avengers", "Superhéroes", "Acción", "PG-13", "avengers.jpg", true));
        listaPeliculas.add(new Pelicula("Batman", "Caballero oscuro", "Acción", "PG-13", "batman.jpg", true));
        listaPeliculas.add(new Pelicula("Spiderman", "Hombre araña", "Aventura", "PG-13", "spiderman.jpg", true));
    }
}